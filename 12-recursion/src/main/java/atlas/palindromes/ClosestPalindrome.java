package atlas.palindromes;

/** Standalone solution: the closest palindrome is one of five candidates. Three come from the left half, which is mirrored onto the right half by a recursion on the two ends, after changing the half by minus one, zero and plus one. The other two are the all-nines number one digit shorter and the number one followed by zeros and a one that is one digit longer. */
public final class ClosestPalindrome {
    public String nearestPalindromic(String n) {
        int len = n.length();
        long value = Long.parseLong(n);
        long half = Long.parseLong(n.substring(0, (len + 1) / 2));
        long[] candidates = {
            pow10(len - 1) - 1,
            pow10(len) + 1,
            mirror(half - 1, len),
            mirror(half, len),
            mirror(half + 1, len)
        };
        long best = -1;
        for (long c : candidates) {
            if (c == value || c < 0) continue;
            if (best < 0 || Math.abs(c - value) < Math.abs(best - value)
                || (Math.abs(c - value) == Math.abs(best - value) && c < best)) best = c;
        }
        return Long.toString(best);
    }

    private long pow10(int e) {
        long r = 1;
        for (int i = 0; i < e; i++) r *= 10;
        return r;
    }

    private long mirror(long half, int len) {
        if (half <= 0) return -1;
        char[] a = new char[len];
        String h = Long.toString(half);
        if (h.length() != (len + 1) / 2) return -1;
        for (int i = 0; i < h.length(); i++) a[i] = h.charAt(i);
        fill(a, 0, len - 1);
        return Long.parseLong(new String(a));
    }

    private void fill(char[] a, int left, int right) {
        if (left >= right) return;
        a[right] = a[left];
        fill(a, left + 1, right - 1);
    }
}
