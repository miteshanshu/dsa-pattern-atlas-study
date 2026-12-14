package atlas.hashing;

import java.util.ArrayList;
import java.util.List;
public final class Pattern890 {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> answer = new ArrayList<>();
        for (String word : words) if (matches(word, pattern)) answer.add(word);
        return answer;
    }
    private boolean matches(String word, String pattern) {
        int[] wordLast = new int[26], patternLast = new int[26];
        for (int i = 0; i < word.length(); i++) {
            int a = word.charAt(i) - 'a', b = pattern.charAt(i) - 'a';
            if (wordLast[a] != patternLast[b]) return false;
            wordLast[a] = i + 1;
            patternLast[b] = i + 1;
        }
        return true;
    }
}
