package atlas.strings;

import java.util.Objects;

/** Checked adapters for the published 443 and 1446 input bounds. */
public final class CompressionJudge {
    private CompressionJudge() { }

    public static int compress(char[] chars) {
        Objects.requireNonNull(chars, "chars");
        if (chars.length < 1 || chars.length > 2000)
            throw new IllegalArgumentException("443 length must be 1 through 2000");
        // The core operates on any code unit; no narrower symbol alphabet is invented.
        return RunLengthCompression.inPlace(chars);
    }

    public static int maxPower(String s) {
        Objects.requireNonNull(s, "s");
        if (s.length() < 1 || s.length() > 500)
            throw new IllegalArgumentException("1446 length must be 1 through 500");
        for (int i = 0; i < s.length(); i++)
            if (s.charAt(i) < 'a' || s.charAt(i) > 'z')
                throw new IllegalArgumentException("1446 expects lowercase English letters");
        return RunLengthCompression.longestRun(s);
    }
}
