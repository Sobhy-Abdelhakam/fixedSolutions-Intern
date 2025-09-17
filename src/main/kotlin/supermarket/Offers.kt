package supermarket

val offers = setOf(
    "Apple",
    "Milk",
    "Cheese",
)

fun intersectionBetweenCartAndOffers() = offers.intersect(cart.toSet())


fun cartItemNotInOffers() = cart.subtract(offers)

fun cartUnionWithAnotherSet(products: Set<String>) = cart union products