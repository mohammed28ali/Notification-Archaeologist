package com.notification.archaeologist.domain.model

data class AppExclusionEntry(
    val packageName: String,
    val appName: String,
    val excluded: Boolean,
)
