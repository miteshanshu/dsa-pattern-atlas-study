class Solution {
    public String reverseOnlyLetters(String s) {
        char[] letters = s.toCharArray();
        int left = 0;
        int right = letters.length - 1;
        while (left < right) {
            while (left < right && !isLetter(letters[left])) {
                left++;
            }
            while (left < right && !isLetter(letters[right])) {
                right--;
            }
            if (left < right) {
                char swap = letters[left];
                letters[left] = letters[right];
                letters[right] = swap;
                left++;
                right--;
            }
        }
        return new String(letters);
    }

    private boolean isLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }
}
