class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans=new ArrayList<>();
        backtrack(ans,new StringBuilder(),0,0,n);
        return ans;
    }
    void backtrack(List<String> ans,StringBuilder temp,int open,int close,int n)
    {
        if(temp.length()==2*n)
        {
            ans.add(temp.toString());
            return;
        }
        if(open<n)
        {
            temp.append('(');
            backtrack(ans,temp,open+1,close,n);
            temp.deleteCharAt(temp.length()-1);
        }

        if(close<open)
        {
            temp.append(')');
            backtrack(ans,temp,open,close+1,n);
            temp.deleteCharAt(temp.length()-1);
        }
    }
}