class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
      int low=1;
      int high=Math.abs(position[position.length-1]-position[0]);
      int ans=0;
      while(low<=high)
      {
        int mid=low+(high-low)/2;
        if(check(position,m,mid))
        {
            ans=mid;
            low=mid+1;
        }
        else
        {
            high=mid-1;
        }
      }
      return ans;  
    }
    boolean check(int[] par,int m,int mid)
    {
        int last=par[0];
       // int start=par;
        int count=1;
        for(int i=0;i<par.length;i++)
        {
        if(par[i]-last>=mid)
        {
            count++;
            last=par[i];
        }
        if(count>=m)
        return true;
        }
        return false;
    }
}