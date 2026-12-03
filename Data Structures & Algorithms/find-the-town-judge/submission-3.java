class Solution {
    public int findJudge(int n, int[][] trust) {
        Map<Integer, int[]> map = new HashMap<>();

        for(int i = 1; i <= n; i++){
            map.put(i, new int[2]);
        }

        for(int[] rl : trust){
            int truster = rl[0];
            int trusted = rl[1];

            // set truster
            int[] array = map.get(trusted);
            array[1]++;
            map.put(trusted, array);

            // set trusts
            array = map.get(truster);
            array[0]++;
            map.put(truster, array);
        }

        for(Map.Entry<Integer, int[]> entry : map.entrySet()) {
            int[] array = entry.getValue();

            if(array[0] == 0 && array[1] == n - 1) {
                return entry.getKey();
            }
        }

        return  -1;
    }
}