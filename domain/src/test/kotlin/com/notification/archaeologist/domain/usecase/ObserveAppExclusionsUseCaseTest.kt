package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.fakes.FakeAppCatalogRepository
import com.notification.archaeologist.domain.fakes.FakeExclusionRepository
import com.notification.archaeologist.domain.model.LaunchableApp
import com.notification.archaeologist.domain.model.OwnPackageName
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ObserveAppExclusionsUseCaseTest {
    private val catalog = FakeAppCatalogRepository()
    private val exclusions = FakeExclusionRepository()
    private val useCase = ObserveAppExclusionsUseCase(
        catalog = catalog,
        exclusions = exclusions,
        ownPackageName = OwnPackageName("app.own"),
    )

    @Test
    fun `hides this app, collapses duplicate packages, and sorts by name`() = runTest {
        catalog.setApps(
            listOf(
                LaunchableApp("com.zeta", "Zeta"),
                LaunchableApp("com.zeta", "Zeta copy"),
                LaunchableApp("com.alpha", " alpha "),
                LaunchableApp("app.own", "Archaeologist"),
                LaunchableApp("com.blank", "  "),
            ),
        )

        val entries = useCase().first()

        assertEquals(listOf("com.alpha", "com.blank", "com.zeta"), entries.map { it.packageName })
        assertEquals(listOf("alpha", "com.blank", "Zeta"), entries.map { it.appName })
        assertTrue(entries.none { it.packageName == "app.own" })
    }

    @Test
    fun `marks excluded packages`() = runTest {
        catalog.setApps(
            listOf(
                LaunchableApp("com.alpha", "Alpha"),
                LaunchableApp("com.beta", "Beta"),
            ),
        )
        exclusions.exclude("com.beta", "Beta")

        val entries = useCase().first()

        assertFalse(entries.first { it.packageName == "com.alpha" }.excluded)
        assertTrue(entries.first { it.packageName == "com.beta" }.excluded)
    }
}
