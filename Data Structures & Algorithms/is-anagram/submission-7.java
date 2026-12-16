class Solution {
    private final static int A = (int) 'a';

    public boolean isAnagram(String s, String t) {
        return frequency(s) == frequency(t);
    }

    public int frequency(String str) {
        int[] output = new int[26];

        for (char c : str.toCharArray()) {
            output[(int) c - A] += 1;
        }

        return Arrays.hashCode(output);
    }
}
