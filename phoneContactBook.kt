data class Contact(val name: String, val phone: String, val email: String)

fun main() {
    val contacts = mutableListOf<Contact>()

    while (true) {
        println("\n===== Contact Book =====")
        println("1. Add Contact")
        println("2. View Contacts")
        println("3. Search Contact")
        println("4. Exit")
        print("Choose an option: ")

        when (readLine()) {
            "1" -> {
                print("Enter name: ")
                val name = readLine() ?: "Unknown"
                print("Enter phone: ")
                val phone = readLine() ?: "N/A"
                print("Enter email: ")
                val email = readLine() ?: "N/A"

                contacts.add(Contact(name, phone, email))
                println("Contact added successfully.")
            }
            "2" -> {
                if (contacts.isEmpty()) {
                    println("No contacts found.")
                } else {
                    contacts.forEachIndexed { index, contact ->
                        println("${index + 1}. Name: ${contact.name}, Phone: ${contact.phone}, Email: ${contact.email}")
                    }
                }
            }
            "3" -> {
                print("Enter name to search: ")
                val searchName = readLine() ?: ""
                val result = contacts.filter { it.name.contains(searchName, ignoreCase = true) }

                if (result.isEmpty()) {
                    println("No contact found.")
                } else {
                    result.forEach { println("Name: ${it.name}, Phone: ${it.phone}, Email: ${it.email}") }
                }
            }
            "4" -> return
            else -> println("Invalid option.")
        }
    }
}
