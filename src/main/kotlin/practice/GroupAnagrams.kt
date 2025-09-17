package practice

fun groupAnagrams(strs: Array<String>) : List<List<String>> {
    val groupSignatureMap = mutableMapOf<String, MutableList<String>>()

    for (word in strs){
        val signature = word.toCharArray().sorted().joinToString("")

        groupSignatureMap.putIfAbsent(signature, mutableListOf())
        groupSignatureMap[signature]?.add(word)
    }

    return groupSignatureMap.values.toList()
}