class Solution {

    public int countBreaks(int[] nums, int i, int cnt){

        // Base condition 
        if(i == nums.length - 1){
            if(nums[i] > nums[0]){
                cnt++;
            }
            return cnt;
        }

        // main check
        if(nums[i] > nums[i+1]){
            cnt++;
        }

        // invalid condition
        if(cnt > 1){
            return cnt;
        }

        return countBreaks(nums,i+1,cnt);
    }

    public boolean check(int[] nums) {
        int cnt = countBreaks(nums,0,0);

        if(cnt <= 1){
            return true;
        }

        return false;
    }
}