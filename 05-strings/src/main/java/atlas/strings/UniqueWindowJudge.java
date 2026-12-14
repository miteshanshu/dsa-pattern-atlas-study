package atlas.strings;

/** LeetCode 3 length-only contract over its English-letter/symbol input. */
public final class UniqueWindowJudge {
    public int lengthOfLongestSubstring(String s) {
        return UniqueWindows.byLastSeen(s).length();
    }
}
