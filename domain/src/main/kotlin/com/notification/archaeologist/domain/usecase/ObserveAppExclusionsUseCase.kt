package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.model.AppExclusionEntry
import com.notification.archaeologist.domain.model.OwnPackageName
import com.notification.archaeologist.domain.repository.AppCatalogRepository
import com.notification.archaeologist.domain.repository.ExclusionRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class ObserveAppExclusionsUseCase @Inject constructor(
    private val catalog: AppCatalogRepository,
    private val exclusions: ExclusionRepository,
    private val ownPackageName: OwnPackageName,
) {
    operator fun invoke(): Flow<List<AppExclusionEntry>> {
        return combine(
            catalog.observeLaunchableApps(),
            exclusions.observeExcludedPackageNames(),
        ) { apps, excludedPackages ->
            apps
                .asSequence()
                .filter { it.packageName.isNotBlank() && it.packageName != ownPackageName.value }
                .distinctBy { it.packageName }
                .map { app ->
                    AppExclusionEntry(
                        packageName = app.packageName,
                        appName = app.appName.trim().ifBlank { app.packageName },
                        excluded = app.packageName in excludedPackages,
                    )
                }
                .sortedWith(
                    compareBy<AppExclusionEntry> { it.appName.lowercase() }
                        .thenBy { it.packageName },
                )
                .toList()
        }
    }
}
