package atlas.hashing;

import java.util.HashMap;
import java.util.Map;
public final class Isomorphic205 {
    public boolean isIsomorphic(String s, String t) {
        Map<Character, Character> forward = new HashMap<>();
        Map<Character, Character> reverse = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            Character to = forward.get(a), from = reverse.get(b);
            if (to != null && to.charValue() != b) return false;
            if (from != null && from.charValue() != a) return false;
            forward.put(a, b);
            reverse.put(b, a);
        }
        return true;
    }
}
