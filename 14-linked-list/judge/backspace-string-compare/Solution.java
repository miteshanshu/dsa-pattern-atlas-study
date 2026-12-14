class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;
        while (true) {
            i = next(s, i);
            j = next(t, j);
            if (i < 0 || j < 0) {
                return i < 0 && j < 0;
            }
            if (s.charAt(i) != t.charAt(j)) {
                return false;
            }
            i--;
            j--;
        }
    }

    private int next(String text, int at) {
        int skips = 0;
        while (at >= 0) {
            if (text.charAt(at) == '#') {
                skips++;
            } else if (skips > 0) {
                skips--;
            } else {
                return at;
            }
            at--;
        }
        return -1;
    }
}
