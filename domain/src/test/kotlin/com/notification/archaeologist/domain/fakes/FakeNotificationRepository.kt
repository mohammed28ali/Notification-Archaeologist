package com.notification.archaeologist.domain.fakes

import com.notification.archaeologist.domain.model.ArchivedNotification
import com.notification.archaeologist.domain.repository.NotificationRepository

class FakeNotificationRepository : NotificationRepository {
    val items = mutableListOf<ArchivedNotification>()

    override suspend fun findByKey(notificationKey: String): ArchivedNotification? {
        return items.find { it.notificationKey == notificationKey }
    }

    override suspend fun insert(notification: ArchivedNotification) {
        items += notification
    }

    override suspend fun updateContent(
        notificationKey: String,
        packageName: String,
        appName: String,
        title: String,
        text: String,
    ) {
        val index = items.indexOfFirst { it.notificationKey == notificationKey }
        val current = items[index]
        items[index] = current.copy(
            packageName = packageName,
            appName = appName,
            title = title,
            text = text,
        )
    }
}
