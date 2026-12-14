package atlas.mcolour;

/**
 * Construct the Lexicographically Largest Valid Sequence (LeetCode 1718): fill the positions from the left,
 * try the numbers from the largest down, and keep a number only when the position and the position that far
 * to its right are both free. The rule reads the two positions the number occupies and nothing else.
 */
public final class DistanceSequence {
    private DistanceSequence() { }

    public static int[] constructDistancedSequence(int n) {
        int[] answer = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];
        return fill(answer, used, 0, n) ? answer : new int[0];
    }

    private static boolean fill(int[] answer, boolean[] used, int at, int n) {
        while (at < answer.length && answer[at] != 0) {
            at++;
        }
        if (at == answer.length) {
            return true;
        }
        for (int value = n; value >= 1; value--) {
            if (used[value]) {
                continue;
            }
            int far = at + value;
            if (value > 1 && (far >= answer.length || answer[far] != 0)) {
                continue;
            }
            answer[at] = value;
            if (value > 1) {
                answer[far] = value;
            }
            used[value] = true;
            if (fill(answer, used, at + 1, n)) {
                return true;
            }
            used[value] = false;
            answer[at] = 0;
            if (value > 1) {
                answer[far] = 0;
            }
        }
        return false;
    }
}
