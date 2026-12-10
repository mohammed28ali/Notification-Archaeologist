package com.notification.archaeologist.domain.model

data class ArchivedNotification(
    val notificationKey: String,
    val packageName: String,
    val appName: String,
    val title: String,
    val text: String,
    val postedAtEpochMillis: Long,
)
