package com.notification.archaeologist.domain.repository

import kotlinx.coroutines.flow.Flow

interface ListenerBindingRepository {
    fun observeBound(): Flow<Boolean>

    fun isBound(): Boolean

    fun setBound(bound: Boolean)
}
