package atlas.rotatelist;

import java.util.ArrayList;
import java.util.List;

/**
 * Problem 1560. The track is a circle of n sectors and every round walks it in ascending order, so
 * the visits are counted by walking the circle, which is the row's closed chain one step at a time.
 */
public final class VisitedSectors1560 {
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
