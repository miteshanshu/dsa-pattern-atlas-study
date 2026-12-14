package atlas.greedy;

/**
 * Removes k digits from a number so that the remaining digits form the smallest possible number.
 *
 * <p>A digit is worth dropping when the digit after it is smaller, because the earlier a place value sits the
 * more it costs. So the reading keeps a stack of kept digits and pops while the top is larger than the digit
 * being read and removals remain. When the scan ends with removals left, they come off the end, since the
 * number is already non-decreasing. Leading zeros are dropped at the end, and an empty result is zero.</p>
 *
 * <p>The second reading picks the digits one place at a time: the next digit is the smallest digit in the window
 * of the next k+1 positions, and everything skipped in front of it is removed. Both readings agree, and the
 * exhaustive search over every choice of k positions is the check.</p>
 */
public final class RemoveKDigits {

    private RemoveKDigits() {
    }

    /** The smallest number left after removing k digits, from the stack reading. */
    public static String remove(String num, int k) {
        if (k >= num.length()) {
            return "0";
        }
        StringBuilder kept = new StringBuilder();
        int left = k;
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            while (left > 0 && kept.length() > 0 && kept.charAt(kept.length() - 1) > digit) {
                kept.setLength(kept.length() - 1);
                left--;
            }
            kept.append(digit);
        }
        while (left > 0) {
            kept.setLength(kept.length() - 1);
            left--;
        }
        return trim(kept.toString());
    }

    /** The same answer by choosing each place from the smallest digit in its window. */
    public static String removeByWindow(String num, int k) {
        int keep = num.length() - k;
        if (keep <= 0) {
            return "0";
        }
        StringBuilder out = new StringBuilder();
        int start = 0;
        int left = k;
        for (int place = 0; place < keep; place++) {
            int limit = Math.min(num.length() - 1, start + left);
            int best = start;
            for (int i = start; i <= limit; i++) {
                if (num.charAt(i) < num.charAt(best)) {
                    best = i;
                }
            }
            out.append(num.charAt(best));
            left -= best - start;
            start = best + 1;
        }
        return trim(out.toString());
    }

    /** The smallest number by trying every set of k positions. Only for short strings. */
    public static String brute(String num, int k) {
        int n = num.length();
        if (k >= n) {
            return "0";
        }
        String best = null;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            StringBuilder kept = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0) {
                    kept.append(num.charAt(i));
                }
            }
            String candidate = trim(kept.toString());
            if (best == null || candidate.length() < best.length()
                    || (candidate.length() == best.length() && candidate.compareTo(best) < 0)) {
                best = candidate;
            }
        }
        return best;
    }

    static String trim(String text) {
        int i = 0;
        while (i < text.length() && text.charAt(i) == '0') {
            i++;
        }
        String out = text.substring(i);
        return out.isEmpty() ? "0" : out;
    }
}
