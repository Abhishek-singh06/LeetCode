class Solution {
    public int countDistinctIntegers(int[] nums) {
        int[] num=new int[2*nums.length];
        int j=0;
        for(int i=0;i<2*nums.length;i++)
        {
            if(i<nums.length)
            {
                num[i]=nums[i];
            }
            else
            {
                num[i]=reverse(nums[j]);
                j++;
            }
        }
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<num.length;i++)
        {
            set.add(num[i]);
        }
        return set.size();
    }
    int reverse(int n)
    {
        int temp=n;
        int num=0;
        while(temp!=0)
        {
            num=num*10+temp%10;
            temp/=10;
        }
    
        return num;
    }
}