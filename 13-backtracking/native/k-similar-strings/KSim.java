/** K-Similar Strings (LeetCode 854), standalone: fewest swaps, fixing the leftmost wrong position. */
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

public final class KSim {
    public static int kSimilarity(String s1, String s2) {
        if (s1.equals(s2)) return 0;
        Set<String> seen = new HashSet<>();
        ArrayDeque<String> open = new ArrayDeque<>();
        open.add(s1);
        seen.add(s1);
        int swaps = 0;
        while (!open.isEmpty()) {
            int width = open.size();
            swaps++;
            for (int round = 0; round < width; round++) {
                String state = open.poll();
                int first = 0;
                while (first < state.length() && state.charAt(first) == s2.charAt(first)) first++;
                for (int other = first + 1; other < state.length(); other++) {
                    if (state.charAt(other) != s2.charAt(first) || state.charAt(other) == s2.charAt(other)) continue;
                    String next = swapped(state, first, other);
                    if (next.equals(s2)) return swaps;
                    if (seen.add(next)) open.add(next);
                }
            }
        }
        return -1;
    }

    static String swapped(String state, int one, int other) {
        char[] letters = state.toCharArray();
        char held = letters[one];
        letters[one] = letters[other];
        letters[other] = held;
        return new String(letters);
    }

    public static void main(String[] args) {
        System.out.println("ab/ba -> " + kSimilarity("ab", "ba"));
        System.out.println("abc/bca -> " + kSimilarity("abc", "bca"));
        System.out.println("aabc/abca -> " + kSimilarity("aabc", "abca"));
    }
}
