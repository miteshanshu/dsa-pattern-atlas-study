package atlas.palindrome;

/** Independent reference: read every value into an array and compare from both ends. */
public final class PalindromeOracle {
    private PalindromeOracle() {
    }

    public static boolean isPalindrome(int[] values) {
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            if (values[left] != values[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
