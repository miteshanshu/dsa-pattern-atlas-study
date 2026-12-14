import java.util.ArrayList;
import java.util.List;

/** Exact judge adapter: every letter is a pick or not pick choice between its lowercase and uppercase form, and a digit has one branch. */
class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> out = new ArrayList<>();
        walk(s, 0, new char[s.length()], out);
        return out;
    }

    private void walk(String s, int i, char[] current, List<String> out) {
        if (i == s.length()) {
            out.add(new String(current));
            return;
        }
        char ch = s.charAt(i);
        if (Character.isLetter(ch)) {
            current[i] = Character.toLowerCase(ch);
            walk(s, i + 1, current, out);
            current[i] = Character.toUpperCase(ch);
            walk(s, i + 1, current, out);
        } else {
            current[i] = ch;
            walk(s, i + 1, current, out);
        }
    }
}
