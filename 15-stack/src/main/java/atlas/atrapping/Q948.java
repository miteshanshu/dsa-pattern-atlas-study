package atlas.atrapping;

import java.util.Arrays;

/**
 * 948. Bag of Tokens.
 *
 * <p>The cheapest token is the one to spend face up and the dearest is the one to turn face down, so after sorting the
 * two ends are the only two moves worth making and the pointers walk toward each other.
 */
public final class Q948 {
    private Q948() {
    }

    public static int bagOfTokensScore(int[] tokens, int power) {
        Arrays.sort(tokens);
        int left = 0;
        int right = tokens.length - 1;
        int score = 0;
        int best = 0;
        while (left <= right) {
            if (power >= tokens[left]) {
                power -= tokens[left];
                left++;
                score++;
                best = Math.max(best, score);
            } else if (score > 0) {
                power += tokens[right];
                right--;
                score--;
            } else {
                break;
            }
        }
        return best;
    }
}
