class Solution {
    public int minOperations(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i+1]-nums[i]<0)
            {
                ans+=Math.abs(nums[i+1]-nums[i])+1;
               // ans+=1;
                nums[i+1]+=Math.abs(nums[i+1]-nums[i])+1;
               // nums[i+1]+=1;
                
            }
            else if(nums[i+1]-nums[i]==0)
            {
                nums[i+1]+=1;
                ans+=1;
            }

        }
        return ans;
    }
}