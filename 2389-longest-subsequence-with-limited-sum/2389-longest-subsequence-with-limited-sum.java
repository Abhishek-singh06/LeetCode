class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int[] ans=new int[queries.length];
        for(int i=1;i<nums.length;i++)
        {
            nums[i]+=nums[i-1];
        }
        for(int i=0;i<queries.length;i++)
        {
            ans[i]=check(nums,queries[i]);
        }
        return ans;
    }
    int check(int[] nums,int queries)
    {
        int low=0;
        int high=nums.length-1;
        int ans=0;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(nums[mid]<=queries)
            {
                ans=mid+1;
                low=mid+1;
            }
            else
            {
                high=mid-1;
            }
        }
        return ans;
    }
}