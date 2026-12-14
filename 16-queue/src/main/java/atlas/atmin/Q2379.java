package atlas.atmin;

/** 2379. Minimum Recolors to Get K Consecutive Black Blocks: the fewest white blocks in any window of k. */
public final class Q2379 {
    public int minimumRecolors(String blocks, int k) {
        int white = 0;
        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                white++;
            }
        }
        int best = white;
        for (int start = k; start < blocks.length(); start++) {
            if (blocks.charAt(start - k) == 'W') {
                white--;
            }
            if (blocks.charAt(start) == 'W') {
                white++;
            }
            best = Math.min(best, white);
        }
        return best;
    }
}
