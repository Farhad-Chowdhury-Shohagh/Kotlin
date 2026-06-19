fun celsiusToFahrenheit(celsius: Double): Double {
    return (celsius * 9 / 5) + 32
}

fun fahrenheitToCelsius(fahrenheit: Double): Double {
    return (fahrenheit - 32) * 5 / 9
}

fun main() {
    println("===== Temperature Converter =====")
    println("1. Celsius to Fahrenheit")
    println("2. Fahrenheit to Celsius")
    print("Choose an option: ")

    when (readLine()) {
        "1" -> {
            print("Enter temperature in Celsius: ")
            val celsius = readLine()?.toDoubleOrNull() ?: 0.0
            println("Fahrenheit: ${celsiusToFahrenheit(celsius)}")
        }
        "2" -> {
            print("Enter temperature in Fahrenheit: ")
            val fahrenheit = readLine()?.toDoubleOrNull() ?: 0.0
            println("Celsius: ${fahrenheitToCelsius(fahrenheit)}")
        }
        else -> println("Invalid option.")
    }
}
