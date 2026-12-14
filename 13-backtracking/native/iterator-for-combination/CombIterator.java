import java.util.ArrayList;
import java.util.List;

/** LeetCode 1286 Iterator for Combination, standalone: the combinations of a fixed length, in order. */
public final class CombIterator {
    private final List<String> combinations = new ArrayList<>();
    private int position;

    /** Builds every combination of the given length from the sorted distinct characters. */
    public CombIterator(String characters, int combinationLength) {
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
        build(characters, combinationLength, 0, new StringBuilder());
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

    /** The number of combinations this iterator holds. */
    public int size() {
        return combinations.size();
    }

    private void build(String characters, int length, int start, StringBuilder current) {
        if (current.length() == length) {
            combinations.add(current.toString());
            return;
        }
        int left = length - current.length();
        for (int i = start; i + left <= characters.length(); i++) {
            current.append(characters.charAt(i));
            build(characters, length, i + 1, current);
            current.setLength(current.length() - 1);
        }
    }
}
