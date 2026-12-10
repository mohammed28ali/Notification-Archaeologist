package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.ListenerBindingRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class ObserveListenerBindingUseCase @Inject constructor(
    private val binding: ListenerBindingRepository,
) {
    operator fun invoke(): Flow<Boolean> = binding.observeBound()
}
