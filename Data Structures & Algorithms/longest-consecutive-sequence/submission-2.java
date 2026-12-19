class Solution {
    public int longestConsecutive(int[] nums) {
        int longest = 0;
        Set<Integer> existing = new HashSet<>();

        for (int num : nums) {
            existing.add(num);
        }

        for (int num : existing) {
            if (existing.contains(num - 1)) {
                continue;
            }
            int length = 0;
            int current = num;
            while (existing.contains(current)) {
                length += 1;
                current += 1;
            } 
            longest = Math.max(longest, length);
        }

        return longest;
    }
}
