package atlas.arrays;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;

/** Complete SPOJ INVCNT stdin/stdout shape. Whitespace, including blank lines, is ignored. */
public final class InversionCountInput {
    private InversionCountInput() { }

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
