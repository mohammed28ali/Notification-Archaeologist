package com.notification.archaeologist.domain.repository

import com.notification.archaeologist.domain.model.LaunchableApp
import kotlinx.coroutines.flow.Flow

interface AppCatalogRepository {
    fun observeLaunchableApps(): Flow<List<LaunchableApp>>
}
