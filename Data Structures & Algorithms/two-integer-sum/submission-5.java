class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int r = target - nums[i];
            if (seen.containsKey(r)) {
                return new int[] {seen.get(r), i};
            }
            seen.put(nums[i], i);
        }

        return null;
    }
}
