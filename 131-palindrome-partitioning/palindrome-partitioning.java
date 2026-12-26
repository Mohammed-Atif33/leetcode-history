class Solution {
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private void backtrack(int index, String s, List<String> current, List<List<String>> answer){
        if(s.length() == index){
            answer.add(new ArrayList<>(current));
            return;
        }

        for(int i = index; i < s.length(); i++){
            if(isPalindrome(s,index,i)){
                current.add(s.substring(index , i+1));
                backtrack(i+1,s,current,answer);
                current.remove(current.size() - 1);
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> answer = new ArrayList<>();
        List<String> current = new ArrayList<>();
        backtrack(0,s,current,answer);
        return answer;
    }
}