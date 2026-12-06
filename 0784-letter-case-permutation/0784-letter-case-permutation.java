class Solution {
    public List<String> letterCasePermutation(String s) {
        int l=s.length();
        List<String> ans=new ArrayList<>();
        backtrack(ans,s,new StringBuilder(),0);
        return ans;
    }
    void backtrack(List<String> ans,String s,StringBuilder temp,int index)
    {
        if(temp.length()==s.length())
        {
            ans.add(temp.toString());
            return;
        }
          char ch=s.charAt(index);
          if(Character.isDigit(ch))
          {
            temp.append(ch);
            backtrack(ans,s,temp,index+1);
            temp.deleteCharAt(temp.length()-1);
          }
          else
          {
           ch= Character.toLowerCase(ch);
            temp.append(ch);
            backtrack(ans,s,temp,index+1);
            temp.deleteCharAt(temp.length()-1);

           ch= Character.toUpperCase(ch);
            temp.append(ch);
            backtrack(ans,s,temp,index+1);
            temp.deleteCharAt(temp.length()-1);
          }
          
        
    }
}