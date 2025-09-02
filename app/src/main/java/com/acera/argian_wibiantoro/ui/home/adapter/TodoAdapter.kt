package com.acera.argian_wibiantoro.ui.home.adapter

import TodoModel
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.acera.argian_wibiantoro.databinding.ItemCardBinding

class TodoAdapter(
    private val onItemClick: (TodoModel) -> Unit
) : RecyclerView.Adapter<TodoAdapter.MainViewHolder>() {

    private var todoList: List<TodoModel> = emptyList()

    fun setTodo(todo: List<TodoModel>) {
        this.todoList = todo
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MainViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemCardBinding.inflate(inflater, parent, false)
        return MainViewHolder(binding, onItemClick)
    }

    override fun onBindViewHolder(holder: MainViewHolder, position: Int) {
        val todo = todoList[position]
        holder.bind(todo)
    }

    override fun getItemCount(): Int = todoList.size

    class MainViewHolder(
        private val binding: ItemCardBinding,
        private val onItemClick: (TodoModel) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(todo: TodoModel) {
            binding.tvTitle.text = todo.title
            binding.tvStatus.text =
                if (todo.completed == true) "Status : Complete"
                else "Status : Not Complete"

            binding.root.setOnClickListener {
                onItemClick(todo)
            }
        }
    }
}

