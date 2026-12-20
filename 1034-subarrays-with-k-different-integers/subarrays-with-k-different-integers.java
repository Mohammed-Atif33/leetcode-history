class Solution {
    public int countAtMost(int[] nums, int k){
        int n = nums.length;

        if(k <= 0){
            return 0;
        }

        Map<Integer, Integer> freq = new HashMap<>();

        int l = 0;
        int cnt = 0;

        for (int r = 0; r < n; r++){
            int value = nums[r]; 

            freq.put(value,freq.getOrDefault(value , 0) + 1);

            while(freq.size() > k){
                int leftvalue = nums[l];

                freq.put(leftvalue,freq.get(leftvalue) - 1);

                if(freq.get(leftvalue) == 0){
                    freq.remove(leftvalue);
                }
                l++;
            }
            cnt = cnt + (r - l + 1);
        }
        return cnt;
    }

    public int subarraysWithKDistinct(int[] nums, int k) {
        return countAtMost(nums , k) - countAtMost(nums , k - 1);
    }
}