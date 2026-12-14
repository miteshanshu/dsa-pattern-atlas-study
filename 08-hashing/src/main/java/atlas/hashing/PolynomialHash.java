package atlas.hashing;

import java.util.Objects;

/** High-power-first polynomial fingerprints over Java UTF-16 code units. */
public final class PolynomialHash {
    public static final long BASE = 65_537L;
    public static final long MODULUS = 1_000_000_007L;
    private PolynomialHash() { }

    /** Immutable prefix fingerprints. Equality of hashes alone never proves text equality. */
    public static final class Prefix {
        private final String text;
        private final long modulus;
        private final long[] prefix, powers;
        public Prefix(String text) { this(text, BASE, MODULUS); }
        public Prefix(String text, long base, long modulus) {
            this.text = Objects.requireNonNull(text, "text");
            parameters(base, modulus);
            this.modulus = modulus;
            prefix = new long[text.length() + 1];
            powers = new long[text.length() + 1];
            powers[0] = 1;
            for (int i = 0; i < text.length(); i++) {
                prefix[i + 1] = (prefix[i] * base + text.charAt(i) + 1L) % modulus;
                powers[i + 1] = powers[i] * base % modulus;
            }
        }
        public int length() { return text.length(); }
        /** O(1), half-open [from,to); empty ranges hash to zero. */
        public long hash(int from, int to) {
            Objects.checkFromToIndex(from, to, text.length());
            long removed = prefix[from] * powers[to - from] % modulus;
            return (prefix[to] - removed + modulus) % modulus;
        }
        /** Exact equality, with a fingerprint filter. O(length) worst case. */
        public boolean equalRanges(int a, int b, int length) {
            if (length < 0 || a < 0 || b < 0 || a > text.length() - length
                    || b > text.length() - length) throw new IndexOutOfBoundsException();
            if (hash(a, a + length) != hash(b, b + length)) return false;
            for (int i = 0; i < length; i++) {
                if (text.charAt(a + i) != text.charAt(b + i)) return false;
            }
            return true;
        }
    }

    /** Independent O(length) Horner baseline, without prefix arrays. */
    public static long direct(String text, int from, int to, long base, long modulus) {
        Objects.requireNonNull(text, "text"); parameters(base, modulus);
        Objects.checkFromToIndex(from, to, text.length());
        long hash = 0;
        for (int i = from; i < to; i++) hash = (hash * base + text.charAt(i) + 1L) % modulus;
        return hash;
    }

    /** O(n) arithmetic, O(1) temporary state plus O(n-width+1) returned hashes. */
    public static long[] windows(String text, int width, long base, long modulus) {
        Objects.requireNonNull(text, "text"); parameters(base, modulus);
        if (width < 0 || width > text.length()) throw new IllegalArgumentException("width");
        long[] result = new long[text.length() - width + 1];
        if (width == 0) return result;
        long power = 1;
        for (int i = 1; i < width; i++) power = power * base % modulus;
        long value = direct(text, 0, width, base, modulus);
        for (int start = 0; start < result.length; start++) {
            result[start] = value;
            if (start + width < text.length()) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                value = (value - outgoing + modulus) % modulus;
                value = (value * base + text.charAt(start + width) + 1L) % modulus;
            }
        }
        return result;
    }

    public static int firstIndex(String text, String pattern) {
        return firstIndex(text, pattern, BASE, MODULUS);
    }
    /** Exact collision-verified search. O(n+m+c*m) time, O(1) working space. */
    public static int firstIndex(String text, String pattern, long base, long modulus) {
        Objects.requireNonNull(text, "text"); Objects.requireNonNull(pattern, "pattern");
        parameters(base, modulus);
        int n = text.length(), m = pattern.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long power = 1;
        for (int i = 1; i < m; i++) power = power * base % modulus;
        long target = direct(pattern, 0, m, base, modulus);
        long window = direct(text, 0, m, base, modulus);
        for (int start = 0; start <= n - m; start++) {
            if (window == target && matches(text, pattern, start)) return start;
            if (start < n - m) {
                long outgoing = (text.charAt(start) + 1L) * power % modulus;
                window = (window - outgoing + modulus) % modulus;
                window = (window * base + text.charAt(start + m) + 1L) % modulus;
            }
        }
        return -1;
    }
    private static boolean matches(String text, String pattern, int start) {
        for (int j = 0; j < pattern.length(); j++) {
            if (text.charAt(start + j) != pattern.charAt(j)) return false;
        }
        return true;
    }
    private static void parameters(long base, long modulus) {
        if (modulus < 2 || modulus > 1_000_000_009L || base < 1 || base >= modulus) {
            throw new IllegalArgumentException("require 1 <= base < modulus <= 1000000009");
        }
    }
}
