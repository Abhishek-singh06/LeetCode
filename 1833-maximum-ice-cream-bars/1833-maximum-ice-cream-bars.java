class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int max=0;
        for(int i=0;i<costs.length;i++)
        {
            max=Math.max(max,costs[i]);
        }
        int[] pos=new int[max+1];
        for(int i=0;i<costs.length;i++)
        {
            pos[costs[i]]++;
        }
        int index=0;
        for(int i=0;i<pos.length;i++)
        {
            while(pos[i]>0)
            {
               costs[index]=i;
               pos[i]--;
               index++;
               
            }
        }
        int ans=0;
        for(int i=0;i<costs.length;i++)
        {
            if(costs[i]<=coins)
            {
            coins=coins-costs[i];
            ans++;
            }
        }
         return ans;
    }
}