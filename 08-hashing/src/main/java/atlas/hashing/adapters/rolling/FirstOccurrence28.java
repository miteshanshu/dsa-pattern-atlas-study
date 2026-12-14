package atlas.hashing.adapters.rolling;

public final class FirstOccurrence28 {
    public int strStr(String haystack, String needle) {
        java.util.Objects.requireNonNull(haystack, "haystack");
        java.util.Objects.requireNonNull(needle, "needle");
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        if (m > n) return -1;
        long base = 65_537L, mod = 1_000_000_007L, power = 1;
        for (int i = 1; i < m; i++) power = power * base % mod;
        long target = 0, window = 0;
        for (int i = 0; i < m; i++) {
            target = (target * base + needle.charAt(i) + 1L) % mod;
            window = (window * base + haystack.charAt(i) + 1L) % mod;
        }
        for (int start = 0; start <= n - m; start++) {
            if (window == target) {
                int matched = 0;
                while (matched < m && haystack.charAt(start + matched) == needle.charAt(matched)) matched++;
                if (matched == m) return start;
            }
            if (start < n - m) {
                window = (window - (haystack.charAt(start) + 1L) * power % mod + mod) % mod;
                window = (window * base + haystack.charAt(start + m) + 1L) % mod;
            }
        }
        return -1;
    }
}
