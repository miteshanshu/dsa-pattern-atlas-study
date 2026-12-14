package atlas.atkdigits;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/**
 * The smallest number left after removing k digits, two ways: every choice of kept positions, and the greedy stack that
 * removes a digit the moment a smaller one follows it.
 */
public final class RemoveKDigits {
    private RemoveKDigits() {
    }

    /**
     * The greedy stack: while a removal is still allowed and the digit on top is larger than the arriving one, the top is
     * removed, because keeping it can only make the number larger. Whatever is left of the budget is taken from the end.
     */
    public static KResult stack(String num, int k) {
        Deque<Character> kept = new ArrayDeque<>();
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        int budget = k;
        for (int i = 0; i < num.length(); i++) {
            char digit = num.charAt(i);
            reads++;
            while (!kept.isEmpty() && budget > 0 && kept.peek() > digit) {
                kept.pop();
                pops++;
                budget--;
            }
            kept.push(digit);
            pushes++;
        }
        StringBuilder built = new StringBuilder();
        for (Iterator<Character> it = kept.descendingIterator(); it.hasNext();) {
            built.append(it.next());
        }
        int remaining = budget;
        if (remaining > 0) {
            built.setLength(built.length() - remaining);
        }
        String trimmed = built.toString();
        int start = 0;
        while (start < trimmed.length() && trimmed.charAt(start) == '0') {
            start++;
        }
        trimmed = trimmed.substring(start);
        if (trimmed.isEmpty()) {
            trimmed = "0";
        }
        return new KResult(trimmed, pops + remaining, reads, pushes, pops);
    }

    /** The direct choice: every way of keeping the right number of digits, and the smallest number wins. */
    public static KResult brute(String num, int k) {
        String best = choose(num, 0, num.length() - k, "");
        if (best == null || best.isEmpty()) {
            best = "0";
        }
        best = trim(best);
        if (best.isEmpty()) {
            best = "0";
        }
        return new KResult(best, k, num.length(), 0, 0);
    }

    private static String choose(String num, int at, int left, String built) {
        if (left == 0) {
            return built;
        }
        if (num.length() - at < left) {
            return null;
        }
        String skip = choose(num, at + 1, left, built);
        String take = choose(num, at + 1, left - 1, built + num.charAt(at));
        if (skip == null) {
            return take;
        }
        if (take == null) {
            return skip;
        }
        return smallest(skip, take);
    }

    /** The smaller of two kept numbers, compared as numbers rather than as text so leading zeros do not win. */
    static String smallest(String a, String b) {
        String left = trim(a);
        String right = trim(b);
        if (left.length() != right.length()) {
            return left.length() < right.length() ? a : b;
        }
        return left.compareTo(right) <= 0 ? a : b;
    }

    static String trim(String value) {
        int start = 0;
        while (start < value.length() - 1 && value.charAt(start) == '0') {
            start++;
        }
        return value.substring(start);
    }
}
