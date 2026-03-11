package com.example.a5_prac_4

import android.app.Application
import androidx.room.Room
import com.example.a5_prac_4.data.local.TodoDatabase
import com.example.a5_prac_4.data.preferences.UserPreferencesRepository
import com.example.a5_prac_4.data.repository.TodoRepositoryImpl
import com.example.a5_prac_4.domain.usecase.GetTodosUseCase
import com.example.a5_prac_4.domain.usecase.UpdateTodoUseCase

class TodoApplication : Application() {

    lateinit var database: TodoDatabase
    lateinit var repository: TodoRepositoryImpl
    lateinit var userPreferencesRepository: UserPreferencesRepository
    lateinit var getTodosUseCase: GetTodosUseCase
    lateinit var updateTodoUseCase: UpdateTodoUseCase

    override fun onCreate() {
        super.onCreate()

        database = Room.databaseBuilder(
            applicationContext,
            TodoDatabase::class.java,
            "todo_database"
        ).build()

        repository = TodoRepositoryImpl(database.todoDao())
        userPreferencesRepository = UserPreferencesRepository(applicationContext)
        getTodosUseCase = GetTodosUseCase(repository)
        updateTodoUseCase = UpdateTodoUseCase(repository)
    }
}