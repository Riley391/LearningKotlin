class Calculator {
    fun main() {
        println("Welcome to calculator!")
        while (true) {
            println("Please Select your Operation")
            println("A: Add, S: Subtract, M: Multiply, D: Divide, X: Exit")
            when (readln().uppercase()) {
                "A" -> doTheOperation("add", calcAdd)
                "S" -> doTheOperation("subtract", calcSubtract)
                "M" -> doTheOperation("multiply", calcMultiply)
                "D" -> doTheOperation("divide", calcDivide)
                "X" -> break
            }
        }
    }

    fun doTheOperation(opName: String, opFun: (Int, Int) -> Int) {
        println("Please enter your numbers to $opName")
        val firstInput = readln().toInt()
        val secondInput = readln().toInt()
        println("The answer is ${opFun(firstInput, secondInput)}!")
    }

    val calcAdd = fun(a: Int, b: Int) = a + b
    val calcSubtract = fun(a: Int, b: Int) = a - b
    val calcMultiply = fun(a: Int, b: Int) = a * b
    val calcDivide = fun(a: Int, b: Int) = a / b
}