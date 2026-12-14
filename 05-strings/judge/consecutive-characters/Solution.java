class Solution {
    public int maxPower(String s) {
        int longest = 0;
        int current = 0;
        for (int i = 0; i < s.length(); i++) {
            current = i > 0 && s.charAt(i) == s.charAt(i - 1) ? current + 1 : 1;
            longest = Math.max(longest, current);
        }
        return longest;
    }
}
