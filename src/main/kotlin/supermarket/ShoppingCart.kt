package supermarket

import java.lang.Exception

val cart = mutableListOf<String>()

private fun addToCart(product: String) { cart.add(product) }

fun askUserToEnterProduct() {
    print("Enter product name to add to cart (or 'checkout'): ")
    val input = readlnOrNull()?.trim() ?: ""
    val test = readLine()
    if (input.equals("checkout", true)) return
    if (inventory.containsKey(input)) {
        addToCart(input)
        askUserToEnterProduct()
    } else {
        System.err.println("This item not in inventory")
    }
}

fun printCart() {
    println("Cart: $cart")
}

fun removeLastItemFromCart() {
    try {
        cart.removeLast()
    } catch (e: Exception) {
        System.err.println(e.message)
    }
}

fun cartItemWithoutDuplicates() = cart.distinct()

fun itemsQuantitiesMap() = cart.groupingBy { it }.eachCount()

fun sortTheCartAlphabetically() = cart.sorted()


