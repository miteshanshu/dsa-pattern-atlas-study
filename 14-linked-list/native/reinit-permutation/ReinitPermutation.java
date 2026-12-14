public final class ReinitPermutation {
    public int reinitializePermutation(int n) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) perm[i] = i;
        int steps = 0;
        while (true) {
            steps++;
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = i % 2 == 0 ? perm[i / 2] : perm[n / 2 + (i - 1) / 2];
            }
            perm = arr;
            boolean identity = true;
            for (int i = 0; i < n; i++) {
                if (perm[i] != i) {
                    identity = false;
                    break;
                }
            }
            if (identity) return steps;
        }
    }
}
