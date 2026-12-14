class Solution {
    public int minDistance(String word1, String word2) {
        for (String s : new String[]{word1, word2}) {
            if (s == null) throw new NullPointerException();
            if (s.isEmpty() || s.length() > 500) throw new IllegalArgumentException();
            for (int k = 0; k < s.length(); k++) if (s.charAt(k) < 'a' || s.charAt(k) > 'z')
                throw new IllegalArgumentException();
        }
        if (word1.length() < word2.length()) {
            String temp = word1; word1 = word2; word2 = temp;
        }
        int[] dp = new int[word2.length() + 1];
        for (int j = 0; j < dp.length; j++) dp[j] = j;
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = dp[0]; dp[0] = i;
            for (int j = 1; j <= word2.length(); j++) {
                int above = dp[j];
                dp[j] = word1.charAt(i - 1) == word2.charAt(j - 1) ? diagonal
                        : 1 + Math.min(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[word2.length()];
    }
}
