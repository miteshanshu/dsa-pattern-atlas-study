package atlas.ipparts;

import java.util.ArrayList;
import java.util.List;

/**
 * The reference for the address walk: every set of three cut positions is tried, each piece is checked
 * with a length rule and a value rule written separately from the walk, and the cuts whose four pieces
 * all pass are kept. A text of n digits has n minus one possible cut positions.
 */
public final class IpOracle {
    private IpOracle() { }

    public static List<String> addresses(String text) {
        List<String> out = new ArrayList<>();
        int n = text.length();
        for (int first = 1; first <= 3 && first < n; first++) {
            for (int second = first + 1; second <= first + 3 && second < n; second++) {
                for (int third = second + 1; third <= second + 3 && third < n; third++) {
                    if (n - third > 3) {
                        continue;
                    }
                    String a = text.substring(0, first);
                    String b = text.substring(first, second);
                    String c = text.substring(second, third);
                    String d = text.substring(third);
                    if (ok(a) && ok(b) && ok(c) && ok(d)) {
                        out.add(a + "." + b + "." + c + "." + d);
                    }
                }
            }
        }
        return out;
    }

    public static int count(String text) {
        return addresses(text).size();
    }

    private static boolean ok(String piece) {
        if (piece.isEmpty() || piece.length() > 3) {
            return false;
        }
        if (piece.length() > 1 && piece.charAt(0) == '0') {
            return false;
        }
        return Integer.parseInt(piece) <= 255;
    }
}
