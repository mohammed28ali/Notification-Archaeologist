package com.notification.archaeologist.domain.fakes

import com.notification.archaeologist.domain.repository.ListenerBindingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FakeListenerBindingRepository : ListenerBindingRepository {
    private val bound = MutableStateFlow(false)

    override fun observeBound(): Flow<Boolean> = bound.asStateFlow()

    override fun isBound(): Boolean = bound.value

    override fun setBound(bound: Boolean) {
        this.bound.value = bound
    }
}
