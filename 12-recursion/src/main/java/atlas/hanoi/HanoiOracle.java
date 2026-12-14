package atlas.hanoi;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** Oracles that do not use the recursion of the lesson: an iterative Hanoi that moves the smallest disk in a fixed cycle, a replay that checks every move, and loops for the three practice problems. */
public final class HanoiOracle {
    private HanoiOracle() { }

    /** Iterative solution: odd steps move disk 1 round a fixed cycle, even steps make the only legal move that leaves disk 1 alone. */
    public static List<String> iterative(int n, char from, char to, char via) {
        char[] pegs = n % 2 == 0 ? new char[] {from, via, to} : new char[] {from, to, via};
        List<Deque<Integer>> stacks = new ArrayList<>();
        for (int i = 0; i < 3; i++) stacks.add(new ArrayDeque<>());
        for (int d = n; d >= 1; d--) stacks.get(0).push(d);
        List<String> out = new ArrayList<>();
        int small = 0;
        long total = (1L << n) - 1;
        for (long step = 1; step <= total; step++) {
            int src;
            int dst;
            if (step % 2 == 1) {
                src = small;
                dst = (small + 1) % 3;
                small = dst;
            } else {
                int a = (small + 1) % 3;
                int b = (small + 2) % 3;
                int ta = stacks.get(a).isEmpty() ? Integer.MAX_VALUE : stacks.get(a).peek();
                int tb = stacks.get(b).isEmpty() ? Integer.MAX_VALUE : stacks.get(b).peek();
                if (ta < tb) {
                    src = a;
                    dst = b;
                } else {
                    src = b;
                    dst = a;
                }
            }
            int disk = stacks.get(src).pop();
            stacks.get(dst).push(disk);
            out.add(disk + " " + pegs[src] + ">" + pegs[dst]);
        }
        return out;
    }

    /** Replays moves on three pegs: every move takes the top disk of a peg onto a larger disk or an empty peg. Returns true when all n disks end on the target. */
    public static boolean replay(int n, char from, char to, char via, List<String> moves) {
        Deque<Integer> a = new ArrayDeque<>();
        Deque<Integer> b = new ArrayDeque<>();
        Deque<Integer> c = new ArrayDeque<>();
        for (int d = n; d >= 1; d--) a.push(d);
        for (String m : moves) {
            int disk = Integer.parseInt(m.substring(0, m.indexOf(' ')));
            char s = m.charAt(m.indexOf(' ') + 1);
            char t = m.charAt(m.indexOf('>') + 1);
            Deque<Integer> src = s == from ? a : s == via ? b : c;
            Deque<Integer> dst = t == from ? a : t == via ? b : c;
            if (src.isEmpty() || src.peek() != disk) return false;
            if (!dst.isEmpty() && dst.peek() < disk) return false;
            dst.push(src.pop());
        }
        return a.isEmpty() && b.isEmpty() && c.size() == n;
    }

    /** 3304 and 3307 by building the word: used only for small k. */
    public static char kthByBuilding(long k, int[] operations) {
        StringBuilder w = new StringBuilder("a");
        for (int op : operations) {
            if (w.length() >= k) break;
            int len = w.length();
            for (int i = 0; i < len; i++) w.append(op == 0 ? w.charAt(i) : (char) ('a' + (w.charAt(i) - 'a' + 1) % 26));
        }
        return w.charAt((int) k - 1);
    }

    /** 3307 by reading the bits of k - 1: each set bit j adds operations[j]. */
    public static char kthByBits(long k, int[] operations) {
        long x = k - 1;
        int shift = 0;
        for (int j = 0; x >> j > 0; j++) if ((x >> j & 1) == 1) shift += operations[j];
        return (char) ('a' + shift % 26);
    }

    /** 390 by removing the numbers from a list. */
    public static int eliminationByList(int n) {
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) list.add(i);
        boolean left = true;
        while (list.size() > 1) {
            List<Integer> keep = new ArrayList<>();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                boolean removed = left ? i % 2 == 0 : (size - 1 - i) % 2 == 0;
                if (!removed) keep.add(list.get(i));
            }
            list = keep;
            left = !left;
        }
        return list.get(0);
    }

    /** 390 by keeping only the first number, the step and the count. */
    public static int eliminationByHeadStep(int n) {
        long head = 1;
        long step = 1;
        long remain = n;
        boolean left = true;
        while (remain > 1) {
            if (left || remain % 2 == 1) head += step;
            remain /= 2;
            step *= 2;
            left = !left;
        }
        return (int) head;
    }
}
