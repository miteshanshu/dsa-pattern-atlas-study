package atlas.strings;

public final class ReplacementWindowJudge {
    public int characterReplacement(String s, int k) {
        return ReplacementWindows.historicalLength(s, k);
    }
}
