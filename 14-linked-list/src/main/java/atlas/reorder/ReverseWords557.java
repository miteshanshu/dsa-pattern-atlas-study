package atlas.reorder;

/**
 * Problem 557. Each word is reversed in place and the words keep their order, which is the row's
 * reverse step applied to one segment at a time instead of to the second half of one chain.
 */
public final class ReverseWords557 {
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
