import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter for LeetCode 1286, with the constructor and the two methods the problem asks for. */
class CombinationIterator {
    private final List<String> combinations = new ArrayList<>();
    private int position;

    public CombinationIterator(String characters, int combinationLength) {
        build(characters, combinationLength, 0, new StringBuilder());
    }

    public String next() {
        return combinations.get(position++);
    }

    public boolean hasNext() {
        return position < combinations.size();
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
