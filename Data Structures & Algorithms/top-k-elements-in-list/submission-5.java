class Solution {
    record Bucket(int num, int count) {}
    
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();

        for (int num : nums) {
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }

        return counter.entrySet().stream()
            .map(e -> new Bucket(e.getKey(), e.getValue()))
            .sorted(Comparator.comparingInt(Bucket::count).reversed())
            .mapToInt(e -> e.num)
            .limit(k)
            .toArray();
    }
}
