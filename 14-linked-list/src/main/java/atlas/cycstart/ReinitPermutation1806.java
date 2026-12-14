package atlas.cycstart;

public final class ReinitPermutation1806 {
    private ReinitPermutation1806() {
    }

    public static int reinitializePermutation(int n) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) perm[i] = i;
        int steps = 0;
        while (true) {
            steps++;
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                if (i % 2 == 0) arr[i] = perm[i / 2];
                else arr[i] = perm[n / 2 + (i - 1) / 2];
            }
            perm = arr;
            if (isIdentity(perm)) return steps;
        }
    }

    public static boolean isIdentity(int[] perm) {
        for (int i = 0; i < perm.length; i++) {
            if (perm[i] != i) return false;
        }
        return true;
    }
}
