package atlas.atprefixeval;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 1807. Evaluate the Bracket Pairs of a String.
 *
 * <p>One left to right pass keeps a buffer: a key is collected between its
 * brackets and replaced by its value, or by a question mark when the key is
 * unknown. It is the mirror image of this row's pass, which reads from the right
 * and never needs a key.
 */
public final class Q1807 {
    private Q1807() {}

    public static String evaluate(String s, List<List<String>> knowledge) {
        Map<String, String> values = new HashMap<>();
        for (List<String> pair : knowledge) {
            values.put(pair.get(0), pair.get(1));
        }
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '(') {
                int close = s.indexOf(')', i);
                String key = s.substring(i + 1, close);
                out.append(values.getOrDefault(key, "?"));
                i = close + 1;
            } else {
                out.append(c);
                i++;
            }
        }
        return out.toString();
    }
}
