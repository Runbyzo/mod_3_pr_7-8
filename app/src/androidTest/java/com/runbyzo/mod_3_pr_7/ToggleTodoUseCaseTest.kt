package com.runbyzo.mod_3_pr_7

import com.runbyzo.mod_3_pr_7.domain.model.TodoItem
import com.runbyzo.mod_3_pr_7.domain.repository.TodoRepository
import com.runbyzo.mod_3_pr_7.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class ToggleTodoUseCaseTest {

    @Test
    fun toggleTodo_changesCompletionStatus() = runBlocking {

        val tasks = mutableListOf(
            TodoItem(1, "Купить молоко", "2 литра", false)
        )

        val fakeRepository = object : TodoRepository {

            override suspend fun getTodos() = tasks

            override suspend fun toggleTodo(id: Int) {
                val index = tasks.indexOfFirst { it.id == id }

                if (index != -1) {
                    tasks[index] = tasks[index].copy(
                        isCompleted = !tasks[index].isCompleted
                    )
                }
            }
        }

        val useCase = ToggleTodoUseCase(fakeRepository)

        useCase(1)

        assertEquals(true, tasks.first().isCompleted)
    }
}