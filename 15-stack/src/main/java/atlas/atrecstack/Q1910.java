package atlas.atrecstack;

/**
 * 1910. Remove All Occurrences of a Substring: keep the letters on a stack and
 * cut the part off whenever it appears at the top, which is the removal the
 * problem repeats until nothing changes.
 */
public final class Q1910 {
    private Q1910() {}

    public static String removeOccurrences(String s, String part) {
        StringBuilder kept = new StringBuilder();
        int need = part.length();
        for (int i = 0; i < s.length(); i++) {
            kept.append(s.charAt(i));
            if (kept.length() >= need && kept.substring(kept.length() - need).equals(part)) {
                kept.setLength(kept.length() - need);
            }
        }
        return kept.toString();
    }
}
