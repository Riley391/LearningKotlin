import kotlin.random.Random.Default.nextInt

class GuessTheNumber {
    fun main() {
        val min = 0
        val max = 100
        val randomNumber = nextInt(min, max)
        println("Welcome to Guess The Number!")
        var i = 1
        while (true) {
            print("Please enter your guess (from $min-$max): ")
            val guess = readln().toInt()
            if (guess == randomNumber) {
                println("You won in $i attempts!")
                break
            } else if (guess < randomNumber) {
                println("Attempt $i was too low!")
            } else if (guess == 1000) {
                println(randomNumber)
            } else {
                println("Attempt $i was too high!")
            }
            i++
        }
    }
}