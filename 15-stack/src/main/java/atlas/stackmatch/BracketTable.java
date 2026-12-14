package atlas.stackmatch;

/** The three bracket pairs the matcher knows, and the two questions it asks about a character. */
public final class BracketTable {
    private BracketTable() {
    }

    public static boolean isOpener(char c) {
        return c == '(' || c == '[' || c == '{';
    }

    public static boolean isCloser(char c) {
        return c == ')' || c == ']' || c == '}';
    }

    /** The closer that belongs to an opener, or a question mark for a character that is not one. */
    public static char closerFor(char opener) {
        switch (opener) {
            case '(':
                return ')';
            case '[':
                return ']';
            case '{':
                return '}';
            default:
                return '?';
        }
    }

    public static boolean matches(char opener, char closer) {
        return closerFor(opener) == closer;
    }
}
