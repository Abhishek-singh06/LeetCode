class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        backtrack(ans,new ArrayList<Integer>(),candidates,target,0,0);
        return ans;
    }
    void backtrack(List<List<Integer>> ans,List<Integer> temp,int[] candidates,int target,int sum,int index)
    {
        if(sum==target)
        {
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=index;i<candidates.length;i++)
        {
            if(sum+candidates[i]<=target)
            {
                temp.add(candidates[i]);
                backtrack(ans,temp,candidates,target,sum+candidates[i],i);
                temp.remove(temp.size()-1);
            }

        }
    }
}