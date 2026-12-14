package atlas.productself;

import java.util.Objects;

/** Prefix and suffix products: the product of everything except one index is the product before it times the product after it. */
public final class ProductExceptSelf {
    private ProductExceptSelf() { }

    /** pre[i] is the product of a[0..i-1], so pre[0] is 1 and pre[n] is the whole product. Throws ArithmeticException if a product leaves the long range. */
    public static long[] prefixProducts(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] pre = new long[a.length + 1];
        pre[0] = 1;
        for (int i = 0; i < a.length; i++) pre[i + 1] = Math.multiplyExact(pre[i], (long) a[i]);
        return pre;
    }

    /** suf[i] is the product of a[i..n-1], so suf[n] is 1 and suf[0] is the whole product. */
    public static long[] suffixProducts(int[] a) {
        Objects.requireNonNull(a, "a");
        long[] suf = new long[a.length + 1];
        suf[a.length] = 1;
        for (int i = a.length - 1; i >= 0; i--) suf[i] = Math.multiplyExact(suf[i + 1], (long) a[i]);
        return suf;
    }

    /** For each index, the product of all the other values, with no division: the left product is stored, then a running right product is folded in. */
    public static long[] exceptSelf(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        long[] answer = new long[n];
        long left = 1;
        for (int i = 0; i < n; i++) {
            answer[i] = left;
            left = Math.multiplyExact(left, (long) a[i]);
        }
        long right = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] = Math.multiplyExact(answer[i], right);
            right = Math.multiplyExact(right, (long) a[i]);
        }
        return answer;
    }

    /** The division route for comparison: the product of the non-zero values divided by each value, with the zeros counted first. */
    public static long[] exceptSelfByDivision(int[] a) {
        Objects.requireNonNull(a, "a");
        int zeros = 0;
        long nonZero = 1;
        for (int v : a) {
            if (v == 0) zeros++;
            else nonZero = Math.multiplyExact(nonZero, (long) v);
        }
        long[] answer = new long[a.length];
        if (zeros > 1) return answer;
        for (int i = 0; i < a.length; i++) {
            if (zeros == 1) answer[i] = a[i] == 0 ? nonZero : 0;
            else answer[i] = nonZero / a[i];
        }
        return answer;
    }

    /** 1 if the product of all values is positive, -1 if negative, 0 if it is zero, without forming the product. */
    public static int signOfProduct(int[] a) {
        Objects.requireNonNull(a, "a");
        int sign = 1;
        for (int v : a) {
            if (v == 0) return 0;
            if (v < 0) sign = -sign;
        }
        return sign;
    }

    /** Sum of beauty over indices 1..n-2: 2 if every value before is smaller and every value after is larger, else 1 if both neighbours bracket it, else 0. */
    public static long beautySum(int[] a) {
        Objects.requireNonNull(a, "a");
        int n = a.length;
        if (n < 3) return 0;
        int[] suffixMin = new int[n];
        suffixMin[n - 1] = a[n - 1];
        for (int i = n - 2; i >= 0; i--) suffixMin[i] = Math.min(suffixMin[i + 1], a[i]);
        int prefixMax = a[0];
        long total = 0;
        for (int i = 1; i <= n - 2; i++) {
            if (prefixMax < a[i] && a[i] < suffixMin[i + 1]) total += 2;
            else if (a[i - 1] < a[i] && a[i] < a[i + 1]) total += 1;
            prefixMax = Math.max(prefixMax, a[i]);
        }
        return total;
    }
}
