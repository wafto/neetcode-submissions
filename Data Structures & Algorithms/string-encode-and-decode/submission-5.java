class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();

        for (String str : strs) {
            builder.append(str.length());
            builder.append("#");
            builder.append(str);
        }

        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        StringBuilder num = new StringBuilder();
        int i = 0;

        while (i < str.length()) {
            char c = str.charAt(i);
            if (c != '#') {
                num.append(c);
            } else {
                int size = Integer.parseInt(num.toString());
                num.setLength(0);
                strs.add(str.substring(i + 1, i + 1 + size));
                i += size;
            }
            i += 1;
        }

        return strs;
    }
}
