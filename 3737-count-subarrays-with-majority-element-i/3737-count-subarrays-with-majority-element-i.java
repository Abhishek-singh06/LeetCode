class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int l=nums.length;
        int[] pre=new int[l+1];
        for(int i=0;i<nums.length;i++)
        {
            //int count=0;
            if(nums[i]==target)
            {
                pre[i+1]=pre[i]+1;
            }
            else
            {
                pre[i+1]=pre[i];
            }


        }
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i;j<nums.length;j++)
            {
                if(pre[j+1]-pre[i]>(j-i+1)/2)
                ans++;
            }
        }
        return ans;
    
    }
}