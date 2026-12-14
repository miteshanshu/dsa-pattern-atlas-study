package atlas.stackmatch;

/** What a matching pass found: whether it balanced, why it stopped, and what it measured on the way. */
public final class MatchResult {
    public static final String BALANCED = "balanced";
    public static final String CLOSER_FIRST = "closer with nothing open";
    public static final String WRONG_TYPE = "closer of the wrong type";
    public static final String OPENERS_LEFT = "openers left open";

    private final String verdict;
    private final int index;
    private final char character;
    private final int unmatched;
    private final int maxDepth;
    private final int pushes;
    private final int pops;
    private final int[][] pairs;

    MatchResult(String verdict, int index, char character, int unmatched, int maxDepth, int pushes, int pops, int[][] pairs) {
        this.verdict = verdict;
        this.index = index;
        this.character = character;
        this.unmatched = unmatched;
        this.maxDepth = maxDepth;
        this.pushes = pushes;
        this.pops = pops;
        this.pairs = pairs;
    }

    public boolean balanced() {
        return verdict.equals(BALANCED);
    }

    public String verdict() {
        return verdict;
    }

    /** Where the pass stopped, or the length of the string when nothing stopped it. */
    public int index() {
        return index;
    }

    public char character() {
        return character;
    }

    /** How many openers were still open when the pass ended. */
    public int unmatched() {
        return unmatched;
    }

    public int maxDepth() {
        return maxDepth;
    }

    public int pushes() {
        return pushes;
    }

    public int pops() {
        return pops;
    }

    public int[][] pairs() {
        return pairs;
    }

    public String pairText() {
        StringBuilder out = new StringBuilder();
        for (int[] pair : pairs) {
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append('(').append(pair[0]).append(',').append(pair[1]).append(')');
        }
        return out.length() == 0 ? "none" : out.toString();
    }
}
