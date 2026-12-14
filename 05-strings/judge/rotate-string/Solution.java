class Solution {
    public boolean rotateString(String source, String goal) {
        if (source.length() != goal.length()) return false;
        return virtualMatch(source, goal, 0, 2L * source.length() - 1);
    }
    private static int[] prefix(String value) {
        int[] border = new int[value.length()];
        for (int i = 1; i < value.length(); i++) {
            int j = border[i - 1];
            while (j > 0 && value.charAt(i) != value.charAt(j)) j = border[j - 1];
            if (value.charAt(i) == value.charAt(j)) j++;
            border[i] = j;
        }
        return border;
    }
    private static boolean virtualMatch(String source, String pattern, long from, long to) {
        int[] border = prefix(pattern);
        int matched = 0;
        int n = source.length();
        for (long position = from; position < to; position++) {
            char unit = source.charAt((int) (position % n));
            while (matched > 0 && unit != pattern.charAt(matched))
                matched = border[matched - 1];
            if (unit == pattern.charAt(matched)) matched++;
            if (matched == pattern.length()) return true;
        }
        return false;
    }
}
