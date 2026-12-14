import java.util.ArrayList;
import java.util.List;

/**
 * Balanced state tracking, standalone: two counters, brackets opened and brackets closed, decide which
 * bracket may be placed next, so every prefix stays legal and no branch is ever built and then repaired.
 * The same two counters answer how deep a text goes and how many brackets it is missing; a reader swaps
 * the alphabet for another pair of symbols that must stay in balance.
 */
public final class BracketBalanceTemplate {
    private BracketBalanceTemplate() { }

    public static List<String> generate(int pairs) {
        List<String> out = new ArrayList<>();
        step(pairs, 0, 0, new StringBuilder(), out);
        return out;
    }

    private static void step(int pairs, int opened, int closed, StringBuilder current, List<String> out) {
        if (current.length() == 2 * pairs) {
            out.add(current.toString());
            return;
        }
        if (opened < pairs) {
            current.append('(');
            step(pairs, opened + 1, closed, current, out);
            current.setLength(current.length() - 1);
        }
        if (closed < opened) {
            current.append(')');
            step(pairs, opened, closed + 1, current, out);
            current.setLength(current.length() - 1);
        }
    }

    public static int deepest(String text) {
        int open = 0;
        int deepest = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
                deepest = Math.max(deepest, open);
            } else if (letter == ')') {
                open--;
            }
        }
        return deepest;
    }

    public static int missing(String text) {
        int open = 0;
        int missing = 0;
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter == '(') {
                open++;
            } else if (open > 0) {
                open--;
            } else {
                missing++;
            }
        }
        return missing + open;
    }

    public static void main(String[] args) {
        System.out.println(generate(3).size());
        System.out.println(deepest("(1+(2*3)+((8)/4))+1"));
        System.out.println(missing("()))(("));
    }
}
