class Solution {
    public int smallestNumber(int n) {
        int a=check( n);
        double ans=0.0;
        for(int i=0;i<a;i++)
        {
            ans=ans+Math.pow(2,i);
        }
        int o=(int) ans;
        return o;

    }
    int check(int n)
    {
        int temp=n;
        int count=0;
        while(temp!=0)
        {
            temp/=2;
            count++;
        }
        return count;
    }
}