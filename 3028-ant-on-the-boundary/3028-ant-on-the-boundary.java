class Solution {
    public int returnToBoundaryCount(int[] nums) {
        int l=nums.length;
        int[] pre=new int[l+1];
        for(int i=0;i<nums.length;i++)
        {
            pre[i+1]=pre[i]+nums[i];
        }
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            if(pre[i+1]==0)
            ans++;
        }
        return ans;
    }
}