package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.NotificationAccessGateway
import javax.inject.Inject

class OpenNotificationAccessSettingsUseCase @Inject constructor(
    private val access: NotificationAccessGateway,
) {
    operator fun invoke() {
        access.openAccessSettings()
    }
}
