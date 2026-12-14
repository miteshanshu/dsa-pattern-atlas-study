class Solution {
    public int minDistance(String word1, String word2) {
        int[] row = new int[word2.length() + 1];
        for (int j = 0; j < row.length; j++) row[j] = j;
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = row[0];
            row[0] = i;
            for (int j = 1; j <= word2.length(); j++) {
                int above = row[j];
                row[j] = word1.charAt(i - 1) == word2.charAt(j - 1) ? diagonal
                        : 1 + Math.min(diagonal, Math.min(above, row[j - 1]));
                diagonal = above;
            }
        }
        return row[word2.length()];
    }
}
