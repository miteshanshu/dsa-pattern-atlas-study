class Solution {
    public int longestPalindrome(String s) {
        int[] counts = new int[128];
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i)]++;
        }
        int total = 0;
        boolean odd = false;
        for (int count : counts) {
            total += count - (count % 2);
            if (count % 2 == 1) {
                odd = true;
            }
        }
        return total + (odd ? 1 : 0);
    }
}
