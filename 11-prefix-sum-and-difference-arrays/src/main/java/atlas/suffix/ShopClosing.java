package atlas.suffix;

/** Standalone solution: the penalty of closing at hour j is the quiet hours before j plus the busy hours from j on. */
public final class ShopClosing {
    public int bestClosingTime(String customers) {
        int n = customers.length();
        int[] busyFrom = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) busyFrom[i] = busyFrom[i + 1] + (customers.charAt(i) == 'Y' ? 1 : 0);
        int quietBefore = 0, bestPenalty = Integer.MAX_VALUE, bestHour = 0;
        for (int hour = 0; hour <= n; hour++) {
            int penalty = quietBefore + busyFrom[hour];
            if (penalty < bestPenalty) {
                bestPenalty = penalty;
                bestHour = hour;
            }
            if (hour < n && customers.charAt(hour) == 'N') quietBefore++;
        }
        return bestHour;
    }
}
