package atlas.strings;

/** The ordinary judge supplies printable ASCII, so one char is one symbol. */
public final class ReverseStringJudge {
    public void reverseString(char[] s) {
        StringReversal.reverseUnitsInPlace(s);
    }
}
