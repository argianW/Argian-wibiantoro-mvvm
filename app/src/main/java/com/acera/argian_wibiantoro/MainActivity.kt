package com.acera.argian_wibiantoro

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.acera.argian_wibiantoro.data.remote.ApiClient
import com.acera.argian_wibiantoro.data.repository.ApiRepository
import com.acera.argian_wibiantoro.databinding.ActivityMainBinding
import com.acera.argian_wibiantoro.factory.ViewModelFactory
import com.acera.argian_wibiantoro.ui.home.activity.DetailTodoActivity
import com.acera.argian_wibiantoro.ui.home.adapter.TodoAdapter
import com.acera.argian_wibiantoro.ui.home.viewModel.TodoState
import com.acera.argian_wibiantoro.ui.home.viewModel.TodoViewModel
import kotlinx.coroutines.flow.collectLatest

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val adapter = TodoAdapter { todo ->
        val intent = Intent(this, DetailTodoActivity::class.java)
        intent.putExtra("EXTRA_TODO_ID", todo.id)
        startActivity(intent)
    }

    private val viewModel: TodoViewModel by viewModels {
        ViewModelFactory(ApiRepository(ApiClient.retrofitService))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvMain.layoutManager = LinearLayoutManager(this)
        binding.rvMain.adapter = adapter

        observeTodos()

        viewModel.getAllTodos()

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.getAllTodos()
        }
    }

    private fun observeTodos() {
        lifecycleScope.launchWhenStarted {
            viewModel.todoState.collectLatest { state ->
                when (state) {
                    is TodoState.Loading -> {
                        binding.progressBar.visibility = View.VISIBLE
                        binding.swipeRefresh.isRefreshing = false
                    }
                    is TodoState.SuccessList -> {
                        binding.progressBar.visibility = View.GONE
                        binding.swipeRefresh.isRefreshing = false
                        adapter.setTodo(state.data)
                    }
                    is TodoState.Error -> {
                        binding.progressBar.visibility = View.GONE
                        binding.swipeRefresh.isRefreshing = false
                        Toast.makeText(
                            this@MainActivity,
                            state.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }

                    is TodoState.SuccessItem -> TODO()
                    is TodoState.SuccessList -> TODO()
                }
            }
        }
    }
}
