class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        backtrack(0,nums,new ArrayList<>(),ans);
        return ans;
    }
        void backtrack(int index,int[] nums,List<Integer> path,List<List<Integer>>ans)
        {
            ans.add(new ArrayList<>(path));
            for(int i=index;i<nums.length;i++)
            {
                path.add(nums[i]);
                backtrack(i+1,nums,path,ans);
                path.remove(path.size()-1);
            }
        }
    }
