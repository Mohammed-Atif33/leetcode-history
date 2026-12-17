
class Solution {
    public String minWindow(String s, String t) {

        int m = s.length();
        int n = t.length();

        if(m < n || n == 0 || m == 0){
            return "";
        }

        int[] hash = new int[128];

        for (int i = 0; i < n; i++) {
            hash[t.charAt(i)]++;
        }

        int l = 0;
        int r = 0;
        int minLen = Integer.MAX_VALUE;
        int start = -1;
        int cnt = 0;

        while(r < m){

            if(hash[s.charAt(r)] > 0){
                cnt++;
            }

            hash[s.charAt(r)]--;

            while(cnt == n){

                if ((r - l + 1) < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                hash[s.charAt(l)]++;

                if (hash[s.charAt(l)] > 0) {
                    cnt--;
                }

                l++;
            }

            r++;
        }

        if(start == -1){
            return "";
        }

        return s.substring(start, start + minLen);
    }
}
