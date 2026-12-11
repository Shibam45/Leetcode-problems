class Solution {
    public boolean isPalindrome(String s) {
        
        String s1 = s.toLowerCase();

        int left = 0;
        int right = s1.length() - 1;

        while(left < right){
            char l = s1.charAt(left);
            char r = s1.charAt(right);

            if(!Character.isLetterOrDigit(l)){
                left++;
            }else if(!Character.isLetterOrDigit(r)){
                right--;
            }else{
                if(l != r){
                    return false;
                }
                left++;
                right--;
            }
        }
        return true;
    }
}