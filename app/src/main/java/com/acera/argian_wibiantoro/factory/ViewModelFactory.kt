package com.acera.argian_wibiantoro.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.acera.argian_wibiantoro.data.repository.ApiRepository
import com.acera.argian_wibiantoro.ui.home.viewModel.TodoViewModel

class ViewModelFactory(private val repository: ApiRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(TodoViewModel::class.java) ->
                TodoViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
