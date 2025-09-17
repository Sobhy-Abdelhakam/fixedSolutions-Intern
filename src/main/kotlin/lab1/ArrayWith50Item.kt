package lab1

fun arrayTask() {
    val randomArrayWith50Item = IntArray(
        size = 50,
        init = { (1..500).random() }
    )
//    for (x in randomArrayWith50Item) {
//        if (x % 7 == 0) {
//            println(x)
//        }
//    }
    randomArrayWith50Item.map { num -> if(num %7 == 0) println(num) }
}