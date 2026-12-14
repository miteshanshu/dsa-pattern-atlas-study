package atlas.hanoi;

/** Standalone solution: after the first left-to-right pass only the even numbers remain, which is a list half as long numbered 2, 4, 6 and so on. The next pass runs right to left, so the survivor of n numbers is 2 * (n / 2 + 1 - the survivor of n / 2 numbers). */
public final class EliminationGame {
    public int lastRemaining(int n) {
        return last(n, new int[1]);
    }

    /** The calls made for this n, counted by running the search. */
    public int calls(int n) {
        int[] calls = new int[1];
        last(n, calls);
        return calls[0];
    }

    private int last(int n, int[] calls) {
        calls[0]++;
        if (n == 1) return 1;
        return 2 * (n / 2 + 1 - last(n / 2, calls));
    }
}
