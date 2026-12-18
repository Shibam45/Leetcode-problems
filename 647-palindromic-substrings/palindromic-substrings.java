class Solution {
    public int countSubstrings(String s) {

        int n = s.length();
        int count = 0;
        int oddCount = 0;
        int evenCount = 0;

        for(int i = 0; i < n; i++){
                oddCount = countPalindrome(s, i, i + 1);
                evenCount = countPalindrome(s, i, i);
                count += oddCount + evenCount;
        }
        return count;
    }

    private int countPalindrome(String s, int left, int right){

        int count = 0;
        while(left >= 0 && right <= s.length() - 1){
            if(s.charAt(left) != s.charAt(right)){
                break;
            }
            count++;
            left--;
            right++;
        }
        return count;
    }
}