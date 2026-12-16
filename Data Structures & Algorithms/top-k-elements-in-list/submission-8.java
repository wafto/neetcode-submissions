class Solution {
    
    public record Element(int num, int count) {
    };

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();

        for (int num : nums) {
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Element> minheap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.count, b.count)
        );

        for (Map.Entry<Integer, Integer> e : counter.entrySet()) {
            Element element = new Element(e.getKey(), e.getValue()); 
            minheap.offer(element);

            while (minheap.size() > k) {
                minheap.poll();
            }
        }

        return minheap.stream()
            .mapToInt(e -> e.num)
            .toArray();
    }
}
