class Solution {
    public int[] buildArray(int[] nums) {
        
        int n=nums.length;
        for (int i=0;i<n;i++)
        {
            nums[i]+=(nums[nums[i]]%n)*n; 
        }
        /* above one i used encoded formula 
           encoded one = org value + new value * n 
           we get org = encoded value/n
           and 
           new=encoded % n
        */
        for(int i=0;i<n;i++)
        {
            nums[i] /= n;
        }
        return nums;

    }
}