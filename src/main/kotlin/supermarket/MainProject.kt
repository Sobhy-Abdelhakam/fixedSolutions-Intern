package supermarket

fun main(){
    println("--- Inventory ---")
    printInventory()
    // Add a new product to inventory
    addOrUpdateProductPrice("Sugar", 30.0)
    // update an existing product
    addOrUpdateProductPrice("Milk", 15.0)
    // Remove a product from inventory
    removeProductFromInventory("Sugar")
    // Find most expensive and cheapest product
    println("Most expensive product: ${mostExpensiveProduct()}")
    println("Cheapest product: ${cheapestProduct()}")
    // Average price of products
    println("Average price: ${averagePrice()}")
    ///////////////////////////////
    println("/////////////////////////////")
    ///////////////////////////////
    askUserToEnterProduct()
    println("--- Cart Operations ---")
    // print cart
    printCart()
    // remove last item from cart
    removeLastItemFromCart()
    // print distinct products in cart
    println("Cart Without duplication: ${cartItemWithoutDuplicates()}")
    // Count occurrences of each product
    println("Cart Items with its count: ${itemsQuantitiesMap()}")
    // Sort cart alphabetically
    println("Sorted Cart: ${sortTheCartAlphabetically()}")
    ///////////////////////////////
    println("/////////////////////////////")
    ///////////////////////////////
    println("--- Offers ---")
    println("Cart Offers Intersection: ${intersectionBetweenCartAndOffers()}")
    println("Cart items not in offers: ${cartItemNotInOffers()}")
//    val cartWithNewSet = cartUnionWithAnotherSet(setOf())
//    println("Cart union with set: $cartWithNewSet")
    ///////////////////////////////
    println("/////////////////////////////")
    ///////////////////////////////
    println("--- Checkout ---")
//    println("Total bill: ${calculateTotalBill()}")
    printCheckout()

}