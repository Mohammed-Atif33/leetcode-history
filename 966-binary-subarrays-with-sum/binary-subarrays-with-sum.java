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
            sum += nums[r];
            while(sum > goal){
                sum -= nums[l];
                l++;
            }

            cnt = cnt + (r - l + 1);
        }
        return cnt;
    }

    public int numSubarraysWithSum(int[] nums, int goal) {
        return countAtMost(nums,goal) - countAtMost(nums,goal-1);
    }
}