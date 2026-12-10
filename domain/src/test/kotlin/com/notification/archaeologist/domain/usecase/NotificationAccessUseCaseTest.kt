package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.fakes.FakeNotificationAccessGateway
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NotificationAccessUseCaseTest {
    private val access = FakeNotificationAccessGateway()

    @Test
    fun `observe emits the current access state and later changes`() = runTest {
        val useCase = ObserveNotificationAccessUseCase(access)
        val values = mutableListOf<Boolean>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            useCase().collect { values += it }
        }

        assertFalse(useCase.current())
        access.setGranted(true)

        assertEquals(listOf(false, true), values)
        assertTrue(useCase.current())
    }

    @Test
    fun `refresh asks the gateway to read access again`() {
        RefreshNotificationAccessUseCase(access).invoke()

        assertEquals(1, access.refreshCount)
    }

    @Test
    fun `open settings asks the gateway to show the system screen`() {
        OpenNotificationAccessSettingsUseCase(access).invoke()

        assertEquals(1, access.openSettingsCount)
    }
}
