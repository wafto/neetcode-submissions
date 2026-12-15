class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();

        for (String word : strs) {
            builder.append(word.length());
            builder.append('#');
            builder.append(word);
        }

        return builder.toString();
    }

    public List<String> decode(String str) {
        StringBuilder num = new StringBuilder();
        List<String> output = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            char c = str.charAt(i);

            if (c != '#') {
                num.append(c);
            } else {
                int size = Integer.parseInt(num.toString());
                num.setLength(0);
                output.add(str.substring(i + 1, i + 1 + size));
                i += size;
            }

            i += 1;
        }

        return output;
    }
}
