package com.runbyzo.mod_3_pr_7.domain.repository

import com.runbyzo.mod_3_pr_7.domain.model.TodoItem

interface TodoRepository {

    suspend fun getTodos(): List<TodoItem>

    suspend fun toggleTodo(id: Int)
}