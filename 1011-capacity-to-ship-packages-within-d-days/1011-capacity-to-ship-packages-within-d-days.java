class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=weights[0];
        int max=0;
        for(int num:weights)
        {
            min=Math.max(min,num);
            max+=num;
        }
        int ans=0;
        while(min<=max)
        {
            int mid=min+(max-min)/2;
            if(check(weights,mid,days))
            {
                ans=mid;
                max=mid-1;
            }
            else
            {
                min=mid+1;
            }

        }
        return ans;
    }
    boolean check(int[] weights,int mid,int days)
    {
        int start=0;
        int ans=1;
        for(int i=0;i<weights.length;i++)
        {
            if(weights[i]+start>mid)
            {
                ans++;
                start=weights[i];
            }
            else
            {
              start+=weights[i];
            }
        }
        if(ans>days)
        return false;
        return true;
    }
}