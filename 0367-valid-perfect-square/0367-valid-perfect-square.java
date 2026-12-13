class Solution {
    public boolean isPerfectSquare(int num) {
        int left=1;
        int right=num;
        int ans=0;
        if(num==1 || num==0)
        {
            return true;
        }
        while(left<=right)
        {
            int mid=left+(right-left)/2;
            long check=(long)mid*mid;
            if(check==num)
            {
                ans=mid;
                return true;
            }
          else  if(check<num)
            {
                left=mid+1;
            }
            else
            {
               right=mid-1;
            }
        }
        return false;
    }
}