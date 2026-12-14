package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1024. Video Stitching. */
public final class Q1024 {

    private Q1024() {
    }

    /**
     * Returns the fewest clips whose segments cover the whole event, or minus one when they cannot.
     *
     * @param clips the start and the end of every clip
     * @param time the length of the event to cover
     * @return the fewest clips, or minus one
     */
    public static int videoStitching(int[][] clips, int time) {
        int[][] byStart = clips.clone();
        Arrays.sort(byStart, (one, other) -> Integer.compare(one[0], other[0]));
        int covered = 0;
        int used = 0;
        int at = 0;
        while (covered < time) {
            int furthest = covered;
            while (at < byStart.length && byStart[at][0] <= covered) {
                if (byStart[at][1] > furthest) {
                    furthest = byStart[at][1];
                }
                at++;
            }
            if (furthest == covered) {
                return -1;
            }
            covered = furthest;
            used++;
        }
        return used;
    }

    /** Tries every subset of the clips, for small inputs. */
    public static int brute(int[][] clips, int time) {
        int best = -1;
        for (int mask = 0; mask < (1 << clips.length); mask++) {
            boolean covers = true;
            for (int second = 0; second < time && covers; second++) {
                boolean here = false;
                for (int i = 0; i < clips.length; i++) {
                    if ((mask & (1 << i)) != 0 && clips[i][0] <= second && second < clips[i][1]) {
                        here = true;
                        break;
                    }
                }
                covers = here;
            }
            if (covers) {
                int used = Integer.bitCount(mask);
                if (best == -1 || used < best) {
                    best = used;
                }
            }
        }
        return best;
    }
}
