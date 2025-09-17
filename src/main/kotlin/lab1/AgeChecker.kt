package lab1

fun ageChecker() {
    val userInput = getInputFromUser()
    val age = getAgeFromInputString(userInput)

    val printMessage = if (age < 18) {
        "You are a minor"
    } else {
        "You are an adult"
    }
    println(printMessage)
}

fun getInputFromUser(): String {
    print("Enter your age: ")
    return readln()
}

fun getAgeFromInputString(input: String): Int {
    val age = if (input.isBlank()) {
        18
    } else {
        input.toInt()
    }
    return age
}