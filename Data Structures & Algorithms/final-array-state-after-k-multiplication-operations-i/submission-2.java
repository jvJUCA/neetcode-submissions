class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        
        int[] res = nums;

        for(int i = 0; i < k; i++) {
        int min = nums[0];
        int minIndex = 0;
            for(int b = 0; b < nums.length; b++) {
                if(min > nums[b]) {
                    min = nums[b];
                    minIndex = b;
                }
            }
            nums[minIndex] *= multiplier;
        }
        return nums;
    }
}
