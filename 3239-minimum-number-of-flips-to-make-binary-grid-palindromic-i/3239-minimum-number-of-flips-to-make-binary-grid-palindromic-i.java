class Solution {
    public int minFlips(int[][] grid) {
        int l=grid.length;
        int l1=grid[0].length;
        int ans=0;
        int ans1=0;
        for(int i=0;i<l;i++)
        {
            int left=0;
            int right=l1-1;
            while(left<right)
            {
                if(grid[i][left]!=grid[i][right])
                {
                    
                    ans++;
                }
                left++;
                right--;
            }
        }
         for(int i=0;i<l1;i++)
        {
            int left=0;
            int right=l-1;
            while(left<right)
            {
                if(grid[left][i]!=grid[right][i])
                {
                  
                    ans1++;
                }
                left++;
                right--;
            }
        }
        return Math.min(ans,ans1);
    }
}