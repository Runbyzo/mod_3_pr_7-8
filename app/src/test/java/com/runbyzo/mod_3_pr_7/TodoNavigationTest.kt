package com.runbyzo.mod_3_pr_7

import com.runbyzo.mod_3_pr_7.domain.model.TodoItem
import com.runbyzo.mod_3_pr_7.domain.repository.TodoRepository
import com.runbyzo.mod_3_pr_7.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class GetTodosUseCaseTest {

    private val fakeRepository = object : TodoRepository {

        override suspend fun getTodos(): List<TodoItem> {
            return listOf(
                TodoItem(1, "Купить молоко", "2 литра", false),
                TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
                TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture", false)
            )
        }

        override suspend fun toggleTodo(id: Int) {}
    }

    @Test
    fun getTodos_returnsThreeTasks() = runBlocking {
        val useCase = GetTodosUseCase(fakeRepository)

        val result = useCase()

        assertEquals(3, result.size)
    }
}