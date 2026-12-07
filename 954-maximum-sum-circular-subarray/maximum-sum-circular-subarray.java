
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;

        int totalSum = 0;
        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }

        int maxSum = maxSum(nums, n);
        int minSum = minSum(nums, n);

        if(maxSum < 0){
            return maxSum;
        }

        int circularMaxSum = totalSum - minSum;

        return Math.max(maxSum, circularMaxSum);
    }

    int maxSum(int[] nums, int n){
        int currentSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < n; i++){
            currentSum = Math.max(currentSum + nums[i], nums[i]);
            maxSum = Math.max(currentSum, maxSum);
        }

        return maxSum;
    }

    int minSum(int[] nums, int n){
        int currentSum = nums[0];
        int minSum = nums[0];

        for(int i = 1; i < n; i++){
            currentSum = Math.min(currentSum + nums[i], nums[i]);
            minSum = Math.min(currentSum, minSum);
        }

        return minSum;
    }
}
