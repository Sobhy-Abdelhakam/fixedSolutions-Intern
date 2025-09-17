package lab2

abstract class Shape(protected val dim: Double = 0.0) {
    abstract fun calcArea(): Double
}