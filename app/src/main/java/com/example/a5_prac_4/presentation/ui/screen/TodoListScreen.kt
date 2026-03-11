package com.example.a5_prac_4.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a5_prac_4.domain.model.Todo
import com.example.a5_prac_4.presentation.ui.component.TodoItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    tasks: List<Todo>,
    completedColorEnabled: Boolean,
    onAddTask: (String) -> Unit,
    onToggleCompleted: (Todo) -> Unit,
    onDeleteTask: (Todo) -> Unit,
    onUpdateTaskTitle: (Todo, String) -> Unit,
    onCompletedColorChange: (Boolean) -> Unit
) {
    var newTaskText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TodoList") },
                actions = {
                    Column(
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text("Цвет завершенных")
                        Switch(
                            checked = completedColorEnabled,
                            onCheckedChange = onCompletedColorChange
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = newTaskText,
                onValueChange = { newTaskText = it },
                label = { Text("Новая задача") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    onAddTask(newTaskText)
                    newTaskText = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Добавить задачу")
            }

            HorizontalDivider()

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(tasks, key = { it.id }) { todo ->
                    TodoItem(
                        todo = todo,
                        completedColorEnabled = completedColorEnabled,
                        onToggleCompleted = onToggleCompleted,
                        onDelete = onDeleteTask,
                        onUpdateTitle = onUpdateTaskTitle
                    )
                }
            }
        }
    }
}