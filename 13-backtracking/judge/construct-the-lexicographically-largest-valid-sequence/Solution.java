class Solution {
    public int[] constructDistancedSequence(int n) {
        int[] answer = new int[2 * n - 1];
        boolean[] used = new boolean[n + 1];
        fill(answer, used, n, 0);
        return answer;
    }

    private boolean fill(int[] answer, boolean[] used, int n, int at) {
        if (at == answer.length) {
            return true;
        }
        if (answer[at] != 0) {
            return fill(answer, used, n, at + 1);
        }
        for (int value = n; value >= 1; value--) {
            if (used[value]) {
                continue;
            }
            if (value == 1) {
                answer[at] = 1;
                used[1] = true;
                if (fill(answer, used, n, at + 1)) {
                    return true;
                }
                used[1] = false;
                answer[at] = 0;
                continue;
            }
            int partner = at + value;
            if (partner < answer.length && answer[partner] == 0) {
                answer[at] = value;
                answer[partner] = value;
                used[value] = true;
                if (fill(answer, used, n, at + 1)) {
                    return true;
                }
                used[value] = false;
                answer[partner] = 0;
                answer[at] = 0;
            }
        }
        return false;
    }
}
