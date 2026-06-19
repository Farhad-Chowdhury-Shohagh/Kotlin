import kotlin.random.Random

fun main() {
    println("===== Number Guessing Game =====")
    val secretNumber = Random.nextInt(1, 101)
    var attempts = 7

    println("Guess a number between 1 and 100. You have 7 chances.")

    while (attempts > 0) {
        print("Enter your guess: ")
        val guess = readLine()?.toIntOrNull()

        if (guess == null) {
            println("Please enter a valid number.")
            continue
        }

        when {
            guess == secretNumber -> {
                println("Congratulations! You guessed the correct number.")
                return
            }
            guess < secretNumber -> println("Too low!")
            else -> println("Too high!")
        }

        attempts--
        println("Attempts left: $attempts")
    }

    println("Game over! The correct number was $secretNumber")
}
