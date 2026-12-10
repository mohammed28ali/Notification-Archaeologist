package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.fakes.FakeListenerBindingRepository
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
class ListenerBindingUseCaseTest {
    private val access = FakeNotificationAccessGateway()
    private val binding = FakeListenerBindingRepository()

    @Test
    fun `ensure rebinds only when access is granted and the listener is unbound`() {
        val useCase = EnsureListenerBoundUseCase(access, binding)

        useCase()
        assertEquals(0, access.rebindCount)

        access.setGranted(true)
        useCase()
        assertEquals(1, access.rebindCount)

        binding.setBound(true)
        useCase()
        assertEquals(1, access.rebindCount)
    }

    @Test
    fun `disconnect marks the listener unbound and rebinds while access remains granted`() {
        access.setGranted(true)
        binding.setBound(true)
        val useCase = HandleListenerDisconnectedUseCase(access, binding)

        useCase()

        assertFalse(binding.isBound())
        assertEquals(1, access.rebindCount)
    }

    @Test
    fun `disconnect does not rebind after access was revoked`() {
        access.setGranted(false)
        binding.setBound(true)

        HandleListenerDisconnectedUseCase(access, binding).invoke()

        assertFalse(binding.isBound())
        assertEquals(0, access.rebindCount)
    }

    @Test
    fun `connected marks the listener bound`() {
        NoteListenerConnectedUseCase(binding).invoke()

        assertTrue(binding.isBound())
    }

    @Test
    fun `observe emits binding changes`() = runTest {
        val values = mutableListOf<Boolean>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            ObserveListenerBindingUseCase(binding).invoke().collect { values += it }
        }

        binding.setBound(true)

        assertEquals(listOf(false, true), values)
    }
}
