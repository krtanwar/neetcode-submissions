class Solution {
    fun hasDuplicate(nums: IntArray): Boolean {
        val seenSet = HashSet<Int>()
        for(num in nums){
            if(seenSet.contains(num)){
                return true
            }
            seenSet.add(num)
        }
        return false
    }
}
