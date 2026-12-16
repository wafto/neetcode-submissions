class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int d = target - nums[i];
            if (seen.containsKey(d)) {
                return new int[] {seen.get(d), i};
            }
            seen.put(nums[i], i);
        }

        return null;
    }
}
