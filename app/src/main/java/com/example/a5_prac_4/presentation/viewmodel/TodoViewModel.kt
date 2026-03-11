package com.example.a5_prac_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.a5_prac_4.data.preferences.UserPreferencesRepository
import com.example.a5_prac_4.domain.model.Todo
import com.example.a5_prac_4.domain.usecase.GetTodosUseCase
import com.example.a5_prac_4.domain.usecase.UpdateTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _tasks = MutableStateFlow<List<Todo>>(emptyList())
    val tasks: StateFlow<List<Todo>> = _tasks.asStateFlow()

    private val _completedColorEnabled = MutableStateFlow(true)
    val completedColorEnabled: StateFlow<Boolean> = _completedColorEnabled.asStateFlow()

    init {
        observeTasks()
        observePreferences()
    }

    private fun observeTasks() {
        viewModelScope.launch {
            getTodosUseCase().collectLatest { todoList ->
                _tasks.value = todoList
            }
        }
    }

    private fun observePreferences() {
        viewModelScope.launch {
            userPreferencesRepository.completedColorEnabledFlow.collectLatest { enabled ->
                _completedColorEnabled.value = enabled
            }
        }
    }

    fun importFromJson(json: String) {
        viewModelScope.launch {
            updateTodoUseCase.importFromJsonIfNeeded(json)
        }
    }

    fun addTask(title: String) {
        val trimmed = title.trim()
        if (trimmed.isBlank()) return

        viewModelScope.launch {
            updateTodoUseCase.insertTask(
                Todo(
                    title = trimmed,
                    isCompleted = false
                )
            )
        }
    }

    fun toggleTaskCompleted(todo: Todo) {
        viewModelScope.launch {
            updateTodoUseCase.updateTask(
                todo.copy(isCompleted = !todo.isCompleted)
            )
        }
    }

    fun updateTaskTitle(todo: Todo, newTitle: String) {
        val trimmed = newTitle.trim()
        if (trimmed.isBlank()) return

        viewModelScope.launch {
            updateTodoUseCase.updateTask(
                todo.copy(title = trimmed)
            )
        }
    }

    fun deleteTask(todo: Todo) {
        viewModelScope.launch {
            updateTodoUseCase.deleteTask(todo)
        }
    }

    fun setCompletedColorEnabled(enabled: Boolean) {
        viewModelScope.launch {
            userPreferencesRepository.setCompletedColorEnabled(enabled)
        }
    }

    class Factory(
        private val getTodosUseCase: GetTodosUseCase,
        private val updateTodoUseCase: UpdateTodoUseCase,
        private val userPreferencesRepository: UserPreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TodoViewModel(
                getTodosUseCase,
                updateTodoUseCase,
                userPreferencesRepository
            ) as T
        }
    }
}