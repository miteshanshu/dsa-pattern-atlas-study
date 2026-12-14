class Solution {
    public boolean isSubsequence(String s, String t) {
        int matched = 0;
        for (int scanned = 0; scanned < t.length() && matched < s.length(); scanned++) {
            if (s.charAt(matched) == t.charAt(scanned)) matched++;
        }
        return matched == s.length();
    }
}
