class Solution {
    public int findPeakElement(int[] nums) {
        int ans=-1;
        if (nums.length == 1) return 0;
        for(int i=1;i<nums.length-1;i++)
        {
            if(nums[i]>nums[i-1] && nums[i]>nums[i+1])
            {
                ans=i;
            }
        }
        if(ans==-1)
        {
            if(nums[1]<nums[0])
            ans=0;
            else if(nums[nums.length-2]<nums[nums.length-1])
            ans=nums.length-1;
        }
        return ans;
    }
}