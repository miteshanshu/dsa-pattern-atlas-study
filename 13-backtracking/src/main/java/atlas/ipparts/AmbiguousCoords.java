package atlas.ipparts;

import java.util.ArrayList;
import java.util.List;

/**
 * Ambiguous Coordinates (LeetCode 816): the text arrives as one bracketed run of digits. The walk splits
 * it into two parts at every position and then places a decimal point inside each part at every
 * position, keeping only the numbers that are written without a leading or trailing zero.
 */
public final class AmbiguousCoords {
    private AmbiguousCoords() { }

    public static List<String> ambiguousCoordinates(String s) {
        if (s == null || s.length() < 4) {
            throw new IllegalArgumentException("the text is at least four characters");
        }
        String digits = s.substring(1, s.length() - 1);
        List<String> out = new ArrayList<>();
        for (int cut = 1; cut < digits.length(); cut++) {
            for (String left : numbers(digits.substring(0, cut))) {
                for (String right : numbers(digits.substring(cut))) {
                    out.add("(" + left + ", " + right + ")");
                }
            }
        }
        return out;
    }

    /** Every way to write one run of digits as a number, with or without a decimal point. */
    private static List<String> numbers(String run) {
        List<String> out = new ArrayList<>();
        if (run.length() == 1) {
            out.add(run);
            return out;
        }
        if (run.charAt(0) != '0') {
            out.add(run);
        }
        for (int point = 1; point < run.length(); point++) {
            String whole = run.substring(0, point);
            String part = run.substring(point);
            if (whole.length() > 1 && whole.charAt(0) == '0') {
                continue;
            }
            if (part.charAt(part.length() - 1) == '0') {
                continue;
            }
            out.add(whole + "." + part);
        }
        return out;
    }
}
