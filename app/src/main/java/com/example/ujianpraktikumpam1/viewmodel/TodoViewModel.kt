package com.example.ujianpraktikumpam1.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.ujianpraktikumpam1.model.TodoItem

class TodoViewModel : ViewModel() {
    private val _todoList = mutableStateListOf<TodoItem>()
    val todoList: List<TodoItem> get() = _todoList

    fun addTodo(title: String, description: String) {
        val newId = if (_todoList.isEmpty()) 1 else _todoList.last().id + 1
        _todoList.add(TodoItem(newId, title, description))
    }

    fun deleteTodo(id: Int) {
        _todoList.removeAll { it.id == id }
    }

    fun toggleCompletion(id: Int) {
        val index = _todoList.indexOfFirst { it.id == id }
        if (index != -1) {
            val currentItem = _todoList[index]
            _todoList[index] = currentItem.copy(isCompleted = !currentItem.isCompleted)
        }
    }
}