class Solution {
    public int characterReplacement(String s, int k) {

        int l = 0;
        int max = 0;
        int maxfreq = 0;
        int[] freq = new int[26];

        for(int r = 0; r < s.length(); r++){
            int index = s.charAt(r) - 'A';
            freq[index]++;

            maxfreq = Math.max(maxfreq,freq[index]);

            if((r - l + 1) - maxfreq > k){
                freq[s.charAt(l) - 'A']--;
                l++;
            }

            max = Math.max(max,(r-l+1));
        }
        return max;
    }
}