class Solution {
    public int lengthOfLastWord(String s) {
        s=s.trim();
        int ans=0;
        int l=s.length();
        for(int i=l-1;i>=0;i--)
        {
            char cg=s.charAt(i);

            if(cg!=' ')
            {
                ans++;
            }
            else
            {
                break;
            }
        }
        return ans;
    }
}