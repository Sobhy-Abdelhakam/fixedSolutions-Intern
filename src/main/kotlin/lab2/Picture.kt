package lab2

class Picture(private val s1: Shape, private val s2: Shape, private val s3: Shape) {
    fun sumAreas(): Double {
        return s1.calcArea() + s2.calcArea() + s3.calcArea()
    }
}