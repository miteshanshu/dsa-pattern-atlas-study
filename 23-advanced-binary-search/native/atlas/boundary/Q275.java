package atlas.boundary;

/**
 * 275. H-Index II.
 *
 * <p>The citations are sorted, so paper i has n - i papers at or after it. The h-index is the largest h
 * with at least h papers cited at least h times, which is the first index i whose citation count reaches
 * n - i, read from the other side: the answer is n minus that index. The predicate over i is monotone
 * because the citation counts never fall while n - i never rises.
 */
public final class Q275 {
    private Q275() { }

    public static int hIndex(int[] citations) {
        int n = citations.length;
        int first = BoundarySearch.firstTrue(0, n - 1, i -> citations[i] >= n - i);
        return n - first;
    }
}
