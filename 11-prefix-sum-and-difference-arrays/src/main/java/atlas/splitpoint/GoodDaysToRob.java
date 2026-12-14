package atlas.splitpoint;

import java.util.ArrayList;
import java.util.List;

/** Standalone solution: a day is good when the run of non-increasing steps ending there and the run of non-decreasing steps starting there are both at least time. */
public final class GoodDaysToRob {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {
        int n = security.length;
        int[] before = new int[n];
        for (int i = 1; i < n; i++) before[i] = security[i - 1] >= security[i] ? before[i - 1] + 1 : 0;
        int[] after = new int[n];
        for (int i = n - 2; i >= 0; i--) after[i] = security[i] <= security[i + 1] ? after[i + 1] + 1 : 0;
        List<Integer> days = new ArrayList<>();
        for (int i = 0; i < n; i++) if (before[i] >= time && after[i] >= time) days.add(i);
        return days;
    }
}
