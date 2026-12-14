package atlas.atfreq;

/** 2351. First Letter to Appear Twice: the first letter whose count reaches two. */
public final class Q2351 {
    public char repeatedCharacter(String text) {
        int[] counts = new int[26];
        for (int i = 0; i < text.length(); i++) {
            int slot = text.charAt(i) - 'a';
            counts[slot]++;
            if (counts[slot] == 2) {
                return text.charAt(i);
            }
        }
        throw new IllegalArgumentException("no letter appears twice");
    }
}
