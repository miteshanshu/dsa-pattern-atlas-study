package atlas.window.adapters;

public final class PermutationExistence567 {
    public boolean checkInclusion(String s1, String s2) {
        int width = s1.length();
        if (width > s2.length()) return false;
        int[] target = new int[26];
        int[] window = new int[26];
        for (int i = 0; i < width; i++) target[s1.charAt(i) - 'a']++;
        for (int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;
            if (right >= width) window[s2.charAt(right - width) - 'a']--;
            if (right >= width - 1 && java.util.Arrays.equals(target, window)) return true;
        }
        return false;
    }
}
