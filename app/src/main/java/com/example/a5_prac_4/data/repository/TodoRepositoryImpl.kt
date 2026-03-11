package com.example.a5_prac_4.data.repository

import com.example.a5_prac_4.data.local.TodoDao
import com.example.a5_prac_4.data.local.TodoEntity
import com.example.a5_prac_4.data.model.TodoJsonModel
import com.example.a5_prac_4.domain.model.Todo
import com.example.a5_prac_4.domain.repository.TodoRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    private val dao: TodoDao
) : TodoRepository {

    override fun getAllTasks(): Flow<List<Todo>> {
        return dao.getAllTasks().map { list ->
            list.map {
                Todo(
                    id = it.id,
                    title = it.title,
                    isCompleted = it.isCompleted
                )
            }
        }
    }

    override suspend fun insertTask(todo: Todo) {
        dao.insertTask(
            TodoEntity(
                id = todo.id,
                title = todo.title,
                isCompleted = todo.isCompleted
            )
        )
    }

    override suspend fun updateTask(todo: Todo) {
        dao.updateTask(
            TodoEntity(
                id = todo.id,
                title = todo.title,
                isCompleted = todo.isCompleted
            )
        )
    }

    override suspend fun deleteTask(todo: Todo) {
        dao.deleteTask(
            TodoEntity(
                id = todo.id,
                title = todo.title,
                isCompleted = todo.isCompleted
            )
        )
    }

    override suspend fun importFromJsonIfNeeded(json: String) {
        if (dao.getCount() > 0) return

        val type = object : TypeToken<List<TodoJsonModel>>() {}.type
        val jsonList: List<TodoJsonModel> = Gson().fromJson(json, type)

        val entities = jsonList.map {
            TodoEntity(
                title = it.title,
                isCompleted = it.isCompleted
            )
        }

        dao.insertAll(entities)
    }
}