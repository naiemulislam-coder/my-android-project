package com.naiemul.mytodoapps

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TodoViewModel : ViewModel() {

    private val _todoList = MutableLiveData<List<Todo>>()
    val todoList: LiveData<List<Todo>> = _todoList

    fun loadTodos() {
        _todoList.value = TodoManager.getAllTodos()
    }

    fun addTodo(title: String) {
        TodoManager.addTodo(title)
        loadTodos()
    }

    fun deleteTodo(id: Int) {
        TodoManager.deleteTodo(id)
        loadTodos()
    }
}

