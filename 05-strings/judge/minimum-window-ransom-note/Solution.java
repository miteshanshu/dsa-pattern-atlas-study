import java.util.HashMap;
import java.util.Map;

class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < magazine.length(); i++) counts.merge(magazine.charAt(i), 1, Integer::sum);
        for (int i = 0; i < ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            int remaining = counts.getOrDefault(c, 0);
            if (remaining == 0) return false;
            counts.put(c, remaining - 1);
        }
        return true;
    }
}
