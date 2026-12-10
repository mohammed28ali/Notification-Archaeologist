package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.NotificationAccessGateway
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveNotificationAccessUseCase @Inject constructor(
    private val access: NotificationAccessGateway,
) {
    operator fun invoke(): Flow<Boolean> = access.observeGranted()

    fun current(): Boolean = access.isGranted()
}
