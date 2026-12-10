package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.ListenerBindingRepository
import com.notification.archaeologist.domain.repository.NotificationAccessGateway
import javax.inject.Inject

class HandleListenerDisconnectedUseCase @Inject constructor(
    private val access: NotificationAccessGateway,
    private val binding: ListenerBindingRepository,
) {
    operator fun invoke() {
        binding.setBound(false)
        if (access.isGranted()) {
            access.rebindListener()
        }
    }
}
