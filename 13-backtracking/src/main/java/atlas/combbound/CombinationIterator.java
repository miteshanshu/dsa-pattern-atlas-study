package atlas.combbound;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 1286 Iterator for Combination: the combinations of a sorted string of distinct letters,
 * of a fixed length, handed out one at a time in lexicographic order. Every combination is built
 * once, in order, by choosing the next position from the one after the previous choice.
 */
public final class CombinationIterator {
    private final List<String> combinations;
    private int position;

    /** Builds every combination of the given length from the sorted distinct characters. */
    public CombinationIterator(String characters, int combinationLength) {
        if (characters == null || characters.isEmpty() || characters.length() > 15) {
            throw new IllegalArgumentException("characters are required and at most 15 are accepted");
        }
        if (combinationLength < 1 || combinationLength > characters.length()) {
            throw new IllegalArgumentException("the length must be between 1 and the number of characters");
        }
        for (int i = 1; i < characters.length(); i++) {
            if (characters.charAt(i) <= characters.charAt(i - 1)) {
                throw new IllegalArgumentException("the characters must be sorted and distinct");
            }
        }
        this.combinations = new ArrayList<>();
        build(characters, combinationLength, 0, new StringBuilder(), combinations);
        this.position = 0;
    }

    /** The next combination, in lexicographic order. */
    public String next() {
        if (position >= combinations.size()) {
            throw new IllegalStateException("there is no next combination");
        }
        return combinations.get(position++);
    }

    /** Whether a combination is still waiting. */
    public boolean hasNext() {
        return position < combinations.size();
    }

    /** The number of combinations this iterator holds, which is the binomial coefficient of the two sizes. */
    public int size() {
        return combinations.size();
    }

    private static void build(String characters, int length, int start, StringBuilder current, List<String> out) {
        if (current.length() == length) {
            out.add(current.toString());
            return;
        }
        int left = length - current.length();
        for (int i = start; i + left <= characters.length(); i++) {
            current.append(characters.charAt(i));
            build(characters, length, i + 1, current, out);
            current.setLength(current.length() - 1);
        }
    }
}
