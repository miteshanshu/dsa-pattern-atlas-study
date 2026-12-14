class Solution {
    public int characterReplacement(String text, int budget) {
        int[] counts = new int[26];
        int left = 0, high = 0, best = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right - left + 1 - high > budget) {
                counts[text.charAt(left++) - 'A']--;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

}
