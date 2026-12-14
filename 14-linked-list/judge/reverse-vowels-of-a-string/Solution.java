class Solution {
    public String reverseVowels(String s) {
        char[] letters = s.toCharArray();
        int left = 0;
        int right = letters.length - 1;
        while (left < right) {
            while (left < right && !isVowel(letters[left])) {
                left++;
            }
            while (left < right && !isVowel(letters[right])) {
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

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }
}
