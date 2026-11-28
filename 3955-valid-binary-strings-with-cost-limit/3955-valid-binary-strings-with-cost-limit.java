class Solution {
    public List<String> generateValidStrings(int n, int k) {
        List<String> ans=new ArrayList<>();
        backtrack(ans,new StringBuilder(),0,n,k,0);
        return ans;
    }
    void backtrack(List<String> ans,StringBuilder temp,int cost,int n,int k,int index)
    {
        if(cost>k)
        {
            return;
        }
        if(index==n)
        {
             ans.add(temp.toString());
             return;
        }   
                temp.append('0');
                backtrack(ans,temp,cost,n,k,index+1);
                temp.deleteCharAt(temp.length()-1);
            
                 if(index==0 || temp.charAt(index-1)!='1')
                 {
                temp.append('1');
                backtrack(ans,temp,cost+index,n,k,index+1);
                temp.deleteCharAt(temp.length()-1);
                 }
            }
        
        
    }
