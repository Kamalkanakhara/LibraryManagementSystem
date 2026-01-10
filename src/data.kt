  data class Book(
    val id : Int,
    val title: String,
    val author: String,
    var isAvailable: Boolean=true

)

  data class IssuedBook (
        val bookId: Int,
        var studentName: String
        )