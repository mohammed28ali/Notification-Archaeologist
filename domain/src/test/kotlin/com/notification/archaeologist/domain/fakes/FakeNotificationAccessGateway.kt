package com.notification.archaeologist.domain.fakes

import com.notification.archaeologist.domain.repository.NotificationAccessGateway
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeNotificationAccessGateway : NotificationAccessGateway {
    private val granted = MutableStateFlow(false)
    var refreshCount = 0
        private set
    var openSettingsCount = 0
        private set
    var rebindCount = 0
        private set

    fun setGranted(value: Boolean) {
        granted.value = value
    }

    override fun observeGranted(): Flow<Boolean> = granted.asStateFlow()

    override fun refresh() {
        refreshCount += 1
    }

    override fun isGranted(): Boolean = granted.value

    override fun openAccessSettings() {
        openSettingsCount += 1
    }

    override fun rebindListener() {
        rebindCount += 1
    }
}
