package atlas.suffix;

/** Standalone solution: count the ones once, then walk the cut and update the zeros on the left and the ones on the right. */
public final class ScoreAfterSplit {
    public int maxScore(String s) {
        int onesRight = 0;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == '1') onesRight++;
        int zerosLeft = 0, best = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            char c = s.charAt(cut - 1);
            if (c == '0') zerosLeft++;
            else onesRight--;
            best = Math.max(best, zerosLeft + onesRight);
        }
        return best;
    }
}
