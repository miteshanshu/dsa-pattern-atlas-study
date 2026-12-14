package atlas.sorting.adapters.capitalfrontier;

public class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        java.util.Objects.requireNonNull(profits); java.util.Objects.requireNonNull(capital);
        if (k < 0 || w < 0 || profits.length != capital.length)
            throw new IllegalArgumentException("invalid project input");
        int n = profits.length; int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            if (profits[i] < 0 || capital[i] < 0) throw new IllegalArgumentException("nonnegative values required");
            projects[i][0] = capital[i]; projects[i][1] = profits[i];
        }
        java.util.Arrays.sort(projects, java.util.Comparator.comparingInt(p -> p[0]));
        java.util.PriorityQueue<Integer> ready = new java.util.PriorityQueue<>(java.util.Comparator.reverseOrder());
        long money = w; int next = 0;
        for (int picked = 0; picked < k; picked++) {
            while (next < n && projects[next][0] <= money) ready.offer(projects[next++][1]);
            if (ready.isEmpty()) break;
            money += ready.remove();
        }
        return Math.toIntExact(money);
    }
}
