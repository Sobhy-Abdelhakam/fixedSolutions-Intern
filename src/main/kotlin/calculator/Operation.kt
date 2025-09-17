package calculator

import kotlin.math.pow

enum class Operation(private val symbol: Char, val action: (Int, Int) -> Double) {
    ADD('+', { a, b -> (a + b).toDouble() }),
    SUBTRACT('-', { a, b -> (a - b).toDouble() }),
    MULTIPLY('*', { a, b -> (a * b).toDouble() }),
    DIVIDE('/', { a, b -> if (b != 0) a / b.toDouble() else throw IllegalArgumentException("Division by zero") }),
    POWER('^', { a, b -> a.toDouble().pow(b.toDouble()) });

    override fun toString(): String {
        return "${ordinal + 1}. $name ($symbol)"
    }
}