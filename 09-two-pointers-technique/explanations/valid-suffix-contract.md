# Keep the count, domain and arithmetic contracts separate

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Checked API versus a trusted problem promise

The reusable core accepts empty arrays and full-int values within each method's domain. Every public method rejects null. Sum methods require nonnegative values. Product and score methods require strictly positive integers. The methods validate the whole array before using a threshold shortcut, so an invalid later value is not silently accepted because an early return could produce zero.

No method writes to input or sorts it. The caller must keep the array stable for the entire call. A validation pass does not make concurrent mutation safe. There is no shared mutable static state, but that does not freeze the caller's array. Resource failures such as allocation failure are not turned into numeric answers.

The native [713](../solutions/positive-product-713.md) and [2302](../solutions/positive-score-2302.md) sources trust their official promises and use their smaller numeric bounds. The standalone [sum template](../patterns/valid-suffix-contribution.md) trusts nonnull nonnegative input. These are explicit different contracts, not missing validation hidden in an omitted helper.

## Complete compiled Java 17 core

```java
package atlas.twopointers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Counts nonempty contiguous ranges without writing to the input. */
public final class ValidSuffixCount {
    private ValidSuffixCount() {}

    public record Boundary(int right, int left, long sum, long added, long total) {}

    private static void nonnegative(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int value : values) {
            if (value < 0) throw new IllegalArgumentException("values must be nonnegative");
        }
    }

    private static void positive(int[] values) {
        Objects.requireNonNull(values, "values");
        for (int value : values) {
            if (value <= 0) throw new IllegalArgumentException("values must be positive");
        }
    }

    public static long sumAtMost(int[] values, long budget) {
        nonnegative(values);
        return sumScan(values, budget, null);
    }

    public static long sumExactly(int[] values, long target) {
        nonnegative(values);
        if (target < 0) return 0;
        return sumScan(values, target, null) - sumScan(values, target - 1, null);
    }

    /** Independent enumeration, including zero-valued nonempty ranges. */
    public static long quadraticSumAtMost(int[] values, long budget) {
        nonnegative(values);
        long total = 0;
        for (int left = 0; left < values.length; left++) {
            long sum = 0;
            for (int right = left; right < values.length; right++) {
                sum += values[right];
                if (sum <= budget) total++;
            }
        }
        return total;
    }

    /** One detached numeric row per endpoint, no initial empty row. */
    public static List<Boundary> traceSumAtMost(int[] values, long budget) {
        nonnegative(values);
        if (values.length > 256) throw new IllegalArgumentException("trace permits at most 256 values");
        List<Boundary> rows = new ArrayList<>();
        sumScan(values, budget, rows);
        return List.copyOf(rows);
    }

    private static long sumScan(int[] values, long budget, List<Boundary> rows) {
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (left <= right && sum > budget) sum -= values[left++];
            long added = budget < 0 ? 0 : (long) right - left + 1;
            total += added;
            if (rows != null) rows.add(new Boundary(right, left, sum, added, total));
        }
        return total;
    }

    /** Positive integer factors only. The multiplication itself never overflows. */
    public static long productBelow(int[] values, long threshold) {
        positive(values);
        if (threshold <= 1) return 0;
        int left = 0;
        long product = 1, total = 0;
        for (int right = 0; right < values.length; right++) {
            int incoming = values[right];
            if (incoming >= threshold) {
                left = right + 1;
                product = 1;
                continue;
            }
            long permitted = (threshold - 1) / incoming;
            while (left < right && product > permitted) product /= values[left++];
            product *= incoming;
            total += (long) right - left + 1;
        }
        return total;
    }

    /** Positive integer values; compares score without multiplying sum by length. */
    public static long scoreBelow(int[] values, long threshold) {
        positive(values);
        if (threshold <= 0) return 0;
        int left = 0;
        long sum = 0, total = 0;
        for (int right = 0; right < values.length; right++) {
            sum += values[right];
            while (left <= right && sum > (threshold - 1) / ((long) right - left + 1)) {
                sum -= values[left++];
            }
            total += (long) right - left + 1;
        }
        return total;
    }
}
```

The standalone file is [ValidSuffixCount.java](../src/main/java/atlas/twopointers/ValidSuffixCount.java). The two new test classes are [core tests](../src/test/java/atlas/twopointers/ValidSuffixCountTest.java) and [practice tests](../src/test/java/atlas/twopointers/ValidSuffixPracticeTest.java). The [demo ledger](../worked-examples/zero-budget-boundaries.md) gives actual output rather than a manually invented log.

## Nonnegative sums and exact target arithmetic

For a Java int array, n<=Integer.MAX_VALUE and each nonnegative value<=Integer.MAX_VALUE. The largest possible sum is therefore at most (2 to the power31 minus1) squared, which is below Long.MAX_VALUE. A running sum can safely add an incoming value before shrinking. The maximum count n(n+1)/2 also fits long for that length bound. The code never needs to form that formula to count; it adds endpoint contributions as long values.

