package atlas.atdecode;

import java.util.ArrayDeque;
import java.util.Deque;

/** The decode row in two forms: the innermost bracket expanded again and again, and one stack pass. */
public final class DecodeString {
    private DecodeString() {
    }

    /** Expand the innermost bracket, rebuild the string, and start again. */
    public static DecodeResult brute(String s) {
        String cur = s;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        while (true) {
            int close = cur.indexOf(']');
            if (close < 0) {
                break;
            }
            int open = close - 1;
            while (open >= 0 && cur.charAt(open) != '[') {
                open--;
                reads++;
            }
            if (open < 0) {
                break;
            }
            int start = open;
            while (start > 0 && Character.isDigit(cur.charAt(start - 1))) {
                start--;
                reads++;
            }
            reads += close - open;
            int repeat = Integer.parseInt(cur.substring(start, open));
            String inner = cur.substring(open + 1, close);
            StringBuilder expanded = new StringBuilder();
            for (int t = 0; t < repeat; t++) {
                expanded.append(inner);
            }
            cur = cur.substring(0, start) + expanded + cur.substring(close + 1);
            pushes++;
            pops++;
        }
        return new DecodeResult(cur, reads, pushes, pops);
    }

    /** One pass with a stack of counts and a stack of the parts read so far. */
    public static DecodeResult stack(String s) {
        Deque<Integer> counts = new ArrayDeque<>();
        Deque<StringBuilder> parts = new ArrayDeque<>();
        StringBuilder cur = new StringBuilder();
        int repeat = 0;
        int reads = 0;
        int pushes = 0;
        int pops = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            reads++;
            if (c >= '0' && c <= '9') {
                repeat = repeat * 10 + (c - '0');
            } else if (c == '[') {
                counts.push(repeat);
                parts.push(cur);
                cur = new StringBuilder();
                repeat = 0;
                pushes++;
            } else if (c == ']') {
                int times = counts.pop();
                StringBuilder inner = cur;
                StringBuilder outer = parts.pop();
                for (int t = 0; t < times; t++) {
                    outer.append(inner);
                }
                cur = outer;
                pops++;
            } else {
                cur.append(c);
            }
        }
        return new DecodeResult(cur.toString(), reads, pushes, pops);
    }
}
