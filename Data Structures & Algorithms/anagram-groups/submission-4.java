class Solution {
    private static final int A = (int) 'a';

    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Integer, List<String>> map = new HashMap<>();

        for (String str : strs) {
            int hashcode = frequency(str);

            if (!map.containsKey(hashcode)) {
                map.put(hashcode, new ArrayList<>());
            }

            map.get(hashcode).add(str);
        }

        List<List<String>> output = new ArrayList<>();

        for (List<String> group : map.values()) {
            output.add(group);
        } 

        return output;
    }

    public int frequency(String str) {
        int[] output = new int[26];
        Arrays.fill(output, 0);

        for (char c : str.toCharArray()) {
            output[(int) c - A] += 1;   
        }

        return Arrays.hashCode(output);
    }
}
