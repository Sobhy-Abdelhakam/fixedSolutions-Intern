package lab1

fun calculator() {
    val operator = readOperationFromUser()

    if (operator !in 1..4) {
        System.err.println("Invalid operator")
        return
    }

    val firstNumber = readNumberFromUser("Enter first Number: ")
    if (firstNumber == null) {
        System.err.println("Invalid Number")
        return
    }
    val secondNumber = readNumberFromUser("Enter second Number: ")
    if (secondNumber == null) {
        System.err.println("Invalid Number")
        return
    }

    val result = when (operator) {
        1 -> firstNumber + secondNumber
        2 -> firstNumber - secondNumber
        3 -> firstNumber * secondNumber
        4 -> {
            if (secondNumber == 0.0) {
                System.err.println("Couldn't divide by zero")
                return
            }
            firstNumber / secondNumber
        }

        else -> 0.0
    }
    print("Result = $result")
}
fun readOperationFromUser(): Int?{
    println("Choose an operation:")
    println("1. Addition (+)")
    println("2. Subtraction (-)")
    println("3. Multiplication (*)")
    println("4. Division (/)")
    print("Enter your choice: ")
    return readln().toIntOrNull()
}
fun readNumberFromUser(message: String): Double?{
    print(message)
    return readln().toDoubleOrNull()
}