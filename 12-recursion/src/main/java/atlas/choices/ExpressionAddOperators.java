package atlas.choices;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a call is at a position in the digits with the text so far, the value so far and the last term that a times sign can still grow. It tries every operand that starts here, from one digit up to the end, skips an operand with a leading zero, and for each tries plus, minus and times. Times replaces the last term with the last term times the operand. The values are long, so no step overflows. */
public final class ExpressionAddOperators {
    public List<String> addOperators(String num, int target) {
        List<String> found = new ArrayList<>();
        walk(num, target, 0, new StringBuilder(), 0L, 0L, found);
        return found;
    }

    private void walk(String num, long target, int pos, StringBuilder text, long value, long last, List<String> found) {
        if (pos == num.length()) {
            if (value == target) found.add(text.toString());
            return;
        }
        int mark = text.length();
        long operand = 0;
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') break;
            operand = operand * 10 + (num.charAt(end) - '0');
            String digits = num.substring(pos, end + 1);
            if (pos == 0) {
                text.append(digits);
                walk(num, target, end + 1, text, operand, operand, found);
                text.setLength(mark);
                continue;
            }
            text.append('+').append(digits);
            walk(num, target, end + 1, text, value + operand, operand, found);
            text.setLength(mark);
            text.append('-').append(digits);
            walk(num, target, end + 1, text, value - operand, -operand, found);
            text.setLength(mark);
            text.append('*').append(digits);
            walk(num, target, end + 1, text, value - last + last * operand, last * operand, found);
            text.setLength(mark);
        }
    }
}
