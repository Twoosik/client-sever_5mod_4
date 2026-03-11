package com.example.a5_prac_4.domain.usecase

import com.example.a5_prac_4.domain.model.Todo
import com.example.a5_prac_4.domain.repository.TodoRepository

class UpdateTodoUseCase(
    private val repository: TodoRepository
) {
    suspend fun insertTask(todo: Todo) {
        repository.insertTask(todo)
    }

    suspend fun updateTask(todo: Todo) {
        repository.updateTask(todo)
    }

    suspend fun deleteTask(todo: Todo) {
        repository.deleteTask(todo)
    }

    suspend fun importFromJsonIfNeeded(json: String) {
        repository.importFromJsonIfNeeded(json)
    }
}