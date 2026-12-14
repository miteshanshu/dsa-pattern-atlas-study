package atlas.palpart;

import java.util.ArrayList;
import java.util.List;

/**
 * The reference for the partition walk: every set of cuts of the text is tried as one bit mask, each
 * piece is checked with a two pointer read, and the masks whose pieces are all palindromes are kept.
 * A text of n letters has n minus one possible cuts, so the reference is kept to short texts.
 */
public final class PalindromeOracle {
    private PalindromeOracle() { }

    public static List<List<String>> partitions(String text) {
        if (text.length() > 14) {
            throw new IllegalArgumentException("the mask reference is kept to fourteen letters");
        }
        List<List<String>> out = new ArrayList<>();
        int cuts = text.length() - 1;
        for (int mask = 0; mask < (1 << cuts); mask++) {
            List<String> pieces = new ArrayList<>();
            int start = 0;
            for (int position = 0; position < cuts; position++) {
                if ((mask & (1 << position)) != 0) {
                    pieces.add(text.substring(start, position + 1));
                    start = position + 1;
                }
            }
            pieces.add(text.substring(start));
            boolean all = true;
            for (String piece : pieces) {
                if (!reads(piece)) {
                    all = false;
                    break;
                }
            }
            if (all) {
                out.add(pieces);
            }
        }
        return out;
    }

    public static int count(String text) {
        return partitions(text).size();
    }

    public static int minCuts(String text) {
        int best = Integer.MAX_VALUE;
        for (List<String> pieces : partitions(text)) {
            best = Math.min(best, pieces.size() - 1);
        }
        return best;
    }

    private static boolean reads(String piece) {
        for (int i = 0; i < piece.length() / 2; i++) {
            if (piece.charAt(i) != piece.charAt(piece.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
