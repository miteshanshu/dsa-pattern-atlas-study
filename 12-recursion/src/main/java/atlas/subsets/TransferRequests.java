package atlas.subsets;

/** Standalone solution: one call looks at one request and either excludes it or includes it, which moves one employee out of a building and into another, and the call undoes that move before it returns. At the end of the requests the included ones are achievable when every building is back at zero net change. The call returns the most included requests, or -1 when none of the choices from there is achievable. */
public final class TransferRequests {
    public int maxRequests(int n, int[][] requests) {
        return Math.max(0, best(requests, new int[n], 0));
    }

    private int best(int[][] requests, int[] net, int index) {
        if (index == requests.length) {
            for (int v : net) if (v != 0) return -1;
            return 0;
        }
        int skip = best(requests, net, index + 1);
        net[requests[index][0]]--;
        net[requests[index][1]]++;
        int take = best(requests, net, index + 1);
        net[requests[index][0]]++;
        net[requests[index][1]]--;
        return Math.max(skip, take < 0 ? -1 : take + 1);
    }
}
