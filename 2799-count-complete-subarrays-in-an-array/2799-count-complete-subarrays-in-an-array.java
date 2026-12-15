class Solution {
    public int countCompleteSubarrays(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int count=set.size();
        HashMap<Integer,Integer> map=new HashMap<>();
        int ans=0;
        int left=0;
        for(int right=0;right<nums.length;right++)
        {
            map.put(nums[right],map.getOrDefault(nums[right],0)+1);
            while(map.size()==count)
            {
                map.put(nums[left],map.get(nums[left])-1);
              
                ans+=nums.length-right;
                if(map.get(nums[left])==0)
                {
                    map.remove(nums[left]);
                }
                  left++;
            }
            
        }
        return ans;
    }
}