package atlas.kgroup;

/**
 * Problem 917. Two pointers close in from both ends and swap only the letters, which is the row's
 * reversal applied to a segment whose members are chosen by a rule instead of by a group size.
 */
public final class ReverseOnlyLetters917 {
    private int swaps;

    public int swaps() {
        return swaps;
    }

    public String reverseOnlyLetters(String s) {
        swaps = 0;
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
                swaps++;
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
