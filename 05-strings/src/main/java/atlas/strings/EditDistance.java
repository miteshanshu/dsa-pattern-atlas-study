package atlas.strings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Unit-cost Levenshtein distance over lowercase ASCII, lengths 0..500. */
public final class EditDistance {
    private EditDistance() { }

    public enum Kind { KEEP, INSERT, DELETE, REPLACE }

    /** Empty side is represented by an empty string, never a sentinel character. */
    public record Step(Kind kind, String before, String after) {
        public Step {
            Objects.requireNonNull(kind, "kind");
            Objects.requireNonNull(before, "before");
            Objects.requireNonNull(after, "after");
            boolean valid = switch (kind) {
                case KEEP -> before.length() == 1 && before.equals(after);
                case INSERT -> before.isEmpty() && after.length() == 1;
                case DELETE -> before.length() == 1 && after.isEmpty();
                case REPLACE -> before.length() == 1 && after.length() == 1
                        && !before.equals(after);
            };
            if (!valid) throw new IllegalArgumentException("invalid alignment step");
        }
    }

    public record Alignment(int distance, List<Step> steps) {
        public Alignment {
            steps = List.copyOf(steps);
            if (distance < 0 || steps.stream().filter(s -> s.kind() != Kind.KEEP).count() != distance)
                throw new IllegalArgumentException("cost differs from non-keep steps");
        }
    }

    private static void validate(String s) {
        Objects.requireNonNull(s, "string");
        if (s.length() > 500) throw new IllegalArgumentException("length exceeds 500");
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z')
                throw new IllegalArgumentException("expected lowercase ASCII");
    }

    public static int distanceBrute(String source, String target) {
        validate(source); validate(target);
        if (source.length() + target.length() > 12)
            throw new IllegalArgumentException("brute total length exceeds 12");
        return search(source, target, source.length(), target.length());
    }

    private static int search(String a, String b, int i, int j) {
        if (i == 0) return j;
        if (j == 0) return i;
        if (a.charAt(i - 1) == b.charAt(j - 1)) return search(a, b, i - 1, j - 1);
        return 1 + Math.min(search(a, b, i - 1, j - 1),
                Math.min(search(a, b, i - 1, j), search(a, b, i, j - 1)));
    }

    private static int[][] table(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
        return dp;
    }

    public static int distanceTable(String source, String target) {
        validate(source); validate(target);
        return table(source, target)[source.length()][target.length()];
    }

    public static int distanceRolling(String source, String target) {
        validate(source); validate(target);
        // Distance is symmetric. Put the shorter input along the allocated row.
        String a = source, b = target;
        if (a.length() < b.length()) { a = target; b = source; }
        int[] row = new int[b.length() + 1];
        for (int j = 0; j < row.length; j++) row[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            int diagonal = row[0];
            row[0] = i;
            for (int j = 1; j <= b.length(); j++) {
                int above = row[j];
                row[j] = a.charAt(i - 1) == b.charAt(j - 1) ? diagonal
                        : 1 + Math.min(diagonal, Math.min(above, row[j - 1]));
                diagonal = above;
            }
        }
        return row[b.length()];
    }

    /** One minimum alignment. Ties prefer replacement, then deletion, then insertion. */
    public static Alignment align(String source, String target) {
        validate(source); validate(target);
        int[][] dp = table(source, target);
        List<Step> reversed = new ArrayList<>();
        int i = source.length(), j = target.length();
        while (i > 0 || j > 0) {
            if (i > 0 && j > 0 && source.charAt(i - 1) == target.charAt(j - 1)) {
                reversed.add(new Step(Kind.KEEP, source.substring(i - 1, i), target.substring(j - 1, j)));
                i--; j--;
            } else if (i > 0 && j > 0 && dp[i][j] == 1 + dp[i - 1][j - 1]) {
                reversed.add(new Step(Kind.REPLACE, source.substring(i - 1, i), target.substring(j - 1, j)));
                i--; j--;
            } else if (i > 0 && dp[i][j] == 1 + dp[i - 1][j]) {
                reversed.add(new Step(Kind.DELETE, source.substring(i - 1, i), "")); i--;
            } else {
                reversed.add(new Step(Kind.INSERT, "", target.substring(j - 1, j))); j--;
            }
        }
        Collections.reverse(reversed);
        return new Alignment(dp[source.length()][target.length()], reversed);
    }
}
