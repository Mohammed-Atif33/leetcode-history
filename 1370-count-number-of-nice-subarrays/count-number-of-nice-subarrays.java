class Solution {
    public int countAtMost(int[] nums, int goal){
        int n = nums.length;
        if(goal < 0){
            return 0;
        }

        int l = 0;
        int sum = 0;
        int cnt = 0;

        for(int r = 0; r < n; r++){
            sum += (nums[r] % 2);
            while(sum > goal){
                sum -= (nums[l] % 2);
                l++;
            }

            cnt = cnt + (r - l + 1);
        }
        return cnt;
    }
    public int numberOfSubarrays(int[] nums, int k) {
        return countAtMost(nums,k) - countAtMost(nums,k-1);
    }
}