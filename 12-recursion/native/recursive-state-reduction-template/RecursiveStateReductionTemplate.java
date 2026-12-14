import java.util.ArrayList;
import java.util.List;

/** Template: recursive state reduction. The state is the number of disks and the roles of the three pegs. A call for n disks makes two calls for n - 1 disks with the roles changed, and makes one move between them. */
public final class RecursiveStateReductionTemplate {
    /** The most disks accepted for a move list, so the 2^n - 1 moves stay small. */
    public static final int MAX_DISKS = 20;

    private RecursiveStateReductionTemplate() { }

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

    /** The fewest moves, 2^n - 1, for up to 62 disks. */
    public static long moveCount(int disks) {
        if (disks < 0 || disks > 62) throw new IllegalArgumentException("disks out of range: " + disks);
        return (1L << disks) - 1;
    }
}
