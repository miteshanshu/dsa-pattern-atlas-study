package atlas.subarraysum;

import java.util.HashMap;
import java.util.Map;

/** Standalone solution: the latest index of each prefix, and the shortest target window found within each prefix length. */
public final class TwoTargetWindows {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length, none = Integer.MAX_VALUE;
        int[] best = new int[n + 1];
        best[0] = none;
        Map<Long, Integer> last = new HashMap<>();
        last.put(0L, 0);
        long prefix = 0;
        int answer = none;
        for (int i = 1; i <= n; i++) {
            prefix += arr[i - 1];
            best[i] = best[i - 1];
            Integer j = last.get(prefix - target);
            if (j != null) {
                int length = i - j;
                best[i] = Math.min(best[i], length);
                if (best[j] != none) answer = Math.min(answer, best[j] + length);
            }
            last.put(prefix, i);
        }
        return answer == none ? -1 : answer;
    }
}
