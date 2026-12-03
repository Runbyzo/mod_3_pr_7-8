package com.runbyzo.mod_3_pr_7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.runbyzo.mod_3_pr_7.data.local.TodoJsonDataSource
import com.runbyzo.mod_3_pr_7.data.repository.TodoRepositoryImpl
import com.runbyzo.mod_3_pr_7.domain.usecase.GetTodosUseCase
import com.runbyzo.mod_3_pr_7.domain.usecase.ToggleTodoUseCase
import com.runbyzo.mod_3_pr_7.navigation.TodoNavigation
import com.runbyzo.mod_3_pr_7.presentation.viewmodel.TodoViewModel
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // Composition root:
        // здесь собираются зависимости Data -> Domain -> Presentation.

        val dataSource = TodoJsonDataSource(applicationContext)

        val repository = TodoRepositoryImpl(dataSource)

        val getTodos = GetTodosUseCase(repository)

        val toggleTodo = ToggleTodoUseCase(repository)

        val factory = object : ViewModelProvider.Factory {

            @Suppress("UNCHECKED_CAST")

            override fun <T : ViewModel> create(
                modelClass: Class<T>
            ): T {

                if (modelClass.isAssignableFrom(
                        TodoViewModel::class.java
                    )
                ) {

                    return TodoViewModel(
                        getTodos,
                        toggleTodo
                    ) as T
                }

                throw IllegalArgumentException(
                    "Unknown ViewModel class: ${modelClass.name}"
                )
            }
        }

        val viewModel = ViewModelProvider(
            this,
            factory
        )[TodoViewModel::class.java]

        setContent {

            MaterialTheme {

                Surface {

                    TodoNavigation(viewModel)
                }
            }
        }
    }
}