class Solution {
    public int pivotIndex(int[] nums) {

        int totalSum = 0;
        for(int num : nums){
            totalSum += num;
        }

        if(totalSum - nums[0] == 0){
            return 0;
        }
        
        for(int pivot = 1; pivot < nums.length; pivot++){
            nums[pivot] = nums[pivot] + nums[pivot - 1];
            int rightSum = totalSum - nums[pivot] - nums[pivot-1];
            if(rightSum == 0){
                return pivot;
            }
        } 
        return -1;
    }
}