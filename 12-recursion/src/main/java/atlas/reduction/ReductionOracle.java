package atlas.reduction;

import java.math.BigInteger;
import java.util.ArrayDeque;

/** Loop and search oracles for the reduction lesson: the same answers without the recursion of the solutions. */
public final class ReductionOracle {
    private static final long MOD = 1_000_000_007L;

    private ReductionOracle() { }

    /** The sum by a loop. */
    public static long sumByLoop(int[] values) {
        long total = 0;
        for (int v : values) total += v;
        return total;
    }

    /** The calls of the halves reduction counted with an explicit stack of range sizes. */
    public static int halvesCallsByStack(int length) {
        int calls = 0;
        ArrayDeque<Integer> sizes = new ArrayDeque<>();
        sizes.push(length);
        while (!sizes.isEmpty()) {
            int size = sizes.pop();
            calls++;
            if (size > 1) {
                sizes.push(size / 2);
                sizes.push(size - size / 2);
            }
        }
        return calls;
    }

    /** The answer of problem 1945 by building the converted number as text and summing its digits k times. */
    public static int luckyByText(String s, int k) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) sb.append(c - 'a' + 1);
        BigInteger n = new BigInteger(sb.toString());
        for (int i = 0; i < k; i++) {
            int total = 0;
            for (char d : n.toString().toCharArray()) total += d - '0';
            n = BigInteger.valueOf(total);
        }
        return n.intValue();
    }

    /** The answer of problem 2221 from one row of Pascal's triangle taken modulo 10. */
    public static int triangularByPascal(int[] nums) {
        int n = nums.length;
        int[] row = new int[n];
        row[0] = 1;
        for (int r = 1; r < n; r++) for (int j = r; j >= 1; j--) row[j] = (row[j] + row[j - 1]) % 10;
        int total = 0;
        for (int i = 0; i < n; i++) total = (total + row[i] * nums[i]) % 10;
        return total;
    }

    /** The answer of problem 1639 by a table over the target prefix, filled column by column from the left. */
    public static int waysByColumns(String[] words, String target) {
        int columns = words[0].length();
        long[] ways = new long[target.length() + 1];
        ways[0] = 1;
        for (int c = 0; c < columns; c++) {
            int[] count = new int[26];
            for (String w : words) count[w.charAt(c) - 'a']++;
            for (int i = target.length(); i >= 1; i--) ways[i] = (ways[i] + ways[i - 1] * count[target.charAt(i - 1) - 'a']) % MOD;
        }
        return (int) ways[target.length()];
    }

    /** The answer of problem 1639 by trying every choice, for tiny inputs only. */
    public static int waysByTrying(String[] words, String target) {
        return (int) (try1(words, target, 0, 0) % MOD);
    }

    private static long try1(String[] words, String target, int at, int fromColumn) {
        if (at == target.length()) return 1;
        long total = 0;
        for (int c = fromColumn; c < words[0].length(); c++)
            for (String w : words) if (w.charAt(c) == target.charAt(at)) total += try1(words, target, at + 1, c + 1);
        return total;
    }
}
