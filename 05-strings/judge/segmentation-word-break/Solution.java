import java.util.List;

class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        boolean[] reachable = new boolean[s.length() + 1];
        reachable[0] = true;
        for (int start = 0; start < s.length(); start++) {
            if (!reachable[start]) continue;
            for (String word : wordDict)
                if (s.startsWith(word, start)) reachable[start + word.length()] = true;
        }
        return reachable[s.length()];
    }
}
