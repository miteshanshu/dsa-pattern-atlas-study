import java.util.Arrays;

/** Problem 1986, standalone: bucket assignment over open sessions, largest task first, with a best-so-far cut. */
public final class SessionPacking {
    private int best;

    public int minSessions(int[] tasks, int sessionTime) {
        int[] sorted = tasks.clone();
        Arrays.sort(sorted);
        for (int i = 0, j = sorted.length - 1; i < j; i++, j--) {
            int swap = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = swap;
        }
        best = sorted.length;
        search(sorted, 0, new int[sorted.length], 0, sessionTime);
        return best;
    }

    private void search(int[] tasks, int index, int[] sessions, int used, int limit) {
        if (index == tasks.length) {
            if (used < best) {
                best = used;
            }
            return;
        }
        if (used >= best) {
            return;
        }
        int value = tasks[index];
        int tried = -1;
        for (int s = 0; s < used; s++) {
            if (sessions[s] == tried) {
                continue;
            }
            tried = sessions[s];
            if (sessions[s] + value > limit) {
                continue;
            }
            sessions[s] += value;
            search(tasks, index + 1, sessions, used, limit);
            sessions[s] -= value;
            if (sessions[s] == 0) {
                break;
            }
        }
        sessions[used] = value;
        search(tasks, index + 1, sessions, used + 1, limit);
        sessions[used] = 0;
    }
}
