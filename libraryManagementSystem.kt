data class Book(val id: Int, val title: String, val author: String)

fun main() {
    val books = mutableListOf<Book>()

    while (true) {
        println("\n===== Library Management System =====")
        println("1. Add Book")
        println("2. View Books")
        println("3. Search Book")
        println("4. Remove Book")
        println("5. Exit")
        print("Choose an option: ")

        when (readLine()) {
            "1" -> {
                print("Enter book ID: ")
                val id = readLine()?.toIntOrNull() ?: 0
                print("Enter book title: ")
                val title = readLine() ?: "Unknown"
                print("Enter author name: ")
                val author = readLine() ?: "Unknown"

                books.add(Book(id, title, author))
                println("Book added successfully.")
            }
            "2" -> {
                if (books.isEmpty()) {
                    println("No books available.")
                } else {
                    books.forEach { println("ID: ${it.id}, Title: ${it.title}, Author: ${it.author}") }
                }
            }
            "3" -> {
                print("Enter book title to search: ")
                val title = readLine() ?: ""
                val result = books.filter { it.title.contains(title, ignoreCase = true) }

                if (result.isEmpty()) {
                    println("No book found.")
                } else {
                    result.forEach { println("ID: ${it.id}, Title: ${it.title}, Author: ${it.author}") }
                }
            }
            "4" -> {
                print("Enter book ID to remove: ")
                val id = readLine()?.toIntOrNull()
                val removed = books.removeIf { it.id == id }

                if (removed) println("Book removed successfully.") else println("Book not found.")
            }
            "5" -> return
            else -> println("Invalid option.")
        }
    }
}
