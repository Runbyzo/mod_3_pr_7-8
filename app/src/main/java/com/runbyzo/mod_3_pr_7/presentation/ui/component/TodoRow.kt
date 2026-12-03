package com.runbyzo.mod_3_pr_7.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.runbyzo.mod_3_pr_7.domain.model.TodoItem

@Composable
fun TodoRow(
    todo: TodoItem,
    onClick: () -> Unit,
    onToggleTodo: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(text = todo.title)
                Text(text = todo.description)
            }

            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = {
                    onToggleTodo(todo.id)
                },
                modifier = Modifier.testTag("todo_checkbox_${todo.id}")
            )
        }
    }
}