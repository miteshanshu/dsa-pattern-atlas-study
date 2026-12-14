package atlas.productself;

import java.math.BigInteger;

/** Direct checks that multiply or compare again for every question, used only by tests and the demo. */
public final class ProductExceptSelfOracle {
    private ProductExceptSelfOracle() { }

    public static long[] exceptSelf(int[] a) {
        long[] out = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            long p = 1;
            for (int j = 0; j < a.length; j++) if (j != i) p *= a[j];
            out[i] = p;
        }
        return out;
    }

    public static int signOfProduct(int[] a) {
        BigInteger p = BigInteger.ONE;
        for (int v : a) p = p.multiply(BigInteger.valueOf(v));
        return p.signum();
    }

    public static long beautySum(int[] a) {
        long total = 0;
        for (int i = 1; i + 1 < a.length; i++) {
            boolean two = true;
            for (int j = 0; j < i; j++) if (!(a[j] < a[i])) two = false;
            for (int k = i + 1; k < a.length; k++) if (!(a[i] < a[k])) two = false;
            if (two) total += 2;
            else if (a[i - 1] < a[i] && a[i] < a[i + 1]) total += 1;
        }
        return total;
    }
}
