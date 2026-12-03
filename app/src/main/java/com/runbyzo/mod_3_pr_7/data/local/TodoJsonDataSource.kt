package com.runbyzo.mod_3_pr_7.data.local

import android.content.Context
import com.runbyzo.mod_3_pr_7.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoJsonDataSource(context: Context) {

    private val appContext = context.applicationContext
    private val gson = Gson()

    fun getTodos(): List<TodoItemDto> {

        val json = appContext.assets
            .open("todos.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<TodoItemDto>>() {}.type

        return gson.fromJson(json, type)
    }
}