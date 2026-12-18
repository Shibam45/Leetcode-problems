class Solution {
    public int countSubstrings(String s) {

        int n = s.length();
        int count = 0;

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                count += countPalindrome(s, i, j);
            }
        }
        return count;
    }

    private int countPalindrome(String s, int left, int right){

        while(left <= right){
            if(s.charAt(left) != s.charAt(right)){
                return 0;
            }
            left++;
            right--;
        }
        return 1;
    }
}