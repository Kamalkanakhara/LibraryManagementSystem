
object LibraryServices{
     val books = mutableListOf<Book>()
     val issuedBooks= mutableListOf<IssuedBook>()


    //Function to add Books
    fun addBook(){
        print("Enter Book Id: ")
        val id = readln().toInt()
        //.any checks whether the book with sane id exists or not and it.id compares the id with given id
        if (books.any{it.id==id}){
            println("Book with this id already exist")
            return
        }
        print("Enter Book Title: ")
        val title=readln().toString().uppercase()
        if(books.any{it.title==title}){
            println("Book with this name already Exist")
            return
        }
        print("Enter Author Name: ")
        val author=readln()
        books.add(Book(id,title,author))
        println("Book added successfully")
    }


    //Function to search a book
    fun searchBook(){
        print("Enter Book Name to search: ")
        val name= readln()
//Find and returns the book if the book name matches from the list
        val  book= books.find { book->book.title== name }
        println(book ?: "Book not found.")
    }

    //Function to issue a book
    fun issueBook(){
            print("Enter Book Id to issue:  ")
            val id= readln().toInt()
// find and returns the book if id matches or provides null if not found
           val book= books.find { it.id==id}
           if(book!=null && book.isAvailable){
                print("Enter Student name: ")
                val Name= readln()

               book.isAvailable=false
                issuedBooks.add(IssuedBook(id,Name))
                println("Book Issued Successfully")
            }else{
            println("Book not available or not found.")
           }
    }
    //Function to view Books
    fun viewBooks() {
        if (books.isEmpty()) {
            println("Books Not available")
            return
        } else {
            println("/n-----Books List-----")
            for(book in books ){
                if(book.isAvailable) {
                    println(
                        "ID: ${book.id}\n" +
                                "Title: ${book.title}\n"+
                                "Author: ${book.author}\n" +
                                "Status: Available\n"
                    )
                }
                else{
                     val issuedBook = issuedBooks.find { it.bookId==book.id }
                    val studentName: String
                    if (issuedBook!=null){
                        studentName= issuedBook.studentName
                    }
                    else{
                        studentName="Unknown"
                    }
                    println(
                        "ID: ${book.id}\n" +
                                "Title: ${book.title}\n" +
                                "Author: ${book.author}\n" +
                                "Owner: $studentName\n "+
                                "Status: Issued\n"
                    )

                }
            }
        }
    }

    //Function to return a book
    fun returnBook(){
        print("Enter Book id to return : ")
        val id= readln().toInt()

        val book= books.find { it.id==id }
        val issued= issuedBooks.find { it.bookId==id }

        if(book!=null && issued!=null){
            book.isAvailable=true
            issuedBooks.remove(issued)
            println("Book returned successfully.")
        }else{
            println("Invalid return request")
        }
    }

    //Function to delete a book
    fun deleteBook(){
        print("Enter Book id to delete : ")
        val id= readln().toInt()

        val remove=books.removeIf { it.id==id }
        if(remove){
            println("Book removed successfully.")
        }else{
            println("Book not found.")
        }
    }
}