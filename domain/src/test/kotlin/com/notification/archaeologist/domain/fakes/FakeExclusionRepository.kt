package com.notification.archaeologist.domain.fakes

import com.notification.archaeologist.domain.repository.ExclusionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeExclusionRepository : ExclusionRepository {
    private val excluded = MutableStateFlow<Set<String>>(emptySet())
    val names = mutableMapOf<String, String>()

    override fun observeExcludedPackageNames(): Flow<Set<String>> = excluded.asStateFlow()

    override suspend fun isExcluded(packageName: String): Boolean = packageName in excluded.value

    override suspend fun exclude(packageName: String, appName: String) {
        names[packageName] = appName
        excluded.value = excluded.value + packageName
    }

    override suspend fun include(packageName: String) {
        names.remove(packageName)
        excluded.value = excluded.value - packageName
    }
}
