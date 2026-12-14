package atlas.window.practice;

public final class Permutation567 {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) return false;
        int[] remaining = new int[26];
        for (int i = 0; i < width; i++) remaining[s1.charAt(i) - 'a']++;
        int missing = width;
        for (int right = 0; right < s2.length(); right++) {
            int incoming = s2.charAt(right) - 'a';
            if (remaining[incoming] > 0) missing--;
            remaining[incoming]--;
            if (right >= width) {
                int outgoing = s2.charAt(right - width) - 'a';
                remaining[outgoing]++;
                if (remaining[outgoing] > 0) missing++;
            }
            if (right >= width - 1 && missing == 0) return true;
        }
        return false;
    }
}
