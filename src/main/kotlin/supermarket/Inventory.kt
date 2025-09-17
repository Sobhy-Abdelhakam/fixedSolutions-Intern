package supermarket

val inventory = mutableMapOf(
    "Apple" to 5.0,
    "Banana" to 3.0,
    "Milk" to 12.5,
    "Bread" to 7.0,
    "Cheese" to 25.0,
)

fun printInventory(){
    inventory.forEach { (product, price) -> println("$product -> $price") }
}


fun addOrUpdateProductPrice(key: String, value: Double){
    inventory[key] = value
}

fun removeProductFromInventory(key: String){
    inventory.remove(key)
}

fun mostExpensiveProduct() = inventory.maxByOrNull { it.value }

fun cheapestProduct() = inventory.minByOrNull { it.value }

fun averagePrice() = inventory.values.average()

