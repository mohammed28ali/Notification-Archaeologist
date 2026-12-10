package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.fakes.FakeExclusionRepository
import com.notification.archaeologist.domain.fakes.FakeNotificationRepository
import com.notification.archaeologist.domain.model.ArchivedNotification
import com.notification.archaeologist.domain.model.OwnPackageName
import com.notification.archaeologist.domain.model.RecordOutcome
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RecordNotificationUseCaseTest {
    private val notifications = FakeNotificationRepository()
    private val exclusions = FakeExclusionRepository()
    private val useCase = RecordNotificationUseCase(
        notifications = notifications,
        exclusions = exclusions,
        ownPackageName = OwnPackageName("app.own"),
    )

    @Test
    fun `saves a notification from an app that is not excluded`() = runTest {
        val outcome = useCase(sample())

        assertEquals(RecordOutcome.Saved, outcome)
        assertEquals(listOf(sample()), notifications.items)
    }

    @Test
    fun `updates text and keeps the original time when the same notification is posted again`() = runTest {
        useCase(sample(title = "First", postedAt = 10L))

        val outcome = useCase(sample(title = "Second", text = "More", postedAt = 99L))

        assertEquals(RecordOutcome.Updated, outcome)
        assertEquals(1, notifications.items.size)
        assertEquals("Second", notifications.items.single().title)
        assertEquals("More", notifications.items.single().text)
        assertEquals(10L, notifications.items.single().postedAtEpochMillis)
    }

    @Test
    fun `does not store a notification from an excluded app`() = runTest {
        exclusions.exclude("com.chat", "Chat")

        val outcome = useCase(sample())

        assertEquals(RecordOutcome.SkippedExcluded, outcome)
        assertEquals(0, notifications.items.size)
    }

    @Test
    fun `does not store this app's own notifications`() = runTest {
        val outcome = useCase(sample(packageName = "app.own"))

        assertEquals(RecordOutcome.SkippedOwnApp, outcome)
        assertEquals(0, notifications.items.size)
    }

    @Test
    fun `does not store a notification with no title and no text`() = runTest {
        val outcome = useCase(sample(title = "  ", text = ""))

        assertEquals(RecordOutcome.SkippedEmpty, outcome)
        assertNull(notifications.findByKey("key-1"))
    }

    @Test
    fun `stores a notification that has only a title`() = runTest {
        val outcome = useCase(sample(title = "Ping", text = " "))

        assertEquals(RecordOutcome.Saved, outcome)
        assertEquals("Ping", notifications.items.single().title)
        assertEquals("", notifications.items.single().text)
    }

    @Test
    fun `does not store a notification with a blank package name`() = runTest {
        val outcome = useCase(sample(packageName = " "))

        assertEquals(RecordOutcome.SkippedEmpty, outcome)
        assertEquals(0, notifications.items.size)
    }

    private fun sample(
        packageName: String = "com.chat",
        title: String = "Hello",
        text: String = "There",
        postedAt: Long = 1_000L,
    ) = ArchivedNotification(
        notificationKey = "key-1",
        packageName = packageName,
        appName = "Chat",
        title = title,
        text = text,
        postedAtEpochMillis = postedAt,
    )
}
