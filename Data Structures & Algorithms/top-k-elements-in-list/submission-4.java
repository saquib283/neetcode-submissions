class Solution {

    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] kHighest = new int[k];

        for (int i = 0; i < k; i++) {
            int key = maxElement(map);
            kHighest[i] = key;
        }

        return kHighest;
    }

    static int maxElement(HashMap<Integer, Integer> map) {

        int maxFreq = Integer.MIN_VALUE;
        int maxKey = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        map.remove(maxKey);
        return maxKey;
    }
}
