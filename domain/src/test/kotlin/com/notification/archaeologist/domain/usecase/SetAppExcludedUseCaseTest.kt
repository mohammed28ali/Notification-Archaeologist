package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.fakes.FakeExclusionRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SetAppExcludedUseCaseTest {
    private val exclusions = FakeExclusionRepository()
    private val useCase = SetAppExcludedUseCase(exclusions)

    @Test
    fun `exclude then include round trips the package`() = runTest {
        useCase(packageName = "com.chat", appName = " Chat ", excluded = true)

        assertTrue(exclusions.isExcluded("com.chat"))
        assertEquals("Chat", exclusions.names["com.chat"])

        useCase(packageName = "com.chat", appName = "Chat", excluded = false)

        assertFalse(exclusions.isExcluded("com.chat"))
    }

    @Test
    fun `uses the package name when the app name is blank`() = runTest {
        useCase(packageName = "com.chat", appName = " ", excluded = true)

        assertEquals("com.chat", exclusions.names["com.chat"])
    }

    @Test
    fun `ignores a blank package name`() = runTest {
        useCase(packageName = " ", appName = "Chat", excluded = true)

        assertFalse(exclusions.isExcluded(" "))
        assertTrue(exclusions.names.isEmpty())
    }
}
