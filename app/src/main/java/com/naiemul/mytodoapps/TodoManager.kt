package com.naiemul.mytodoapps

import java.util.Date

object TodoManager {

    private val todoList = mutableListOf<Todo>()
    private var autoID = 1

    fun getAllTodos(): List<Todo> {
        return todoList.toList()
    }

    fun addTodo(title: String) {
        todoList.add(
            Todo(
                id = autoID++,
                title = title,
                createdAt = Date()
            )
        )
    }

    fun deleteTodo(id: Int) {
        todoList.removeIf { it.id == id }
    }
}

