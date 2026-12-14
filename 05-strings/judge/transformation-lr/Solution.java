class Solution {
    public boolean canTransform(String start, String result) {
        if (start == null || result == null) throw new NullPointerException();
        int n = start.length();
        if (n < 1 || n > 10000 || result.length() != n) throw new IllegalArgumentException();
        for (String s : new String[]{start, result}) for (int k = 0; k < n; k++)
            if ("LRX".indexOf(s.charAt(k)) < 0) throw new IllegalArgumentException();
        int i = 0, j = 0;
        while (true) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && result.charAt(j) == 'X') j++;
            if (i == n || j == n) return i == n && j == n;
            char c = start.charAt(i);
            if (c != result.charAt(j) || (c == 'L' && i < j) || (c == 'R' && i > j)) return false;
            i++;
            j++;
        }
    }
}
