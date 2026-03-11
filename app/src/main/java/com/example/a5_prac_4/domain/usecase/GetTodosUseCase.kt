package com.example.a5_prac_4.domain.usecase

import com.example.a5_prac_4.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {
    operator fun invoke() = repository.getAllTasks()
}