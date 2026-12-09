class Solution {
    public int heightChecker(int[] heights) {
        int[] old=new int[heights.length];
        for(int i=0;i<heights.length;i++)
        {
            old[i]=heights[i];
        }
        Arrays.sort(heights);
        int ans=0;
        for(int i=0;i<heights.length;i++)
        {
            if(heights[i]!=old[i])
            ans++;
        }
        return ans;
    }
}