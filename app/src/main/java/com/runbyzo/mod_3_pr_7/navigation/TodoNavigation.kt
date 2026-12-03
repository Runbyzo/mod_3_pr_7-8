package com.runbyzo.mod_3_pr_7.navigation

import com.runbyzo.mod_3_pr_7.presentation.viewmodel.TodoViewModel

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.runbyzo.mod_3_pr_7.presentation.ui.screen.TodoDetailScreen
import com.runbyzo.mod_3_pr_7.presentation.ui.screen.TodoListScreen
import com.runbyzo.mod_3_pr_7.presentation.viewmodel.TodoUiState
import kotlin.collections.orEmpty
import com.runbyzo.mod_3_pr_7.domain.model.TodoItem

private object Routes {

    const val LIST = "todo_list"

    const val DETAIL = "todo_detail/{todoId}"

    fun detail(todoId: Int) = "todo_detail/$todoId"
}

@Composable
fun TodoNavigation(
    viewModel: TodoViewModel
) {

    val navController = rememberNavController()

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val todos = (state as? TodoUiState.Content)
        ?.todos
        .orEmpty()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {

        composable(Routes.LIST) {

            TodoListScreen(

                state = state,

                onTodoClick = { id ->
                    navController.navigate(
                        Routes.detail(id)
                    )
                },

                onToggleTodo = viewModel::toggleTodo
            )
        }

        composable(

            route = Routes.DETAIL,

            arguments = listOf(
                navArgument("todoId") {
                    type = NavType.IntType
                }
            )

        ) { entry ->

            val id = entry.arguments?.getInt("todoId")

            TodoDetailScreen(

                todo = todos.firstOrNull {
                    it.id == id
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}