class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count = 0;
        int prefixSum = 0;
        int[] array = new int[k];
        array[0] = 1;
        for(int i = 0; i < nums.length; i++){
            prefixSum += nums[i];
            int remainder = prefixSum % k;
            if(remainder < 0){
                remainder += k;
            }
            count += array[remainder];
            array[remainder]++;
        }
        return count;
    }
}