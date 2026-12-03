package com.runbyzo.mod_3_pr_7.domain.usecase

import com.runbyzo.mod_3_pr_7.domain.model.TodoItem
import com.runbyzo.mod_3_pr_7.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(): List<TodoItem> =
        repository.getTodos()
}