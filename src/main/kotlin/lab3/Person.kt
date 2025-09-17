package lab3

data class Person(
    val name: String,
    val address: Address
)

data class Address(
    val streetName: String,
    val city: String,
    val building: Building
)

enum class Building {
    VILLA,
    APARTMENT,
}
