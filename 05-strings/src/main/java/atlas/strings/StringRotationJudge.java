package atlas.strings;

import java.util.Objects;

/** Exact official alphabet/length checks; wider library domains stay separate. */
public final class StringRotationJudge {
    private StringRotationJudge() { }
    private static void lowercase(String value, int limit) {
        Objects.requireNonNull(value, "value");
        if (value.isEmpty() || value.length() > limit)
            throw new IllegalArgumentException("unsupported official length");
        for (int i = 0; i < value.length(); i++)
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z')
                throw new IllegalArgumentException("lowercase English only");
    }
    public static boolean rotateString(String source, String goal) {
        lowercase(source, 100);
        lowercase(goal, 100);
        return StringRotations.byVirtualSearch(source, goal);
    }
    public static boolean repeatedSubstringPattern(String source) {
        lowercase(source, 10000);
        return StringRotations.repeatedBlock(source);
    }
}
