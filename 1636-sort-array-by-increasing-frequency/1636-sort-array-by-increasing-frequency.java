class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> {
                if(map.get(a).equals(map.get(b))) {
                    return Integer.compare(b, a);
                }
                return Integer.compare(map.get(a), map.get(b));
            }
        );

        pq.addAll(map.keySet());

        int index = 0;

        while(!pq.isEmpty()) {
            int key = pq.poll();

            for(int i = 0; i < map.get(key); i++) {
                nums[index++] = key;
            }
        }

        return nums;
    }
}