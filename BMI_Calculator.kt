fun calculateBMI(weight: Double, height: Double): Double {
    return weight / (height * height)
}

fun main() {
    println("===== BMI Calculator =====")

    print("Enter your weight in kg: ")
    val weight = readLine()?.toDoubleOrNull() ?: 0.0

    print("Enter your height in meters: ")
    val height = readLine()?.toDoubleOrNull() ?: 1.0

    val bmi = calculateBMI(weight, height)

    val category = when {
        bmi < 18.5 -> "Underweight"
        bmi < 25.0 -> "Normal weight"
        bmi < 30.0 -> "Overweight"
        else -> "Obese"
    }

    println("Your BMI: %.2f".format(bmi))
    println("Category: $category")
}
