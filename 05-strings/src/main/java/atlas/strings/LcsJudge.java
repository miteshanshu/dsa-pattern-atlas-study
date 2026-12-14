package atlas.strings;

public final class LcsJudge {
    public int longestCommonSubsequence(String text1, String text2) {
        return LongestCommonSubsequence.length(text1, text2);
    }

    public int minDistance(String word1, String word2) {
        return Math.toIntExact(LongestCommonSubsequence.minimumDeletions(word1, word2));
    }
}
