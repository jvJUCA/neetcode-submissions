class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        
        int n = nums.length;

        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> {
            if(nums[a] == nums[b]) return a - b;
            
            return nums[a] - nums[b];
        });

        for(int i = 0; i < n; i++) {
            heap.add(i);
        }

        for(int i = 0; i < k; i++) {

            int index = heap.poll();
            nums[index] *= multiplier;
            heap.add(index);

        }

        return nums;
    }
}