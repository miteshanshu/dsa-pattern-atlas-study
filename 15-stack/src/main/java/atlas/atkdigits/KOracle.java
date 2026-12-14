package atlas.atkdigits;

/** The references: every choice of kept positions, and the digit walk for the increasing digits. */
public final class KOracle {
    private KOracle() {
    }

    /** Every subset of positions of the right size, kept in order, and the smallest number wins. */
    public static String smallest(String num, int k) {
        int keep = num.length() - k;
        String best = null;
        for (int mask = 0; mask < (1 << num.length()); mask++) {
            if (Integer.bitCount(mask) != keep) {
                continue;
            }
            StringBuilder built = new StringBuilder();
            for (int i = 0; i < num.length(); i++) {
                if ((mask & (1 << (num.length() - 1 - i))) != 0) {
                    built.append(num.charAt(i));
                }
            }
            String candidate = trimZeros(built.toString());
            if (candidate.isEmpty()) {
                candidate = "0";
            }
            if (best == null) {
                best = candidate;
            } else if (candidate.length() != best.length()) {
                best = candidate.length() < best.length() ? candidate : best;
            } else if (candidate.compareTo(best) < 0) {
                best = candidate;
            }
        }
        return best == null ? "0" : best;
    }

    private static String trimZeros(String value) {
        int start = 0;
        while (start < value.length() - 1 && value.charAt(start) == '0') {
            start++;
        }
        return value.substring(start);
    }

    /** Every subsequence of the right length with enough of the letter, and the smallest one wins. */
    public static String smallestSubsequence(String s, int k, char letter, int repetition) {
        String best = null;
        for (int mask = 0; mask < (1 << s.length()); mask++) {
            if (Integer.bitCount(mask) != k) {
                continue;
            }
            StringBuilder built = new StringBuilder();
            int have = 0;
            for (int i = 0; i < s.length(); i++) {
                if ((mask & (1 << (s.length() - 1 - i))) != 0) {
                    built.append(s.charAt(i));
                    if (s.charAt(i) == letter) {
                        have++;
                    }
                }
            }
            if (have < repetition) {
                continue;
            }
            String candidate = built.toString();
            if (best == null || candidate.compareTo(best) < 0) {
                best = candidate;
            }
        }
        return best == null ? "" : best;
    }

    /** The largest number at or below n whose digits never decrease, found by trying every number. */
    public static int largestIncreasing(int n) {
        for (int candidate = n; candidate >= 0; candidate--) {
            if (increasing(candidate)) {
                return candidate;
            }
        }
        return 0;
    }

    private static boolean increasing(int value) {
        String digits = Integer.toString(value);
        for (int i = 1; i < digits.length(); i++) {
            if (digits.charAt(i) < digits.charAt(i - 1)) {
                return false;
            }
        }
        return true;
    }
}
