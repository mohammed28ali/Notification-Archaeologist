package com.notification.archaeologist.domain.repository

import com.notification.archaeologist.domain.model.ArchivedNotification

/**
 * Local archive of notifications. Dismissing a notification on the phone
 * must not remove its row; this type has no delete operation.
 */
interface NotificationRepository {
    suspend fun findByKey(notificationKey: String): ArchivedNotification?

    suspend fun insert(notification: ArchivedNotification)

    suspend fun updateContent(
        notificationKey: String,
        packageName: String,
        appName: String,
        title: String,
        text: String,
    )
}
