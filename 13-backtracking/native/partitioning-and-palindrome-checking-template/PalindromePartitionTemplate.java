import java.util.ArrayList;
import java.util.List;

/**
 * Partitioning with a palindrome check, standalone: extend the current cut one piece at a time, keep a
 * piece only when it reads the same forwards and backwards, and record the cut when the text runs out.
 */
public final class PalindromePartitionTemplate {
    public static List<List<String>> partitions(String text) {
        List<List<String>> out = new ArrayList<>();
        step(text, 0, new ArrayList<>(), out);
        return out;
    }

    private static void step(String text, int start, List<String> current, List<List<String>> out) {
        if (start == text.length()) {
            out.add(new ArrayList<>(current));
            return;
        }
        for (int end = start + 1; end <= text.length(); end++) {
            if (!reads(text, start, end)) continue;
            current.add(text.substring(start, end));
            step(text, end, current, out);
            current.remove(current.size() - 1);
        }
    }

    private static boolean reads(String text, int start, int end) {
        int left = start;
        int right = end - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(partitions("aab"));
    }
}
