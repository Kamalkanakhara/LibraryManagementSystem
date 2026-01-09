data class Book(
    val id : Int,
    var title: String,
    var author: String,
    var isAvailable: Boolean=true

)

data class IssuedBook (
        val bookId: Int,
        val studentName: String
        )