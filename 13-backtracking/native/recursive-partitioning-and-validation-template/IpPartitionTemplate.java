import java.util.ArrayList;
import java.util.List;

/**
 * Recursive partitioning with validation, standalone: cut a text into a fixed number of pieces, taking
 * one piece at a time, refusing a piece that breaks the rule before it is taken, and refusing a whole
 * branch when the characters left cannot fill the pieces left. The rule here is the address rule; a
 * reader swaps that one method for another problem.
 */
public final class IpPartitionTemplate {
    public static List<String> partitions(String text, int slots) {
        List<String> out = new ArrayList<>();
        step(text, 0, slots, new ArrayList<>(), out);
        return out;
    }

    private static void step(String text, int start, int slots, List<String> current, List<String> out) {
        if (current.size() == slots) {
            if (start == text.length()) {
                out.add(String.join(".", current));
            }
            return;
        }
        int left = text.length() - start;
        int open = slots - current.size();
        if (left < open || left > open * 3) {
            return;
        }
        for (int end = start + 1; end <= Math.min(start + 3, text.length()); end++) {
            if (!valid(text, start, end)) {
                continue;
            }
            current.add(text.substring(start, end));
            step(text, end, slots, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static boolean valid(String text, int start, int end) {
        int length = end - start;
        if (length > 1 && text.charAt(start) == '0') {
            return false;
        }
        if (length < 3) {
            return true;
        }
        int value = Integer.parseInt(text.substring(start, end));
        return value <= 255;
    }

    public static void main(String[] args) {
        System.out.println(partitions("25525511135", 4));
    }
}
