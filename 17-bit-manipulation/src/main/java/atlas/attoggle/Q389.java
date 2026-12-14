package atlas.attoggle;

/** 389. Find the Difference. */
public final class Q389 {

    private Q389() {
    }

    /** The one letter the longer string carries, found by XOR-ing every character of both. */
    public static char findTheDifference(String s, String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("both strings are required");
        }
        if (t.length() != s.length() + 1) {
            throw new IllegalArgumentException("the second string carries exactly one more letter");
        }
        int seen = 0;
        for (int index = 0; index < s.length(); index++) {
            seen ^= s.charAt(index);
        }
        for (int index = 0; index < t.length(); index++) {
            seen ^= t.charAt(index);
        }
        return (char) seen;
    }
}
