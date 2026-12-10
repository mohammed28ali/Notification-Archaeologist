package com.notification.archaeologist.domain.fakes

import com.notification.archaeologist.domain.model.LaunchableApp
import com.notification.archaeologist.domain.repository.AppCatalogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeAppCatalogRepository : AppCatalogRepository {
    private val apps = MutableStateFlow<List<LaunchableApp>>(emptyList())

    fun setApps(value: List<LaunchableApp>) {
        apps.value = value
    }

    override fun observeLaunchableApps(): Flow<List<LaunchableApp>> = apps.asStateFlow()
}
