class Solution {
    public int findNumbers(int[] nums) {
        int ans=0;
        for(int i=0;i<nums.length;i++)
        {
            int r=count(nums[i]);
            if(r%2==0)
            {
                ans++;
            }
        }
        return ans;
    }
    int count(int n)
  {
    int c=0;
    while(n!=0)
    {
        n/=10;
        c++;
    }
    return c;
  }
}