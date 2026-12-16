class Solution {
    private final static int A = 'a'; 

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Integer, List<String>> groups = new HashMap<>();

        for (String str : strs) {
            int code = frequency(str);
            
            if (!groups.containsKey(code)) {
                groups.put(code, new ArrayList<>());
            }

            groups.get(code).add(str);
        }

        return new ArrayList<>(groups.values());
    }

    public int frequency(String str) {
        int[] output = new int[26];

        for (char c : str.toCharArray()) {
            output[(int) c - A] += 1;
        }

        return Arrays.hashCode(output);
    }
}
