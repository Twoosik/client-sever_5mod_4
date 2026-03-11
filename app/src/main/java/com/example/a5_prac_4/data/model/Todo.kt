package com.example.a5_prac_4.domain.model

data class Todo(
    val id: Int = 0,
    val title: String,
    val isCompleted: Boolean = false
)