import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> ambiguousCoordinates(String s) {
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

    private List<String> numbers(String run) {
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
