class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
            return cal(expression);
    }
    List<Integer> cal(String s)
    {
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(!Character.isDigit(ch))
            {
                String left=s.substring(0,i);
                String right=s.substring(i+1);
                List<Integer> leftAns=cal(left);
                List<Integer> rightAns=cal(right);
                for(int a:leftAns)
                {
                    for(int b:rightAns)
                    {
                      if (ch == '+')
                          ans.add(a + b);
                        else if (ch == '-')
                            ans.add(a - b);
                        else if (ch == '*')
                            ans.add(a * b);
                    }
                }
            }
        }
        if(ans.size()==0)
        {
            ans.add(Integer.parseInt(s));
        }
        return ans;
    }
}