class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> mpp = new HashMap<>();

        int left = 0;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);

            if(mpp.containsKey(ch) && mpp.get(ch) >= left){
                left = mpp.get(ch) + 1;
            }

            mpp.put(ch,right);

            maxLen = Math.max(maxLen,(right-left+1));
        }
        return maxLen;
    }
}