import java.util.List;

/** Exact current Java function. The official harness supplies an ArrayList. */
class Result {
    public static void countSwaps(List<Integer> a) {
        long swaps = 0;
        int n = a.size();
        // Keep the task's n complete passes, rather than silently changing its loop.
        for (int pass = 0; pass < n; pass++) {
            for (int j = 0; j < n - 1; j++) {
                int left = a.get(j), right = a.get(j + 1);
                if (left > right) {
                    a.set(j, right);
                    a.set(j + 1, left);
                    swaps++;
                }
            }
        }
        System.out.println("Array is sorted in " + swaps + " swaps.");
        System.out.println("First Element: " + a.get(0));
        System.out.println("Last Element: " + a.get(n - 1));
    }
}
