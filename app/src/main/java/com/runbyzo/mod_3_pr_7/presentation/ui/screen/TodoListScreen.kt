package com.runbyzo.mod_3_pr_7.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.runbyzo.mod_3_pr_7.presentation.ui.component.TodoRow
import com.runbyzo.mod_3_pr_7.presentation.viewmodel.TodoUiState
import com.runbyzo.mod_3_pr_7.presentation.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    state: TodoUiState,
    onTodoClick: (Int) -> Unit,
    onToggleTodo: (Int) -> Unit
) {
    val viewModel: TodoViewModel = viewModel()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Мои задачи")
                }
            )
        }
    ) { padding ->

        when (state) {

            TodoUiState.Loading -> {

                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(padding),

                    contentAlignment = Alignment.Center
                ) {

                    CircularProgressIndicator()
                }
            }

            is TodoUiState.Error -> {

                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .padding(padding),

                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        state.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            is TodoUiState.Content -> {

                if (state.todos.isEmpty()) {

                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(padding),

                        contentAlignment = Alignment.Center
                    ) {

                        Text("Список задач пуст")
                    }

                } else {

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),

                        contentPadding = PaddingValues(
                            horizontal = 16.dp,
                            vertical = 12.dp
                        )
                    ) {

                        items(
                            state.todos,
                            key = { it.id }
                        ) { todo ->

                            TodoRow(
                                todo = todo,
                                onClick = {
                                    onTodoClick(todo.id)
                                },
                                onToggleTodo = { todoId ->
                                    viewModel.toggleTodo(todoId)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}