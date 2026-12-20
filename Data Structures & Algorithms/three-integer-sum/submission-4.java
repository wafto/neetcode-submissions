class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> output = new ArrayList<>(); 
        Arrays.sort(nums);

        for (int i = 0; i < n - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int j = i + 1;
            int k = n - 1;

            while (j < k) {
                int total = nums[i] + nums[j] + nums[k];
                
                if (total == 0) {
                    List<Integer> triplet = new ArrayList<>(List.of(nums[i], nums[j], nums[k]));
                    output.add(triplet);

                    while (j < k && nums[j + 1] == nums[j]) {
                        j += 1;
                    }

                    while (j < k && nums[k - 1] == nums[k]) {
                        k -= 1;
                    }
                }

                if (total < 0) {
                    j += 1;
                } else {
                    k -= 1;
                }
            }
        }

        return output;
    }
}
