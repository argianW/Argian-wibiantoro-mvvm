package com.acera.argian_wibiantoro.data.remote.api

import TodoModel
import TodosResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("todos")
    suspend fun getAllTodos(): Response<List<TodoModel>>

    @GET("todos/{id}")
    suspend fun getTodoById(
        @Path("id") id: Int
    ): Response<TodoModel>
}
