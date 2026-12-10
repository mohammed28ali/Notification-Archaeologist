package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.ExclusionRepository
import javax.inject.Inject

class SetAppExcludedUseCase @Inject constructor(
    private val exclusions: ExclusionRepository,
) {
    suspend operator fun invoke(packageName: String, appName: String, excluded: Boolean) {
        if (packageName.isBlank()) return
        if (excluded) {
            exclusions.exclude(packageName, appName.trim().ifBlank { packageName })
        } else {
            exclusions.include(packageName)
        }
    }
}
