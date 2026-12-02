class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        List<Deque<Integer>> buckets = new ArrayList<>();
        Map<Integer, Integer> freqMap = new HashMap<>();
        int[] topK = new int[k];

        for (int i = 0; i <= nums.length; i++){
            buckets.add(new ArrayDeque<>());
        }

        for (int num : nums){

            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);

        }

        for (int key : freqMap.keySet()){

            buckets.get(freqMap.get(key)).push(key);

        }

        int currElements = 0;
        int currBucket = buckets.size() - 1;

        while (currElements < k){

            Deque<Integer> curr = buckets.get(currBucket);

            while (curr != null && !curr.isEmpty()){

                topK[currElements] = curr.pop();
                currElements++;

            }

            currBucket--;

        }

        return topK;
        
    }
}
