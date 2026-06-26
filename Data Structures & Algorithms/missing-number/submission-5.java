class Solution {
    public int missingNumber(int[] nums) {
        int missing = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for (int i = 0; i <= nums.length; i++){
            if(map.containsKey(i)){
               if(map.get(i) == 0) {
                    missing = i;
                }
            } else {
                missing = i;
            }
        }

        return missing;
    }
}
