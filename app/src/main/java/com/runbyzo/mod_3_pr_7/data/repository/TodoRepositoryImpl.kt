package com.runbyzo.mod_3_pr_7.data.repository

import com.runbyzo.mod_3_pr_7.data.local.TodoJsonDataSource
import com.runbyzo.mod_3_pr_7.domain.model.TodoItem
import com.runbyzo.mod_3_pr_7.domain.repository.TodoRepository

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {

        val current = cachedTodos ?: dataSource.getTodos()
            .map { dto ->
                TodoItem(
                    dto.id,
                    dto.title,
                    dto.description,
                    dto.isCompleted
                )
            }
            .toMutableList()
            .also {
                cachedTodos = it
            }

        return current.toList()
    }

    override suspend fun toggleTodo(id: Int) {

        val todos = cachedTodos
            ?: getTodos().toMutableList().also {
                cachedTodos = it
            }

        val index = todos.indexOfFirst { it.id == id }

        if (index >= 0) {

            val item = todos[index]

            todos[index] = item.copy(
                isCompleted = !item.isCompleted
            )
        }
    }
}