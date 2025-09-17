package lab2

class Rectangle(width: Double = 0.0, private val height: Double = 0.0): Shape(width) {
    override fun calcArea(): Double {
        return dim * height
    }
}