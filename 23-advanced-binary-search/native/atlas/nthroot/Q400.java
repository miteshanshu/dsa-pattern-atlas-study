package atlas.nthroot;

/** Nth digit: the digits written up to a number only grow as the number grows. */
public final class Q400 {

    private Q400() {
    }

    public static int findNthDigit(int n) {
        long low = 1;
        long high = n;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (digitsUpTo(mid) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        long number = low;
        long before = digitsUpTo(number - 1);
        int offset = (int) (n - before - 1);
        return Long.toString(number).charAt(offset) - '0';
    }

    /** How many digits the numbers one to this one write altogether. */
    static long digitsUpTo(long number) {
        if (number <= 0) {
            return 0;
        }
        long total = 0;
        long start = 1;
        long length = 1;
        while (start <= number) {
            long end = Math.min(number, start * 10 - 1);
            total += (end - start + 1) * length;
            start *= 10;
            length++;
        }
        return total;
    }
}
