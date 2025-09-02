package com.acera.argian_wibiantoro.data.repository

import com.acera.argian_wibiantoro.data.remote.api.ApiService

class ApiRepository(private val api: ApiService) {
    suspend fun getAllToDoList() = api.getAllTodos()

    suspend fun getToDoById(id: Int) = api.getTodoById(id)

}
