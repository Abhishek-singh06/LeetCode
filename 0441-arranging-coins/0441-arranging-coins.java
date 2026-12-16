class Solution {
    public int arrangeCoins(int n) {
        int left=1;
        int right=n;
        int ans=-1;
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            long k=(long)mid*(mid+1L);
            if(k==2L*n)
            return mid;
            else if(k<2L*n)
            {
                ans=Math.max(ans,mid);
                left=mid+1;
            }
            else
            {
                right=mid-1;
            }
        }
        return ans;
    }
}