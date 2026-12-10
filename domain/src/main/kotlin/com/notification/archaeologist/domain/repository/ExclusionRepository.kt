package com.notification.archaeologist.domain.repository

import kotlinx.coroutines.flow.Flow

interface ExclusionRepository {
    fun observeExcludedPackageNames(): Flow<Set<String>>

    suspend fun isExcluded(packageName: String): Boolean

    suspend fun exclude(packageName: String, appName: String)

    suspend fun include(packageName: String)
}
