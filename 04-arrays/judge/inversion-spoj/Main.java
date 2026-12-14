import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.io.*;



/** Complete SPOJ INVCNT stdin/stdout shape. Whitespace, including blank lines, is ignored. */
public final class Main {
    private Main() { }

    public static void main(String[] args) throws IOException {
        FastInput in = new FastInput();
        int tests = in.nextInt();
        StringBuilder output = new StringBuilder();
        for (int t = 0; t < tests; t++) {
            int n = in.nextInt();
            int[] values = new int[n];
            for (int i = 0; i < n; i++) values[i] = in.nextInt();
            output.append(InversionCounts.byMergeSort(values)).append('\n');
        }
        System.out.print(output);
    }

    private static final class FastInput {
        private final BufferedInputStream input = new BufferedInputStream(System.in);

        private int nextInt() throws IOException {
            int c;
            do {
                c = input.read();
                if (c < 0) throw new EOFException("Expected another integer");
            } while (c <= ' ');
            int value = 0;
            while (c > ' ') {
                if (c < '0' || c > '9') throw new IOException("Expected nonnegative integer");
                value = Math.addExact(Math.multiplyExact(value, 10), c - '0');
                c = input.read();
            }
            return value;
        }
    }
}



/** Strict inversions. Input stays unchanged; counts use long. */
final class InversionCounts {
    private InversionCounts() { }

    public static long byMergeSort(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] values = input.clone();
        return sortAndCount(values, new int[values.length], 0, values.length);
    }

    private static long sortAndCount(int[] a, int[] work, int lo, int hi) {
        if (hi - lo < 2) return 0;
        int mid = lo + (hi - lo) / 2;
        long count = sortAndCount(a, work, lo, mid)
                + sortAndCount(a, work, mid, hi);
        int left = lo;
        int right = mid;
        int out = lo;
        while (left < mid && right < hi) {
            if (a[left] <= a[right]) {
                // Equal values do not form strict inversions.
                work[out++] = a[left++];
            } else {
                work[out++] = a[right++];
                count += mid - left;
            }
        }
        while (left < mid) work[out++] = a[left++];
        while (right < hi) work[out++] = a[right++];
        System.arraycopy(work, lo, a, lo, hi - lo);
        return count;
    }

    public static long byFenwick(int[] input) {
        int[] smaller = smallerToRight(input);
        long count = 0;
        for (int value : smaller) count += value;
        return count;
    }

    /** Each result[i] counts indices j > i with input[j] < input[i]. */
    public static int[] smallerToRight(int[] input) {
        Objects.requireNonNull(input, "input");
        int[] ranks = input.clone();
        sortAndCount(ranks, new int[ranks.length], 0, ranks.length);
        int distinct = 0;
        for (int value : ranks) {
            if (distinct == 0 || value != ranks[distinct - 1]) {
                ranks[distinct++] = value;
            }
        }
        // Zero-based Fenwick storage needs no length+1 allocation.
        int[] tree = new int[distinct];
        int[] answer = new int[input.length];
        for (int i = input.length - 1; i >= 0; i--) {
            int rank = lowerBound(ranks, distinct, input[i]);
            int total = 0;
            for (int p = rank - 1; p >= 0; p = (p & (p + 1)) - 1) {
                total += tree[p];
            }
            answer[i] = total;
            // Query first: the tree represents exactly the suffix after i.
            for (int p = rank; p < tree.length; ) {
                tree[p]++;
                int next = p | (p + 1);
                if (next <= p) break;
                p = next;
            }
        }
        return answer;
    }

    private static int lowerBound(int[] sorted, int size, int target) {
        int lo = 0;
        int hi = size;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (sorted[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
