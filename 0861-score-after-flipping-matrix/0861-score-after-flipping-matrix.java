class Solution {
    public int matrixScore(int[][] grid) {
        int l=grid.length;
        int l1=grid[0].length;
        for(int i=0;i<l;i++)
        {
           if(grid[i][0]==0)
           {
            for(int j=0;j<l1;j++)
            {
                grid[i][j]^=1;
            }
           }

        }

        for(int i=0;i<l1;i++)
        {
            int c=0;
            for(int j=0;j<l;j++)
            {
                if(grid[j][i]==0)
                {
                    c++;
                }
            }
            if(c>l/2)
            {
                for(int j=0;j<l;j++)
                {
                    grid[j][i]^=1;
                }
            }
        }
        int sum=0;
        for(int i=0;i<l;i++)
        {
            int temp=0;
            int p=l1-1;
            for(int j=0;j<l1;j++)
            {
               temp+=Math.pow(2,p)*grid[i][j];
               p--;
            }
            sum+=temp;
        }
        return sum;
    }
}