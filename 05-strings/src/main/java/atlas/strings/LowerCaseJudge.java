package atlas.strings;

/** LeetCode709 uses printable ASCII, so ASCII-only conversion is sufficient. */
public final class LowerCaseJudge {
    public String toLowerCase(String s) {
        return StringTraversal.lowerAscii(s);
    }
}
