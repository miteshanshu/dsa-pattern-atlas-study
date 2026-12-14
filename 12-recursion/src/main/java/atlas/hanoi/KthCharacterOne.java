package atlas.hanoi;

/** Standalone solution for the first game: the word doubles each round, so the k-th character is the character at k minus half the length with one added letter. */
public final class KthCharacterOne {
    public char kthCharacter(int k) {
        return (char) ('a' + shift(k, new int[1]));
    }

    /** The calls made for this k, counted by running the search. */
    public int calls(int k) {
        int[] calls = new int[1];
        shift(k, calls);
        return calls[0];
    }

    private int shift(long k, int[] calls) {
        calls[0]++;
        if (k == 1) return 0;
        long len = 1;
        while (len < k) len *= 2;
        return (shift(k - len / 2, calls) + 1) % 26;
    }
}
