package com.example.a5_prac_4.domain.repository

import com.example.a5_prac_4.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTasks(): Flow<List<Todo>>
    suspend fun insertTask(todo: Todo)
    suspend fun updateTask(todo: Todo)
    suspend fun deleteTask(todo: Todo)
    suspend fun importFromJsonIfNeeded(json: String)
}