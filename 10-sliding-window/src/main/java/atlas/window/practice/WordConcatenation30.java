package atlas.window.practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WordConcatenation30 {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer = new ArrayList<>();
        int tokenWidth = words[0].length();
        int tokenCount = words.length;
        long totalWidth = (long) tokenWidth * tokenCount;
        if (totalWidth > s.length()) return answer;
        Map<String, Integer> ids = new HashMap<>();
        for (String word : words) {
            if (!ids.containsKey(word)) ids.put(word, ids.size());
        }
        int[] needed = new int[ids.size()];
        for (String word : words) needed[ids.get(word)]++;
        for (int offset = 0; offset < tokenWidth; offset++) {
            int[] delta = needed.clone();
            int nonzero = delta.length;
            int unknown = 0;
            int tokens = 0;
            int left = offset;
            for (int right = offset; right <= s.length() - tokenWidth; right += tokenWidth) {
                Integer incoming = ids.get(s.substring(right, right + tokenWidth));
                if (incoming == null) unknown++;
                else nonzero = adjust(delta, incoming, -1, nonzero);
                tokens++;
                if (tokens > tokenCount) {
                    Integer outgoing = ids.get(s.substring(left, left + tokenWidth));
                    if (outgoing == null) unknown--;
                    else nonzero = adjust(delta, outgoing, 1, nonzero);
                    left += tokenWidth;
                    tokens--;
                }
                if (tokens == tokenCount && unknown == 0 && nonzero == 0) answer.add(left);
            }
        }
        return answer;
    }

    private static int adjust(int[] delta, int id, int amount, int nonzero) {
        if (delta[id] != 0) nonzero--;
        delta[id] += amount;
        if (delta[id] != 0) nonzero++;
        return nonzero;
    }
}
