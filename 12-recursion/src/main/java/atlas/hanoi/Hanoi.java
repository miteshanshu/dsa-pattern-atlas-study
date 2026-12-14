package atlas.hanoi;

import java.util.ArrayList;
import java.util.List;

/** Tower of Hanoi by recursive state reduction. A call for n disks reduces the state to two calls for n - 1 disks with the roles of the pegs changed: the top n - 1 disks go to the spare peg, disk n goes to the target, and the n - 1 disks go from the spare peg to the target. */
public final class Hanoi {
    /** The most disks accepted for a move list, so the 2^n - 1 moves stay small. */
    public static final int MAX_DISKS = 20;
    /** The most disks accepted for a count, so 2^n - 1 fits in a long. */
    public static final int MAX_COUNT_DISKS = 62;

    private Hanoi() { }

    /** Every move, as "disk from>to", in the order the calls make them. */
    public static List<String> moves(int disks, char from, char to, char via) {
        if (disks < 0 || disks > MAX_DISKS) throw new IllegalArgumentException("disks out of range: " + disks);
        if (from == to || from == via || to == via) throw new IllegalArgumentException("pegs must differ");
        List<String> out = new ArrayList<>();
        move(disks, from, to, via, out);
        return out;
    }

    private static void move(int n, char from, char to, char via, List<String> out) {
        if (n == 0) return;
        move(n - 1, from, via, to, out);
        out.add(n + " " + from + ">" + to);
        move(n - 1, via, to, from, out);
    }

    /** The calls made for this many disks, counted by running the recursion. */
    public static long callsByRunning(int disks) {
        if (disks < 0 || disks > MAX_DISKS) throw new IllegalArgumentException("disks out of range: " + disks);
        return count(disks);
    }

    private static long count(int n) {
        if (n == 0) return 1;
        return 1 + count(n - 1) + count(n - 1);
    }

    /** The fewest moves, 2^n - 1. */
    public static long moveCount(int disks) {
        if (disks < 0 || disks > MAX_COUNT_DISKS) throw new IllegalArgumentException("disks out of range: " + disks);
        return (1L << disks) - 1;
    }

    /** The calls the recursion makes, 2^(n + 1) - 1. */
    public static long callCount(int disks) {
        if (disks < 0 || disks > MAX_COUNT_DISKS - 1) throw new IllegalArgumentException("disks out of range: " + disks);
        return (1L << (disks + 1)) - 1;
    }
}
