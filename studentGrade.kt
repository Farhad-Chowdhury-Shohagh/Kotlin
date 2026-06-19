fun main() {
    println("===== Student Grade Calculator =====")

    print("Enter student name: ")
    val name = readLine() ?: "Unknown"

    print("Enter marks out of 100: ")
    val marks = readLine()?.toIntOrNull() ?: 0

    val grade = when {
        marks >= 80 -> "A+"
        marks >= 70 -> "A"
        marks >= 60 -> "B"
        marks >= 50 -> "C"
        marks >= 40 -> "D"
        else -> "Fail"
    }

    println("\nStudent Name: $name")
    println("Marks: $marks")
    println("Grade: $grade")
}
