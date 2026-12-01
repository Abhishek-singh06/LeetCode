class Solution {
    public boolean isPowerOfFour(int n) {
       int a= power(n);
       if(a==1)
        return true;
        return false;
    }
    int power(int n)
    {
        if(n==1 )
        return 1;
        if(n%4!=0 || n<=0)
        return -1;
        n=n/4;
      return  power(n);
        


    }
}