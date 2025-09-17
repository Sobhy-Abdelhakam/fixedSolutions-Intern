package lab2

class Triangle(base: Double = 0.0, private val height: Double = 0.0): Shape(base) {
    override fun calcArea(): Double {
        return 0.5 * dim * height
    }
}