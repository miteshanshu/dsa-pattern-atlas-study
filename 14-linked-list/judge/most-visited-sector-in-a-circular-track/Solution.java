import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> mostVisited(int n, int[] rounds) {
        int[] visits = new int[n + 1];
        visits[rounds[0]]++;
        for (int i = 1; i < rounds.length; i++) {
            int sector = rounds[i - 1];
            while (sector != rounds[i]) {
                sector = sector % n + 1;
                visits[sector]++;
            }
        }
        int best = 0;
        for (int sector = 1; sector <= n; sector++) {
            best = Math.max(best, visits[sector]);
        }
        List<Integer> answer = new ArrayList<>();
        for (int sector = 1; sector <= n; sector++) {
            if (visits[sector] == best) {
                answer.add(sector);
            }
        }
        return answer;
    }
}
