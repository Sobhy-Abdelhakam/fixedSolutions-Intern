package lab2

import kotlin.math.PI

class Circle(radius: Double = 0.0): Shape(radius) {
    override fun calcArea(): Double {
        return PI * dim * dim
    }
}