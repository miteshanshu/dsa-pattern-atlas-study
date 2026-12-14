package atlas.combbound;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

/** Independent answers for the lesson and the three practice problems, each by a different method. */
public final class BoundOracle {
    private BoundOracle() { }

    /** The number of sets of k different numbers from 1 to 9 that add up to n, by one table over the numbers. */
    public static long countByDp(int k, int n) {
        long[][] ways = new long[k + 1][n + 1];
        ways[0][0] = 1;
        for (int value = 1; value <= 9; value++) {
            for (int count = k; count >= 1; count--) {
                for (int sum = n; sum >= value; sum--) {
                    ways[count][sum] += ways[count - 1][sum - value];
                }
            }
        }
        return ways[k][n];
    }

    /** The number of such sets, by visiting all 512 subsets of the nine numbers. */
    public static long countByMask(int k, int n) {
        long total = 0;
        for (int mask = 0; mask < (1 << 9); mask++) {
            int count = 0;
            int sum = 0;
            for (int value = 1; value <= 9; value++) {
                if ((mask & (1 << (value - 1))) != 0) {
                    count++;
                    sum += value;
                }
            }
            if (count == k && sum == n) {
                total++;
            }
        }
        return total;
    }

    /** Every self dividing number in the range, by testing each number with a loop over its digits. */
    public static List<Integer> selfDividingByLoop(int left, int right) {
        List<Integer> out = new ArrayList<>();
        for (int value = left; value <= right; value++) {
            int rest = value;
            boolean ok = true;
            while (rest > 0) {
                int digit = rest % 10;
                if (digit == 0 || value % digit != 0) {
                    ok = false;
                    break;
                }
                rest /= 10;
            }
            if (ok) {
                out.add(value);
            }
        }
        return out;
    }

    /** Every combination of the given length in lexicographic order, by visiting all masks of the characters. */
    public static List<String> combinationsByMask(String characters, int length) {
        TreeSet<String> out = new TreeSet<>();
        int size = characters.length();
        for (int mask = 0; mask < (1 << size); mask++) {
            if (Integer.bitCount(mask) != length) {
                continue;
            }
            StringBuilder text = new StringBuilder();
            for (int i = 0; i < size; i++) {
                if ((mask & (1 << i)) != 0) {
                    text.append(characters.charAt(i));
                }
            }
            out.add(text.toString());
        }
        return new ArrayList<>(out);
    }

    /** The valid strings with the fewest removals, by trying every set of removals for a short input. */
    public static List<String> parensByBrute(String s) {
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                positions.add(i);
            }
        }
        int total = positions.size();
        if (total > 16) {
            throw new IllegalArgumentException("the brute force is limited to 16 parentheses");
        }
        int best = Integer.MAX_VALUE;
        TreeSet<String> answers = new TreeSet<>();
        for (int mask = 0; mask < (1 << total); mask++) {
            int removed = Integer.bitCount(mask);
            if (removed > best) {
                continue;
            }
            StringBuilder text = new StringBuilder();
            int index = 0;
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '(' || c == ')') {
                    boolean drop = (mask & (1 << index)) != 0;
                    index++;
                    if (drop) {
                        continue;
                    }
                }
                text.append(c);
            }
            String candidate = text.toString();
            if (!isValid(candidate)) {
                continue;
            }
            if (removed < best) {
                best = removed;
                answers.clear();
            }
            answers.add(candidate);
        }
        return new ArrayList<>(answers);
    }

    private static boolean isValid(String text) {
        int depth = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '(') {
                depth++;
            } else if (c == ')') {
                depth--;
                if (depth < 0) {
                    return false;
                }
            }
        }
        return depth == 0;
    }

    /** The number of parentheses in a text, which bounds the brute force. */
    public static int parenCount(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                total++;
            }
        }
        return total;
    }

    /** The sorted texts of a list of answers, for a comparison that does not depend on the order. */
    public static List<String> sortedTexts(List<List<Integer>> answers) {
        List<String> out = new ArrayList<>();
        for (List<Integer> answer : answers) {
            out.add(answer.toString());
        }
        out.sort(null);
        return out;
    }

    /** A sorted copy of a list of strings. */
    public static List<String> sorted(List<String> texts) {
        List<String> out = new ArrayList<>(texts);
        out.sort(null);
        return out;
    }
}
