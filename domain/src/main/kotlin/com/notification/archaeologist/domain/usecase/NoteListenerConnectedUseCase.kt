package com.notification.archaeologist.domain.usecase

import com.notification.archaeologist.domain.repository.ListenerBindingRepository
import javax.inject.Inject

class NoteListenerConnectedUseCase @Inject constructor(
    private val binding: ListenerBindingRepository,
) {
    operator fun invoke() {
        binding.setBound(true)
    }
}
