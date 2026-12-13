class Solution {
    public int strStr(String haystack, String needle) {
        int ans=-1;
        int left=0;
        int right=needle.length();
        for(int i=0;i<=haystack.length()-needle.length();i++)
        {
            if(haystack.substring(left,right).equals(needle))
            {
                ans=left;
                return ans;
            }
            else
            {
                left++;
                right++;
            }
        }
        return ans;
    }
}