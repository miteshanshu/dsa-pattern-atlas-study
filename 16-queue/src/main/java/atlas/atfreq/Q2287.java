package atlas.atfreq;

/** 2287. Rearrange Characters to Make Target String: how many copies the scarcest needed letter allows. */
public final class Q2287 {
    public int rearrangeCharacters(String source, String target) {
        int[] have = new int[26];
        int[] need = new int[26];
        for (int i = 0; i < source.length(); i++) {
            have[source.charAt(i) - 'a']++;
        }
        for (int i = 0; i < target.length(); i++) {
            need[target.charAt(i) - 'a']++;
        }
        int best = Integer.MAX_VALUE;
        for (int slot = 0; slot < 26; slot++) {
            if (need[slot] == 0) {
                continue;
            }
            best = Math.min(best, have[slot] / need[slot]);
        }
        return best;
    }
}
