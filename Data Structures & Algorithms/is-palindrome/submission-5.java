class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            char leftChar = Character.toLowerCase(s.charAt(left));
            char rightChar = Character.toLowerCase(s.charAt(right));

            if (!Character.isLetterOrDigit(leftChar)) {
                left += 1;
                continue;
            }      

            if (!Character.isLetterOrDigit(rightChar)) {
                right -= 1;
                continue;
            }

            if (leftChar != rightChar) {
                return false;
            }

            left += 1;
            right -= 1;
        }

        return true;
    }
}
