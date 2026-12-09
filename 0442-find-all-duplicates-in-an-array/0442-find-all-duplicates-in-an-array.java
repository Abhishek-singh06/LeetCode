class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        HashSet<Integer> map=new HashSet<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++)
        {
            if(map.contains(nums[i]))
            ans.add(nums[i]);
            else
            map.add(nums[i]);
        }
        return ans;
    }
}