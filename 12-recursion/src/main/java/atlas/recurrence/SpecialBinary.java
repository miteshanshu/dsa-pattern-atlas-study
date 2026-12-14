package atlas.recurrence;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Standalone solution: a special string splits into primitive parts, each of the form 1, a special string and 0. A call makes the inside of each part as large as possible, wraps it again, sorts the parts from largest to smallest and joins them. */
public final class SpecialBinary {
    public String makeLargestSpecial(String s) {
        List<String> parts = new ArrayList<>();
        int balance = 0, start = 0;
        for (int i = 0; i < s.length(); i++) {
            balance += s.charAt(i) == '1' ? 1 : -1;
            if (balance == 0) {
                parts.add("1" + makeLargestSpecial(s.substring(start + 1, i)) + "0");
                start = i + 1;
            }
        }
        Collections.sort(parts, Collections.reverseOrder());
        return String.join("", parts);
    }
}
