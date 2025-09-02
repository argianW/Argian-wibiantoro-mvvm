package com.acera.argian_wibiantoro.ui.home.activity

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.acera.argian_wibiantoro.data.remote.ApiClient
import com.acera.argian_wibiantoro.data.repository.ApiRepository
import com.acera.argian_wibiantoro.databinding.ActivityDetailTodoBinding
import com.acera.argian_wibiantoro.factory.ViewModelFactory
import com.acera.argian_wibiantoro.ui.home.viewModel.TodoState
import com.acera.argian_wibiantoro.ui.home.viewModel.TodoViewModel
import kotlinx.coroutines.flow.collectLatest

class DetailTodoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailTodoBinding

    private val viewModel: TodoViewModel by viewModels {
        ViewModelFactory(ApiRepository(ApiClient.retrofitService))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailTodoBinding.inflate(layoutInflater)
        setContentView(binding.root)
// Ambil data dari Intent
        val id = intent.getIntExtra("EXTRA_TODO_ID", -1)
        observeTodos()

        viewModel.getTodoDetail(id)

    }

    private fun observeTodos() {
        lifecycleScope.launchWhenStarted {
            viewModel.todoState.collectLatest { state ->
                when (state) {
                    is TodoState.Loading -> {
                    }
                    is TodoState.SuccessItem -> {

                        binding.tvDetailTitle.text = state.data.title
                        binding.tvDetailStatus.text = if (state.data.completed == true) {
                            "Status: Completed"
                        } else {
                            "Status: Not Completed"
                        }
                    }
                    is TodoState.Error -> {
                        Toast.makeText(
                            this@DetailTodoActivity,
                            state.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    is TodoState.SuccessList -> TODO()
                }
            }
        }
    }

}
