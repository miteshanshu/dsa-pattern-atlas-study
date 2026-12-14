# Prefix Product + Suffix Product

[Repository root](../README.md) | [Prefix Sum & Difference Arrays](../11-prefix-sum-and-difference-arrays/README.md)

![Diagram: Prefix Product + Suffix Product pattern](../11-prefix-sum-and-difference-arrays/diagrams/prefix-product-suffix-product-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Need the product of everything but one"] --> B
 B["Product before i, from the left"] --> C
 C["Product after i, from the right"] --> D
 D["Answer i is before times after"]
```

</details>

[Editable diagram](../11-prefix-sum-and-difference-arrays/diagrams/prefix-product-suffix-product-pattern.mmd).

## When this pattern fits

Use it when an answer for each position combines everything before it with everything after it, and the combine step cannot be undone safely, as a product cannot when a value may be zero. The lesson that applies is [Product Except Self](../11-prefix-sum-and-difference-arrays/notes/05-product-except-self.md). The PDF names this technique Prefix Product + Suffix Product, and this guide reads that name as keeping the product before a position and the product after it, and multiplying the two. The same shape works with a maximum or a minimum on each side, as in the lesson's problem 2012.

## The rule

Let `pre[i]` be the product of the values before position `i`, with `pre[0] = 1`, and let `suf[i]` be the product from position `i` to the end, with `suf[n] = 1`. The product of every value except `a[i]` is `pre[i] * suf[i + 1]`. In two passes with no second array, store the product before each position in the answer from the left, then walk from the right with one running product and multiply it into the answer before folding in the value. The [proof page](../11-prefix-sum-and-difference-arrays/explanations/product-self-proof.md) gives both invariants and the [ledger](../11-prefix-sum-and-difference-arrays/worked-examples/product-self-ledger.md) traces every cell of an example, including the cases with one and two zeros.

## Template implementation

This is the complete tested class, copied as written. It has no package line, so it can be dropped into a scratch folder and compiled alone.

```java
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
```

## Limits

Products grow fast, so the class uses `long` with exact multiplication and throws `ArithmeticException` when a product leaves the range, and a caller who needs a modulus has to change the class. The pattern needs values that stay fixed between questions, since a change moves every other answer. The division form in the class is shorter but needs a zero count, and the two-pass form needs none. A stream query as in problem 1352 is a different use of prefix products, where the cells restart at each zero and a query is one division. The class does not support updates or two dimensions. The [comparison page](../11-prefix-sum-and-difference-arrays/comparisons/product-self-versus-division.md) sets the two passes next to a loop per position and division. The earlier [exclusive product sweeps guide](exclusive-product-sweeps.md) covers the same idea from the Arrays chapter, and the [Prefix Sum + Total Sum guide](prefix-sum-total-sum.md) covers the sum form with one running variable.
