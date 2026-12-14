class Solution {
    public long maxAlternatingSum(int[] nums) {
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                nums[i]*=-1;
            }
            
        }
        Arrays.sort(nums);

        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums.length % 2 == 0) {
                if (i < nums.length / 2) {
                    arr1.add(nums[i]);
                } else {
                    arr2.add(nums[i]);
                }
            }

            else {
                if (i <= nums.length / 2 ) {
                    arr1.add(nums[i]);
                } else {
                    arr2.add(nums[i]);
                }
            }

        }

        long score = 0;
        int p = 0;
        int q = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i % 2 == 0 && q < arr1.size()) {
                score += (long)arr1.get(q) * arr1.get(q);
                q++;
            } else {
                if (p < arr2.size()) {
                    score -= (long)arr2.get(p) * arr2.get(p);
                    p++;
                }
            }
        }
        return score;
    }
}