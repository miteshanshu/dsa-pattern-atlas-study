package atlas.window.judge;

public class Vowels1456 {
    public int maxVowels(String s, int k) {
        int count = 0;
        for (int i = 0; i < k; i++) count += vowel(s.charAt(i));
        int best = count;
        for (int right = k; right < s.length(); right++) {
            count -= vowel(s.charAt(right - k));
            count += vowel(s.charAt(right));
            if (count > best) best = count;
        }
        return best;
    }

    private int vowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ? 1 : 0;
    }
}
