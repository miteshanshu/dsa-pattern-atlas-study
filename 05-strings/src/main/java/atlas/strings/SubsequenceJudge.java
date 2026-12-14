package atlas.strings;

public final class SubsequenceJudge {
    public boolean isSubsequence(String s, String t) {
        return Subsequences.isSubsequence(s, t);
    }

    public int numMatchingSubseq(String s, String[] words) {
        return MatchingSubsequences.countLowercase(s, words);
    }
}
