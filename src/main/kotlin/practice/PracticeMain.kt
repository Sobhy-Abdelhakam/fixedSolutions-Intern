package practice

fun main(){
    val groupAnagramResult = groupAnagrams(arrayOf("eat", "tea", "tan", "ate", "nat", "bat"))
    println(groupAnagramResult) // [["bat"],["nat","tan"],["ate","eat","tea"]]

    val twoSumResult = twoSum(intArrayOf(2,7,11,15), 9)
    println(twoSumResult) // [0,1]
}