sumExactly first validates the array. If target<0 it returns zero before subtracting one, avoiding underflow for Long.MIN_VALUE. Otherwise it computes two at-most counts. target-1 is safe even for target zero, and Long.MAX_VALUE only becomes Long.MAX_VALUE-1. Both counts are within the range bound and nested, so their nonnegative difference fits long.

quadraticSumAtMost uses the same domain but different enumeration. It does not use the optimized left boundary, contribution formula or early break. That keeps it useful as a small-input cross-check. Its time is O(n squared) plus validation, and its extra state is constant. The normal sum query and exact query take O(n) time plus validation, still O(n), and O(1) auxiliary space. Exact uses two scans, not a faster asymptotic bound.

## Product overflow must be prevented before it happens

The generalized product method accepts a long threshold and full positive int factors. A product can exceed long even when its factors and threshold fit their types. Multiplying and then checking threshold is unsafe. Widening a wrapped result does not recover the mathematical product.

After validation, threshold<=1 has no nonempty answer. Otherwise, if incoming>=threshold, every range ending at that factor fails because all earlier factors are at least one. Reset left to right+1 and product to the empty product one without multiplying.

For incoming<threshold, permitted=(threshold-1)/incoming is at least one. The condition product*incoming<threshold is equivalent, for positive integers, to product<=permitted. Divide actual left factors out of the old product until that inequality holds. If the old window empties, product is one, so the loop can stop. Only then multiply. The new product is at most threshold-1, which is strictly below Long.MAX_VALUE even when threshold is Long.MAX_VALUE. The multiplication itself is now proven safe.

Every division is exact because product is the exact product of the retained positive factors. Factors equal to one may leave the product unchanged, but left still advances. Each factor enters once and is removed at most once. Time including validation is O(n), with O(1) auxiliary state. No BigInteger is used in production; the independent oracle uses it to avoid sharing the same overflow assumptions.

## Compare a score without forming the product

For positive threshold and a nonempty range of length length, score=sum*length<threshold is equivalent to sum<=(threshold-1)/length. The generalized method uses the negation to decide when to shrink. The left<=right guard is evaluated first, so length is positive before division and zero division cannot occur.

The sum fits long by the int-array bound, independently of the score. Removing a value preserves the exact retained sum. The comparison never multiplies sum by length, so full-int values and long thresholds cannot wrap a score. Each endpoint is inserted once and removed at most once. Domain validation and scan are O(n), extra state O(1). The positive-only contract is stronger than strictly necessary for some variants, but it is the supported contract here, not a claim that every broader domain is impossible.

## Trace output is evidence, not the query state size

traceSumAtMost validates nonnegative values, then rejects more than 256 input values. It returns one Boundary per endpoint and no initial row. Each record contains only primitive indices, sum, contribution and total. List.copyOf prevents structural edits, and the records are immutable. Later input changes cannot alter an earlier record. The result has O(n) records and retained storage, while the normal count has O(1) auxiliary state.

For negative budgets the scan empties each range and records sum zero, added zero and total zero. Zero is the empty retained sum, not a claim that an empty interval satisfies the negative constraint. Only nonempty intervals are counted. The explicit budget<0 contribution avoids treating diagnostic emptiness as a valid answer. Empty input returns an empty trace and a zero count after validation.

## What was checked and what was not

Two complete clean Java 17 validations each pass 1,592 tests in 223 suites across all 35 modules, with no failures, errors or skips. Each validation uses five disjoint bounded reactor selections, not one reactor process. Modules without teaching implementations may compile without JUnit suites; the module count is not a claim of complete content coverage. This lesson adds nine Java files and six new JUnit methods.

Independent BigInteger endpoint enumeration checks 276,866 core cases: exhaustive ternary arrays of lengths zero through eight and 1,500 seeded full-int arrays with long thresholds. It checks sum, exact sum, product, score and unchanged inputs. Trace tests independently enumerate each endpoint's first valid start and contribution. Large cases check counts beyond int and scores whose direct generalized multiplication would overflow long.

The two ordinary native solutions and the standalone sum template each compile separately and pass 30,000 cases. The adapters are exact native sources except for package and outer class. These checks establish local execution evidence, not an online accepted verdict, remote CI success, actual GitHub rendering or completion of later source rows. See the [comparison](../comparisons/suffix-band-and-holes.md) for inputs that must not use the one-boundary formula.


## Visual reasoning

![Diagram: Keep the count, domain and arithmetic contracts separate](../diagrams/valid-suffix-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Choose an explicit domain contract]
 A --- B[Nonnegative sum
Zero values allowed]
 B ~~~ C[Positive integer product
Guard before multiplication]
 C ~~~ D[Positive score
Compare by division]
 D ~~~ E[Normal count uses constant extra state]
 E ~~~ F[Optional sum trace
At most 256 inputs
Immutable rows and linear output]
```

</details>
