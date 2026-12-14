package atlas.atdecode;

import java.util.ArrayDeque;
import java.util.Deque;

/** 591: whether a snippet of tags and CDATA is a single valid closed tag. */
public final class Q591 {
    private Q591() {
    }

    public static boolean isValid(String code) {
        if (code.isEmpty() || code.charAt(0) != '<') {
            return false;
        }
        Deque<String> names = new ArrayDeque<>();
        Deque<Boolean> filled = new ArrayDeque<>();
        int i = 0;
        int n = code.length();
        while (i < n) {
            if (i > 0 && names.isEmpty()) {
                return false;
            }
            if (code.startsWith("<![CDATA[", i)) {
                int end = code.indexOf("]]>", i + 9);
                if (end < 0) {
                    return false;
                }
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                i = end + 3;
            } else if (code.startsWith("</", i)) {
                int end = code.indexOf('>', i + 2);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 2, end);
                if (names.isEmpty() || !names.peek().equals(name) || !filled.peek()) {
                    return false;
                }
                names.pop();
                filled.pop();
                i = end + 1;
            } else if (code.charAt(i) == '<') {
                int end = code.indexOf('>', i + 1);
                if (end < 0) {
                    return false;
                }
                String name = code.substring(i + 1, end);
                if (name.isEmpty() || name.length() > 9) {
                    return false;
                }
                for (int k = 0; k < name.length(); k++) {
                    char c = name.charAt(k);
                    if (c < 'A' || c > 'Z') {
                        return false;
                    }
                }
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                names.push(name);
                filled.push(false);
                i = end + 1;
            } else {
                if (!filled.isEmpty()) {
                    filled.pop();
                    filled.push(true);
                }
                i++;
            }
        }
        return names.isEmpty();
    }
}
