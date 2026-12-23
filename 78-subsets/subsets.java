class Solution {
    public void generate(int index, int[] nums, List<Integer> current, List<List<Integer>> answer){
        
        if (index == nums.length) {
            answer.add(new ArrayList<>(current));
            return;
        }

        // Pick
        current.add(nums[index]);
        generate(index + 1, nums, current, answer);

        // Backtrack
        current.remove(current.size() - 1);

        // Not pick
        generate(index + 1, nums, current, answer);
    }
    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        generate(0,nums,current,answer);

        return answer;
    }
}