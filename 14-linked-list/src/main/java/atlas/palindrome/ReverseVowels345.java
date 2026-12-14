package atlas.palindrome;

/**
 * Problem 345. Two pointers close in from both ends and swap only the vowels, which is the
 * mirror walk a palindrome check makes, with a rule about which characters take part.
 */
public final class ReverseVowels345 {
    private int swaps;
    private int steps;

    public int swaps() {
        return swaps;
    }

    public int steps() {
        return steps;
    }

    public String reverseVowels(String s) {
        swaps = 0;
        steps = 0;
        char[] letters = s.toCharArray();
        int left = 0;
        int right = letters.length - 1;
        while (left < right) {
            while (left < right && !isVowel(letters[left])) {
                left++;
                steps++;
            }
            while (left < right && !isVowel(letters[right])) {
                right--;
                steps++;
            }
            if (left < right) {
                char swap = letters[left];
                letters[left] = letters[right];
                letters[right] = swap;
                swaps++;
                left++;
                right--;
                steps += 2;
            }
        }
        return new String(letters);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }
}
