package com.example.a5_prac_4.presentation.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a5_prac_4.domain.model.Todo

@Composable
fun TodoItem(
    todo: Todo,
    completedColorEnabled: Boolean,
    onToggleCompleted: (Todo) -> Unit,
    onDelete: (Todo) -> Unit,
    onUpdateTitle: (Todo, String) -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    var editText by remember(todo.id, todo.title) { mutableStateOf(todo.title) }

    val cardColors = if (todo.isCompleted && completedColorEnabled) {
        CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    } else {
        CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = cardColors
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row {
                    Checkbox(
                        checked = todo.isCompleted,
                        onCheckedChange = { onToggleCompleted(todo) }
                    )
                    Text(
                        text = todo.title,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }

            if (isEditing) {
                OutlinedTextField(
                    value = editText,
                    onValueChange = { editText = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Изменить задачу") }
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = {
                            onUpdateTitle(todo, editText)
                            isEditing = false
                        }
                    ) {
                        Text("Сохранить")
                    }

                    TextButton(
                        onClick = {
                            editText = todo.title
                            isEditing = false
                        }
                    ) {
                        Text("Отмена")
                    }
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { isEditing = true }) {
                        Text("Изменить")
                    }

                    TextButton(onClick = { onDelete(todo) }) {
                        Text("Удалить")
                    }
                }
            }
        }
    }
}