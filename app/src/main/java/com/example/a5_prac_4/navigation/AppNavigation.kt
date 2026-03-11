package com.example.a5_prac_4.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.a5_prac_4.presentation.ui.screen.TodoListScreen
import com.example.a5_prac_4.presentation.viewmodel.TodoViewModel

@Composable
fun AppNavigation(
    viewModel: TodoViewModel
) {
    val tasks by viewModel.tasks.collectAsState()
    val completedColorEnabled by viewModel.completedColorEnabled.collectAsState()

    TodoListScreen(
        tasks = tasks,
        completedColorEnabled = completedColorEnabled,
        onAddTask = viewModel::addTask,
        onToggleCompleted = viewModel::toggleTaskCompleted,
        onDeleteTask = viewModel::deleteTask,
        onUpdateTaskTitle = viewModel::updateTaskTitle,
        onCompletedColorChange = viewModel::setCompletedColorEnabled
    )
}