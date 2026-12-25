class Solution {
    private void backtrack(int start, int k, int target, List<Integer> current, List<List<Integer>> answer) {
        if (current.size() == k) {
            if (target == 0) {
                answer.add(new ArrayList<>(current));
            }
            return;
        }

        for (int num = start; num <= 9; num++) {
            if (num > target) {
                break;
            }
 
            current.add(num);
            backtrack(num + 1, k, target - num, current, answer);
            current.remove(current.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(1, k, n, current, answer);
        return answer;
    }
}