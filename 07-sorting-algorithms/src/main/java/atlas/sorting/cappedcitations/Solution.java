package atlas.sorting.cappedcitations;

public final class Solution {
    public int hIndex(int[] citations) {
        java.util.Objects.requireNonNull(citations);
        int n = citations.length;
        if (n == Integer.MAX_VALUE) throw new IllegalArgumentException("array length");
        for (int citation : citations) if (citation < 0)
            throw new IllegalArgumentException("negative citation");
        int[] frequency = new int[n + 1];
        for (int citation : citations) frequency[Math.min(citation, n)]++;
        int atLeast = 0;
        for (int h = n; h >= 0; h--) {
            atLeast += frequency[h];
            if (atLeast >= h) return h;
        }
        throw new AssertionError("h=0 always works");
    }
}
