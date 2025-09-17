package supermarket

fun calculateTotalBill() = cart.sumOf { inventory[it]?: 0.0 }

// Dead Code
fun totalPriceForRepeatedItems(): Map<String, Double>{
    return itemsQuantitiesMap().mapValues { (product, qty) ->
        qty * (inventory[product] ?: 0.0)
    }
}

fun applyDiscount(total: Double, discountRate: Double = 0.10): Double {
    return if (total >= 100) total * (1 - discountRate) else total
}

fun buildCheckoutItems(): List<Checkout>{
    return itemsQuantitiesMap().map {(product, qty) ->
        val price = inventory[product] ?: 0.0
        Checkout(product, qty, price)
    }
}

fun printCheckout(){
    val items = buildCheckoutItems()
    val subtotal = calculateTotalBill()
    val finalTotal = applyDiscount(subtotal)

    items.forEach {
        println("${it.product}    ${it.quantity}    ${it.price}    ${it.subTotal}")
    }

    println("---------------")
    println("Subtotal: $subtotal")
    if (subtotal >= 100) {
        println("Discount (10%): ${subtotal -finalTotal}")
    }
    println("Final Total: $finalTotal")
    println("===================================")
}

data class Checkout(
    val product: String,
    val quantity: Int,
    val price: Double,
){
    // Derived attribute
    val subTotal: Double
        get() = quantity * price
}