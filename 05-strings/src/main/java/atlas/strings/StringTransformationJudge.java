package atlas.strings;

import java.util.Objects;

/** Keeps the official nonempty input contracts apart from the wider library. */
public final class StringTransformationJudge {
    public boolean canTransform(String start, String result) {
        Objects.requireNonNull(start, "start");
        Objects.requireNonNull(result, "result");
        if (start.isEmpty() || start.length() != result.length())
            throw new IllegalArgumentException("equal nonempty lengths required");
        return StringTransformation.canMoveLR(start, result);
    }

    public int minDistance(String word1, String word2) {
        lowercaseWord(word1);
        lowercaseWord(word2);
        return StringTransformation.minimumDeletionsRolling(word1, word2);
    }

    private static void lowercaseWord(String value) {
        Objects.requireNonNull(value, "word");
        if (value.isEmpty() || value.length() > 500)
            throw new IllegalArgumentException("length must be 1..500");
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) < 'a' || value.charAt(i) > 'z')
                throw new IllegalArgumentException("lowercase English letters required");
        }
    }
}
