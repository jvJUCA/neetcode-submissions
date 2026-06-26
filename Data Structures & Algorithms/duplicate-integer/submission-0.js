class Solution {
    /**
     * @param {number[]} nums
     * @return {boolean}
     */
    hasDuplicate(nums) {
        for (let i = 0; i < nums.length; i++) {
            for (let b = i + 1; b < nums.length; b++) {
                if(nums[i] === nums[b]) return true
            }
        }
        return false
    }
}
