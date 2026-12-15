class Solution {
    record Bucket(int num, int count) {}
    
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();
        
        for (int num : nums) {
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Bucket> minheap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.count, b.count)
        );

        for (Map.Entry<Integer, Integer> e : counter.entrySet()) {
            minheap.add(new Bucket(e.getKey(), e.getValue()));

            while (minheap.size() > k) {
                minheap.poll();
            }
        }

        return minheap.stream()
            .mapToInt(e -> e.num)
            .toArray();
    }
}
