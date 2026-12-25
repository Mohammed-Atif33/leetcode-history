class Solution {
    private void findCombination(int index, int[] arr, int target, List<List<Integer>> answer,List<Integer> current){

        // Base condition
        if(index == arr.length){
            if(target == 0){
                answer.add(new ArrayList<>(current));
            }
            return;
        }

        // pick
        if(arr[index] <= target){
            current.add(arr[index]);
            findCombination(index,arr,target-arr[index],answer,current);
            current.remove(current.size() - 1);
        }

        // not pick
        findCombination(index+1,arr,target,answer,current);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        findCombination(0,candidates,target,answer,current);
        return answer;
    }
}