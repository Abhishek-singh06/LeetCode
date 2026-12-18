class Solution {
    public String replaceDigits(String s) {
        int l=s.length();
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<l;i++)
        {
            char ch=s.charAt(i);
            if(i%2==0)
            {
                ans.append(ch);
            }
            else
            {
                char cha=shift(s.charAt(i-1),s.charAt(i)-'0');
                ans.append(cha);

            }
           
                   }
                    return ans.toString();

    }
    
    char shift(char c,int x)
    {
        for(int i=0;i<x;i++)
        {
            c=(char)(c+1);
        }
        return c;
    }
}