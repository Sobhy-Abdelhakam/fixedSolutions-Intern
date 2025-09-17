package practice

fun twoSum(nums: IntArray, target: Int): IntArray {
    nums.forEachIndexed { index, item ->
        for (i in index+1..<nums.size){
            if (item + nums[i] == target){
                return intArrayOf(index, i)
            }
        }
    }
    return intArrayOf()
}