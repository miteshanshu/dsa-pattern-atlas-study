package atlas.permgen;

/**
 * DI String Match (LeetCode 942): a string of 'I' and 'D' asks for an arrangement of 0..n where each
 * step goes up or down as written. The two ends of the free range answer every step: an 'I' takes
 * the smallest value that is left, a 'D' takes the largest, and the last value is whatever remains.
 */
public final class DiStringMatch {
    private DiStringMatch() { }

    /** An arrangement of 0..s.length() that follows every step of s. */
    public static int[] diStringMatch(String s) {
        if (s == null) {
            throw new IllegalArgumentException("s must not be null");
        }
        int length = s.length();
        int[] out = new int[length + 1];
        int smallest = 0;
        int largest = length;
        for (int step = 0; step < length; step++) {
            char direction = s.charAt(step);
            if (direction == 'I') {
                out[step] = smallest++;
            } else if (direction == 'D') {
                out[step] = largest--;
            } else {
                throw new IllegalArgumentException("s must hold only I and D");
            }
        }
        out[length] = smallest;
        return out;
    }

    /** True when the arrangement follows every step of s. */
    public static boolean follows(String s, int[] arrangement) {
        if (arrangement.length != s.length() + 1) {
            return false;
        }
        boolean[] seen = new boolean[arrangement.length];
        for (int value : arrangement) {
            if (value < 0 || value >= arrangement.length || seen[value]) {
                return false;
            }
            seen[value] = true;
        }
        for (int step = 0; step < s.length(); step++) {
            boolean up = arrangement[step] < arrangement[step + 1];
            if (up != (s.charAt(step) == 'I')) {
                return false;
            }
        }
        return true;
    }
}
