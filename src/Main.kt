fun main(){
    while(true){
        println("\n===== LIBRARY MANAGEMENT SYSTEM =====")
        println("1. Add Book")
        println("2. View All Books")
        println("3. Search Book")
        println("4. Issue Book")
        println("5. Return Book")
        println("6. Delete Book")
        println("7. Exit")
        print("Enter your Choice: ")

        when (readln().toIntOrNull()){
            1-> LibraryServices.addBook()
            2-> LibraryServices.viewBooks()
            3-> LibraryServices.searchBook()
            4-> LibraryServices.issueBook()
            5-> LibraryServices.returnBook()
            6-> LibraryServices.deleteBook()
            7-> {
            println("Thank you for using the Library Management System!")
            break
        }
            else -> println("Invalid choice! Try again.")
        }
    }
}