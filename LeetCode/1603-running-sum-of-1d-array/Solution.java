class Solution {
    public int[] runningSum(int[] nums) {
        int n = nums.length; 
        int a = nums[0];
        for(int i =1;i<n;i++)
        {
            nums[i] +=a;
            a = nums[i]; 
        }
        return nums;

    }
}