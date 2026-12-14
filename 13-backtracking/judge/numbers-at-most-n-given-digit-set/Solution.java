/** Exact judge adapter for LeetCode 902. */
class Solution {
    public int atMostNGivenDigitSet(String[] digits, int n) {
        String limit = Integer.toString(n);
        int length = limit.length();
        int base = digits.length;
        long total = 0;
        for (int len = 1; len < length; len++) {
            total += power(base, len);
        }
        for (int i = 0; i < length; i++) {
            char here = limit.charAt(i);
            int smaller = 0;
            boolean equal = false;
            for (String digit : digits) {
                char d = digit.charAt(0);
                if (d < here) {
                    smaller++;
                } else if (d == here) {
                    equal = true;
                }
            }
            total += (long) smaller * power(base, length - i - 1);
            if (!equal) {
                return (int) total;
            }
        }
        return (int) (total + 1);
    }

    private long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
