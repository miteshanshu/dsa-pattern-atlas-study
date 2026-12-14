package atlas.reversal;

/** Standalone solution: a call reads letters until it meets a closing bracket, and each opening bracket starts a call whose result is reversed before it is appended, so the innermost pair is reversed first. */
public final class ReverseParentheses {
    public String reverseParentheses(String s) {
        return read(s, new int[] {0});
    }

    private String read(String s, int[] pos) {
        StringBuilder out = new StringBuilder();
        while (pos[0] < s.length()) {
            char c = s.charAt(pos[0]++);
            if (c == '(') out.append(new StringBuilder(read(s, pos)).reverse());
            else if (c == ')') return out.toString();
            else out.append(c);
        }
        return out.toString();
    }
}
