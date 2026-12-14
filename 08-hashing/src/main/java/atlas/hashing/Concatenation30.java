package atlas.hashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class Concatenation30 {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> answer = new ArrayList<>();
        int width = words[0].length(), count = words.length;
        if ((long) width * count > s.length()) return answer;
        Map<String, Integer> required = new HashMap<>();
        for (String word : words) required.merge(word, 1, Integer::sum);
        for (int offset = 0; offset < width; offset++) {
            Map<String, Integer> live = new HashMap<>();
            int left = offset, held = 0;
            for (int right = offset; right + width <= s.length(); right += width) {
                String token = s.substring(right, right + width);
                Integer cap = required.get(token);
                if (cap == null) {
                    live = new HashMap<>(); held = 0; left = right + width;
                    continue;
                }
                live.merge(token, 1, Integer::sum); held++;
                while (live.get(token) > cap) {
                    String gone = s.substring(left, left + width);
                    int remaining = live.get(gone) - 1;
                    if (remaining == 0) live.remove(gone); else live.put(gone, remaining);
                    left += width; held--;
                }
                if (held == count) answer.add(left);
            }
        }
        return answer;
    }
}
