class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('[', ']');
        map.put('{', '}');
    
        for (char c : s.toCharArray()) {
            if (map.containsKey(c)) {
                stack.push(c);
                continue;
            }

            if (stack.isEmpty() || map.get(stack.pop()) != c) {
                return false;
            }
        }

        return stack.isEmpty();
    }
}
