package com.application.fakeapi.data

data class Todo(
    val userId: Int,
    val id: Int,
    val title: String,
    val completed: Boolean
)