package atlas.advsearch;

/** LeetCode 2064 Minimized Maximum of Products Distributed to Any Store: the smallest largest store load. */
public final class Q2064 {

    private Q2064() {
    }

    /** The smallest possible maximum number of products in one store when a store takes one product type. */
    public static int minimizedMaximum(int n, int[] quantities) {
        int low = 1;
        int high = 0;
        for (int quantity : quantities) {
            high = Math.max(high, quantity);
        }
        int answer = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (storesNeeded(quantities, mid) <= n) {
                answer = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    /** How many stores are needed when no store may hold more than load products. */
    public static long storesNeeded(int[] quantities, int load) {
        long stores = 0;
        for (int quantity : quantities) {
            stores += (quantity + load - 1) / load;
        }
        return stores;
    }
}
