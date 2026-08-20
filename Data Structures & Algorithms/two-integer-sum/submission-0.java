class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hash = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int faltando = target - nums[i];

            if (hash.containsKey(faltando)) {
                return new int[] {hash.get(faltando), i};
            }

            hash.put(nums[i], i);
        }

        return null;
    }
}
