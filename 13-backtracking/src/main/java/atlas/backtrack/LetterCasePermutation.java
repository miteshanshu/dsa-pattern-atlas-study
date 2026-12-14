package atlas.backtrack;

import java.util.ArrayList;
import java.util.List;

/** Problem 784: every string that the letters of a text can make when each letter is lowercase or uppercase. Each letter is a pick or not pick choice between its two forms, and a digit has one branch. */
public final class LetterCasePermutation {
    private LetterCasePermutation() { }

    /** The longest text accepted by the official constraints. */
    public static final int LIMIT = 12;

    public static List<String> permute(String s) {
        if (s == null || s.isEmpty() || s.length() > LIMIT) throw new IllegalArgumentException("need 1 to 12 characters");
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!(ch >= 'a' && ch <= 'z') && !(ch >= 'A' && ch <= 'Z') && !(ch >= '0' && ch <= '9')) {
                throw new IllegalArgumentException("only letters and digits");
            }
        }
        List<String> out = new ArrayList<>();
        walk(s, 0, new char[s.length()], out);
        return out;
    }

    private static void walk(String s, int i, char[] current, List<String> out) {
        if (i == s.length()) {
            out.add(new String(current));
            return;
        }
        char ch = s.charAt(i);
        if (ch >= 'a' && ch <= 'z') {
            current[i] = ch;
            walk(s, i + 1, current, out);
            current[i] = (char) (ch - 'a' + 'A');
            walk(s, i + 1, current, out);
        } else if (ch >= 'A' && ch <= 'Z') {
            current[i] = ch;
            walk(s, i + 1, current, out);
            current[i] = (char) (ch - 'A' + 'a');
            walk(s, i + 1, current, out);
        } else {
            current[i] = ch;
            walk(s, i + 1, current, out);
        }
    }
}
