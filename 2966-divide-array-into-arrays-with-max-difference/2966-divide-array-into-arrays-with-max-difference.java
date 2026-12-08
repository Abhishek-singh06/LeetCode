class Solution {
    public int[][] divideArray(int[] nums, int k) {
        Arrays.sort(nums);
        int p=0;
        
        int[][] ans=new int[nums.length/3][3];
        for(int i=0;i<nums.length/3;i++)
        {
            for(int j=0;j<3;j++)
            {
                if(nums[3*i+2]-nums[3*i]>k)
                {
                   return new int[0][0];
                }
                else
                {
                  ans[i][j]=nums[p];
                    p++;
                }
            }
        }
        return ans;
    }
}