package atlas.window.practice;

public final class CountAnagramsGfg {
    int search(String pat, String txt) {
        int width = pat.length();
        int[] delta = new int[26];
        for (int i = 0; i < width; i++) delta[pat.charAt(i) - 'a']++;
        int answer = 0;
        for (int right = 0; right < txt.length(); right++) {
            delta[txt.charAt(right) - 'a']--;
            if (right >= width) delta[txt.charAt(right - width) - 'a']++;
            if (right >= width - 1) {
                boolean equal = true;
                for (int bin : delta) if (bin != 0) { equal = false; break; }
                if (equal) answer++;
            }
        }
        return answer;
    }
}
