class Solution {
    public boolean isAnagram(String s, String t) {
        return Arrays.equals(frequency(s), frequency(t));
    }

    public int[] frequency(String str) {
        int[] output = new int[26];
        Arrays.fill(output, 0);

        for (char c : str.toCharArray()) {
            output[(int) c - (int) 'a'] += 1;
        }

        return output;
    }
}
