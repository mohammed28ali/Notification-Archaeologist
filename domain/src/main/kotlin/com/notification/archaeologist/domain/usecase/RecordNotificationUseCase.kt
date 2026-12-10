package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.model.ArchivedNotification
import com.notification.archaeologist.domain.model.OwnPackageName
import com.notification.archaeologist.domain.model.RecordOutcome
import com.notification.archaeologist.domain.repository.ExclusionRepository
import com.notification.archaeologist.domain.repository.NotificationRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Singleton
class RecordNotificationUseCase @Inject constructor(
    private val notifications: NotificationRepository,
    private val exclusions: ExclusionRepository,
    private val ownPackageName: OwnPackageName,
) {
    private val writeLock = Mutex()

    suspend operator fun invoke(notification: ArchivedNotification): RecordOutcome = writeLock.withLock {
        if (notification.notificationKey.isBlank() || notification.packageName.isBlank()) {
            return RecordOutcome.SkippedEmpty
        }
        if (notification.packageName == ownPackageName.value) {
            return RecordOutcome.SkippedOwnApp
        }
        val title = notification.title.trim()
        val text = notification.text.trim()
        if (title.isEmpty() && text.isEmpty()) {
            return RecordOutcome.SkippedEmpty
        }
        if (exclusions.isExcluded(notification.packageName)) {
            return RecordOutcome.SkippedExcluded
        }

        val existing = notifications.findByKey(notification.notificationKey)
        if (existing == null) {
            notifications.insert(
                notification.copy(
                    appName = notification.appName.ifBlank { notification.packageName },
                    title = title,
                    text = text,
                ),
            )
            return RecordOutcome.Saved
        }

        notifications.updateContent(
            notificationKey = notification.notificationKey,
            packageName = notification.packageName,
            appName = notification.appName.ifBlank { existing.appName },
            title = title,
            text = text,
        )
        return RecordOutcome.Updated
    }
}
