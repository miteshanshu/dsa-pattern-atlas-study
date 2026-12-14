package atlas.atfreq;

/** The same answer written by recounting the whole stream each time, used only to check the line. */
public final class FirstUniqueOracle {
    private final StringBuilder history = new StringBuilder();

    public char feed(char value) {
        history.append(value);
        int[] counts = new int[26];
        for (int i = 0; i < history.length(); i++) {
            counts[history.charAt(i) - 'a']++;
        }
        for (int i = 0; i < history.length(); i++) {
            char seen = history.charAt(i);
            if (counts[seen - 'a'] == 1) {
                return seen;
            }
        }
        return '#';
    }
}
