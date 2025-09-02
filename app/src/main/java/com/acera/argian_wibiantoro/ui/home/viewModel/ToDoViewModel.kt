package com.acera.argian_wibiantoro.ui.home.viewModel

import TodoModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acera.argian_wibiantoro.data.repository.ApiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class TodoState {
    object Loading : TodoState()
    data class SuccessList(val data: List<TodoModel>) : TodoState()
    data class SuccessItem(val data: TodoModel) : TodoState()
    data class Error(val message: String) : TodoState()
}


class TodoViewModel(private val repository: ApiRepository) : ViewModel() {

    private val _todoState = MutableStateFlow<TodoState>(TodoState.Loading)
    val todoState: StateFlow<TodoState> get() = _todoState

    fun getAllTodos() {
        viewModelScope.launch {
            _todoState.value = TodoState.Loading
            try {
                val response = repository.getAllToDoList()
                if (response.isSuccessful) {
                    _todoState.value =
                        TodoState.SuccessList(response.body() ?: emptyList())
                } else {
                    _todoState.value = TodoState.Error("Error: ${response.message()}")
                }
            } catch (e: Exception) {
                _todoState.value = TodoState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun getTodoDetail(id: Int) {
        viewModelScope.launch {
            _todoState.value = TodoState.Loading
            try {
                val response = repository.getToDoById(id)
                if (response.isSuccessful) {
                    val todo = response.body()
                    if (todo != null) {
                        _todoState.value = TodoState.SuccessItem(todo)
                    } else {
                        _todoState.value = TodoState.Error("Todo not found")
                    }
                } else {
                    _todoState.value = TodoState.Error("Error: ${response.message()}")
                }
            } catch (e: Exception) {
                _todoState.value = TodoState.Error(e.message ?: "Unknown error")
            }
        }
    }

}
