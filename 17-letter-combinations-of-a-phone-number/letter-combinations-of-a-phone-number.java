class Solution {
    private void backtrack(int index, String digits, StringBuilder current, List<String> res,Map<Character, String> map){
        if(current.length() == digits.length()){
            res.add(current.toString());
            return;
        }

        char c = digits.charAt(index);
        String choice = map.get(c);

        for(char ch : choice.toCharArray()){
            current.append(ch);
            backtrack(index+1,digits,current,res,map);
            current.deleteCharAt(current.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) {
            return new ArrayList<>();
        }

        Map<Character, String> map = new HashMap<>();

        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        List<String> res = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        backtrack(0,digits,current,res,map);
        return res;
    }
}