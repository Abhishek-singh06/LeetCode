class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int[] ans = new int[2];
        for (int i = 0; i < numbers.length; i++) {

            int t = target - numbers[i];
            int low = i + 1;
            int high = numbers.length-1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if(numbers[mid]==t)
                {
                    ans[0]=i+1;
                    ans[1]=mid+1;
                    return ans;
                }
              else if (numbers[mid] <t) {
                    low = mid + 1;
                   
                } 
                else  {
                    high = mid - 1;
                }
            }

        }
        return ans;
    }
}