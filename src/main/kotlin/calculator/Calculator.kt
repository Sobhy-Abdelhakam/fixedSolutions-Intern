package calculator

fun calculator(num1: Int, num2: Int, operation: (Int, Int) -> Double) = operation(num1, num2)

fun main(){
    println("Select the operation:")
    Operation.entries.forEach { println(it) }
    // read operation input
    print("Enter your choice (1-${Operation.entries.size}): ")
    val choice = readlnOrNull()?.toIntOrNull()
    val operation = choice?.let { Operation.entries.getOrNull(it - 1) }
    if (operation == null){
        System.err.println("Invalid operation")
        return
    }
    print("Enter first number: ")
    val firstNumber = readlnOrNull()?.toIntOrNull() ?: run {
        System.err.println("Enter a valid number")
        return
    }
    print("Enter second number: ")
    val secondNumber = readlnOrNull()?.toIntOrNull() ?: run {
        System.err.println("Enter a valid number")
        return
    }
    val result = try {
        calculator(firstNumber, secondNumber, operation.action)
    }catch (e: Exception){
        System.err.println(e.message)
        return
    }
    println("Result = $result")
}
