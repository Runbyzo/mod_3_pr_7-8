package com.runbyzo.mod_3_pr_7.domain.usecase

import com.runbyzo.mod_3_pr_7.domain.repository.TodoRepository

class ToggleTodoUseCase(
    private val repository: TodoRepository
) {

    suspend operator fun invoke(id: Int) =
        repository.toggleTodo(id)
}