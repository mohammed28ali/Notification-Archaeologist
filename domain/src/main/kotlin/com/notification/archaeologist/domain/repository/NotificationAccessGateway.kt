package com.notification.archaeologist.domain.repository

import kotlinx.coroutines.flow.Flow

interface NotificationAccessGateway {
    fun observeGranted(): Flow<Boolean>

    fun refresh()

    fun isGranted(): Boolean

    fun openAccessSettings()

    fun rebindListener()
}
