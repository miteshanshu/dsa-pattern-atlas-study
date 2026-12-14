package atlas.hanoi;

/** Standalone solution for the second game: the word after m operations has 2^m characters, so a k in the second half is a copy of position k minus half, with one added letter when that operation was type 1. */
public final class KthCharacterTwo {
    public char kthCharacter(long k, int[] operations) {
        return (char) ('a' + shift(k, operations, new int[1]));
    }

    /** The calls made for this k, counted by running the search. */
    public int calls(long k, int[] operations) {
        int[] calls = new int[1];
        shift(k, operations, calls);
        return calls[0];
    }

    private int shift(long k, int[] ops, int[] calls) {
        calls[0]++;
        if (k == 1) return 0;
        int m = 0;
        long len = 1;
        while (len < k) {
            len *= 2;
            m++;
        }
        int inner = shift(k - len / 2, ops, calls);
        return ops[m - 1] == 1 ? (inner + 1) % 26 : inner;
    }
}
