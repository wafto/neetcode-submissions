class Solution {

    record CountedNumber(int num, int count) {}

    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> counter = new HashMap<>();

        for (int num : nums) {
            counter.put(num, counter.getOrDefault(num, 0) + 1);
        }

        List<CountedNumber> values = counter.entrySet().stream()
            .map(e -> new CountedNumber(e.getKey(), e.getValue()))
            .sorted(Comparator.comparingInt(CountedNumber::count).reversed())
            .toList();

        return values.stream()
            .limit(Math.min(k, values.size()))
            .mapToInt(e -> e.num)
            .toArray(); 
    }
}
