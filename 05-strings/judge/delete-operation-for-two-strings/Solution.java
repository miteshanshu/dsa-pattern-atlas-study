class Solution {
    public int minDistance(String word1, String word2) {
        return word1.length() + word2.length() - 2 * longestCommonSubsequence(word1, word2);
    }

    private int longestCommonSubsequence(String text1, String text2) {
        if (text2.length() > text1.length()) {
            String swap = text1; text1 = text2; text2 = swap;
        }
        int[] dp = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= text2.length(); j++) {
                int above = dp[j];
                dp[j] = text1.charAt(i - 1) == text2.charAt(j - 1)
                    ? diagonal + 1 : Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[text2.length()];
    }
}
