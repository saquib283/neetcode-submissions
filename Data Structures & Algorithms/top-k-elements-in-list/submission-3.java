// class Solution {
//     public int[] topKFrequent(int[] nums, int k) {
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for(int num : nums){
//             if(map.containsKey(num)){
//                 map.put(num, map.get(num)+1);
//             }else{
//                 map.put(num, 1);
//             }
//         }
//         int kHighest[] = new int[k]; 
//         for(int i = 0; i<k;i++){
//             int max = maxElement(map);
//             kHighest[i] = max;
//         }

//         return kHighest;
        
//     }

//     static int maxElement (HashMap<Integer, Integer> m){
//         int max = Integer.MIN_VALUE;
//         int k = -1;
//         for(int key : m.entrySet()){
//             if(max < m.get(key)){
//                 max = m.get(key);
//                 k = key;
//             }
//         }
//         m.remove(k);
//         return max;
        
//     }


    
// }












class Solution {

    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // 1. Build frequency map
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] kHighest = new int[k];

        // 2. Find top k frequent elements
        for (int i = 0; i < k; i++) {
            int key = maxElement(map);
            kHighest[i] = key;
        }

        return kHighest;
    }

    // returns KEY with maximum frequency
    static int maxElement(HashMap<Integer, Integer> map) {

        int maxFreq = Integer.MIN_VALUE;
        int maxKey = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxKey = entry.getKey();
            }
        }

        // remove so next max can be found
        map.remove(maxKey);
        return maxKey;
    }
}
