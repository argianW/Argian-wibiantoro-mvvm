import com.google.gson.annotations.SerializedName

data class TodoModel(

    @field:SerializedName("userId")
    val userId: Int? = null,

    @field:SerializedName("id")
    val id: Int? = null,

    @field:SerializedName("title")
    val title: String? = null,

    @field:SerializedName("completed")
    val completed: Boolean? = null
)

data class TodosResponse(

    @field:SerializedName("data")
    val data: List<TodoModel>? = null
)