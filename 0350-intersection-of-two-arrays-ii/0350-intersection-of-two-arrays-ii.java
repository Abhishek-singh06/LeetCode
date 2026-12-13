class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int start=0;
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<nums1.length;i++)
        {
            int left=start;
            int right=nums2.length-1;
            int index=-1;
            while(left<=right)
            {
                int mid=left+(right-left)/2;
                if(nums2[mid]==nums1[i])
                {
                    index=mid;
                    right=mid-1;

                }
                else if(nums2[mid]>nums1[i])
                {
                    right=mid-1;
                }
                else
                {
                    left=mid+1;
                }
             
            }
               if(index!=-1)
                {
                    ans.add(nums1[i]);
                    start=index+1;
                }
            
        }
        int[] ans1=new int[ans.size()];
        for(int i=0;i<ans1.length;i++)
        {
            ans1[i]=ans.get(i);
        }
        return ans1;
    }
}