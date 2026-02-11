class TodoList {
    fun main() {
        println("Welcome to your todo list")
        mainLoop()
        println("Thank you for choosing 'Todo List by Pay'")
    }

    private fun mainLoop() {
        var todoList: MutableList<String> = mutableListOf()
        while (true) {
            printList(todoList)
            println("Add - A, Delete - D, Exit - X")
            val selection = readln()
            when (selection.uppercase()) {
                "A" -> todoList = addItem(todoList)
                "D" -> todoList = deleteItem(todoList)
                "X" -> break
                else -> println("Please select an option from the menu")
            }
        }
    }

    private fun addItem(todoList: MutableList<String>): MutableList<String> {
        println("What would you like to add to your todo list?")
        todoList.add(readln())
        return todoList
    }

    private fun deleteItem(todoList: MutableList<String>): MutableList<String> {
        println("Which item would you like to delete?")
        todoList.removeAt(readln().toInt() - 1)
        return todoList
    }

    private fun printList(todoList: MutableList<String>) {
        if (todoList.isNotEmpty()) {
            var i = 1
            for (item in todoList) {
                println("$i: $item")
                i++
            }
        }
    }
}