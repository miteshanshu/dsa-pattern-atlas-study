package atlas.atkway;

/** 1705. Maximum Number of Eaten Apples. */
public final class Q1705 {

    private Q1705() {
    }

    /** How many apples one a day can be eaten before the rest rot. */
    public static int eatenApples(int[] apples, int[] days) {
        if (apples == null || days == null) {
            throw new IllegalArgumentException("apples and days must not be null");
        }
        if (apples.length != days.length) {
            throw new IllegalArgumentException("every day grows and rots together");
        }
        for (int i = 0; i < apples.length; i++) {
            if (apples[i] < 0 || days[i] < 0) {
                throw new IllegalArgumentException("apples and days are zero or more");
            }
        }
        int grown = apples.length;
        int[] expiry = new int[grown + 1];
        int[] count = new int[grown + 1];
        int size = 0;
        int eaten = 0;
        int day = 0;
        while (day < grown || size > 0) {
            if (day < grown && apples[day] > 0) {
                expiry[size] = day + days[day];
                count[size] = apples[day];
                siftUp(expiry, count, size);
                size++;
            }
            while (size > 0 && expiry[0] <= day) {
                size--;
                expiry[0] = expiry[size];
                count[0] = count[size];
                siftDown(expiry, count, size, 0);
            }
            if (size > 0) {
                eaten++;
                count[0]--;
                if (count[0] == 0) {
                    size--;
                    expiry[0] = expiry[size];
                    count[0] = count[size];
                    siftDown(expiry, count, size, 0);
                }
            }
            day++;
        }
        return eaten;
    }

    private static void siftUp(int[] expiry, int[] count, int at) {
        while (at > 0) {
            int parent = (at - 1) / 2;
            if (expiry[parent] <= expiry[at]) {
                return;
            }
            swap(expiry, count, at, parent);
            at = parent;
        }
    }

    private static void siftDown(int[] expiry, int[] count, int size, int at) {
        while (true) {
            int left = 2 * at + 1;
            if (left >= size) {
                return;
            }
            int smallest = left;
            int right = left + 1;
            if (right < size && expiry[right] < expiry[left]) {
                smallest = right;
            }
            if (expiry[at] <= expiry[smallest]) {
                return;
            }
            swap(expiry, count, at, smallest);
            at = smallest;
        }
    }

    private static void swap(int[] expiry, int[] count, int left, int right) {
        int heldExpiry = expiry[left];
        expiry[left] = expiry[right];
        expiry[right] = heldExpiry;
        int heldCount = count[left];
        count[left] = count[right];
        count[right] = heldCount;
    }
}
