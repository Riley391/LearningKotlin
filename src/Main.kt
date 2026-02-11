fun main() {
    while (true) {
        println("Welcome to Pay's Programs")
        println("Enter the number for the program you'd like to access, or X to exit")
        println("1: Todo-List, 2: Guess The Number, 3: Calculator")
        when (readln().uppercase()) {
            "1" -> TodoList().main()
            "2" -> GuessTheNumber().main()
            "3" -> Calculator().main()
            "X" -> break
        }
     }
}