class Solution {
    public int maxArea(int[] heights) {
        int output = 0;
        int left = 0;
        int right = heights.length - 1;

        while (left < right) {
            int base = right - left;
            int height = Math.min(heights[left], heights[right]);
            output = Math.max(output, base * height);

            if (heights[left] > heights[right]) {
                right -= 1;
            } else {
                left += 1;
            }
        }

        return output;
    }
}
