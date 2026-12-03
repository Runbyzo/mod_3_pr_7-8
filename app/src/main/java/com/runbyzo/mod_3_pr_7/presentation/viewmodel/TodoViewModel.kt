package com.runbyzo.mod_3_pr_7.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.runbyzo.mod_3_pr_7.domain.model.TodoItem
import com.runbyzo.mod_3_pr_7.domain.usecase.GetTodosUseCase
import com.runbyzo.mod_3_pr_7.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoUiState {

    data object Loading : TodoUiState

    data class Content(
        val todos: List<TodoItem>
    ) : TodoUiState

    data class Error(
        val message: String
    ) : TodoUiState
}

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<TodoUiState>(TodoUiState.Loading)

    val uiState = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    fun loadTodos() {

        viewModelScope.launch {

            _uiState.value = TodoUiState.Loading

            runCatching {
                getTodosUseCase()
            }
                .onSuccess {
                    _uiState.value = TodoUiState.Content(it)
                }
                .onFailure {
                    _uiState.value = TodoUiState.Error(
                        "Не удалось загрузить задачи: ${
                            it.localizedMessage ?: "неизвестная ошибка"
                        }"
                    )
                }
        }
    }

    fun toggleTodo(id: Int) {

        viewModelScope.launch {

            runCatching {
                toggleTodoUseCase(id)
                getTodosUseCase()
            }
                .onSuccess {
                    _uiState.value = TodoUiState.Content(it)
                }
                .onFailure {
                    _uiState.value = TodoUiState.Error(
                        "Не удалось изменить задачу"
                    )
                }
        }
    }
}