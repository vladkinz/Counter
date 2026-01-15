package com.example.Counter.domain.usecase

import com.example.Counter.domain.repository.CountRepository

class IncrementUseCase(
    private val repository: CountRepository
) {
    operator fun invoke() = repository.increment()
}