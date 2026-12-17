class Solution {
    public String longestPalindrome(String s) {
        
        int n = s.length();
        int start = 0;
        int maxlen = 1;
        String ans = "";
        
        for(int i = 0; i < n; i++){
            
            int odd = expand(s, i, i);
            int even = expand(s, i, i + 1);
            int len = Math.max(odd, even);
            
            if(len > maxlen){
                maxlen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxlen);
    }

    private int expand(String s, int left, int right){

        while( left >= 0 && right <= s.length() - 1 && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right - left - 1;
    }

}