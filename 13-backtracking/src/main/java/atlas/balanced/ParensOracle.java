package atlas.balanced;

import java.util.ArrayList;
import java.util.List;

/**
 * The reference for the bracket walk: every string of two n brackets is written as one bit mask, and a
 * mask is kept when a running count of open brackets never goes negative and ends at zero.
 */
public final class ParensOracle {
    private ParensOracle() { }

    public static List<String> strings(int pairs) {
        int length = 2 * pairs;
        List<String> out = new ArrayList<>();
        for (int mask = 0; mask < (1 << length); mask++) {
            StringBuilder text = new StringBuilder();
            int balance = 0;
            boolean usable = true;
            for (int i = 0; i < length; i++) {
                boolean open = (mask & (1 << i)) != 0;
                text.append(open ? '(' : ')');
                balance += open ? 1 : -1;
                if (balance < 0) {
                    usable = false;
                    break;
                }
            }
            if (usable && balance == 0) {
                out.add(text.toString());
            }
        }
        return out;
    }

    public static int count(int pairs) {
        return strings(pairs).size();
    }
}
