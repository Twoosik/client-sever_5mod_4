package com.example.a5_prac_4.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TodoDao {

    @Query("SELECT * FROM todo_table ORDER BY id DESC")
    fun getAllTasks(): Flow<List<TodoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TodoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tasks: List<TodoEntity>)

    @Update
    suspend fun updateTask(task: TodoEntity)

    @Delete
    suspend fun deleteTask(task: TodoEntity)

    @Query("SELECT COUNT(*) FROM todo_table")
    suspend fun getCount(): Int
}