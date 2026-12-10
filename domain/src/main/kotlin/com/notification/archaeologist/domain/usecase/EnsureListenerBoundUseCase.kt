package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.ListenerBindingRepository
import com.notification.archaeologist.domain.repository.NotificationAccessGateway
import javax.inject.Inject

class EnsureListenerBoundUseCase @Inject constructor(
    private val access: NotificationAccessGateway,
    private val binding: ListenerBindingRepository,
) {
    operator fun invoke() {
        if (!access.isGranted() || binding.isBound()) return
        access.rebindListener()
    }
}
