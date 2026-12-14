class Solution {
    public String reverseWords(String s) {
        char[] letters = s.toCharArray();
        int start = 0;
        for (int i = 0; i <= letters.length; i++) {
            if (i == letters.length || letters[i] == ' ') {
                reverse(letters, start, i - 1);
                start = i + 1;
            }
        }
        return new String(letters);
    }

    private void reverse(char[] letters, int left, int right) {
        while (left < right) {
            char swap = letters[left];
            letters[left] = letters[right];
            letters[right] = swap;
            left++;
            right--;
        }
    }
}
