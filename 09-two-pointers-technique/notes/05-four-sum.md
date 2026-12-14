# Four Sum with two anchor owners

I fix two positions so the remaining work becomes a sorted pair search. The important question comes before the loops. Am I returning unique value quadruplets, finding one witness, or counting every choice of four positions? Five zeros have one unique value answer and five position selections. The pointer shape is similar. The equality rule is not.

The PDF maps this row to Sorting + Two Fixed Elements + Two Pointers. The earlier [Arrays Four Sum](../../04-arrays/notes/17-four-sum.md) already teaches unique value output and retains its tested implementation unchanged. Here I derive occurrence counts, strict sum boundaries and the tradeoff with a temporally separated pair-frequency map. This is only source 09.05. Later duplicate-removal and partition lessons are not completed by these applications.

## Before starting

Read [sorted pair boundaries](03-pair-sum-in-sorted-array.md), [fixed-anchor triples](04-three-sum.md), [sorting](../../07-sorting-algorithms/README.md) and [cost analysis](../../02-time-and-space-complexity/README.md). An occurrence is one array position, even if another position has the same value. An anchor owns the first or second position in a sorted selection. A run is a consecutive block of equal values. A boundary says which pair sums qualify, not which value outputs are unique.

## Start with four loops

Enumerate original indices i<j<k<l. Compute the complete sum after widening the first operand to long. Equality adds one. This is a useful independent baseline because it knows nothing about sorting, duplicate runs or temporal pair maps. For n>=4 it checks choose(n,4) candidates, Theta(n to the fourth) primitive sum comparisons. BigInteger additions cost time in the current count's bits. Returned count storage is small compared with listing every selection, but it is not zero.

The baseline visits every legal selection once because every four distinct positions have one increasing ordering. It never changes input. It is not the choice for large ordinary inputs.

## Why sorting is allowed here

Sorting permutes occurrences. Label equal-valued occurrences privately and use any fixed bijection between original occurrences and sorted positions. Every four-element occurrence subset maps to exactly one sorted-position subset with the same sum. Total counts survive. Original index witnesses and order-sensitive constraints do not survive. I return only counts, so that distinction is enough. I clone before sorting so callers keep their array order.

For each first from 0 to n-4 and second from first+1 to n-3, set left=second+1 and right=n-1. The invariant first<second<left<right keeps all four positions different. Every sorted-position selection has exactly one first/second owner. Reset the suffix for every anchor pair.

## Remove an impossible row or column

With anchors fixed, the sum increases when left moves right and decreases when right moves left. If the current sum is too small, even the largest remaining partner cannot complete this left. Discard left. If the sum is too large, even the smallest remaining partner cannot complete this right. Discard right. Negative values do not invalidate ordering.

Equality has two cases. If endpoint values differ, count their whole runs and add lowCount times highCount. Every combination of those occurrences is a different answer for these anchors. If endpoint values are equal, every remaining value is equal. Add choose(width,2), then stop this suffix. Do not add right-left on arbitrary equality. Interior pairs can have a different sum.

Equal anchor values must remain. They own different selections. Skipping them would turn an occurrence algorithm into an incorrect mixture of counting and unique-value output.

![Diagram: Four Sum with two anchor owners](../diagrams/05-four-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted occurrences: 0,0,0,0,0"] --> B["first 0; second 1"]
 B --> C["Suffix positions 2 through 4"]
 C --> D["Three equal positions choose two: 3"]
 A --> E["first 0; second 2"]
 E --> F["Suffix positions 3 through 4: 1"]
 A --> G["first 1; second 2"]
 G --> H["Suffix positions 3 through 4: 1"]
 D --> I["Total five occurrence selections"]
 F --> I
 H --> I
```

</details>

[Editable source](../diagrams/05-four-sum.mmd).

## A complete occurrence dry run

For five zeros and target 0, first 0/second 1 leaves positions 2,3,4 and contributes choose(3,2)=3. first 0/second 2 leaves 3,4 and contributes 1. first 1/second 2 leaves 3,4 and contributes 1. These are all possible anchor pairs, totaling 5. The implementation has a safe all-equal shortcut that returns choose(n,4) immediately. This trace explains the ordinary owner rule that the shortcut replaces.

For sorted [-2,-1,0,0,1,2], target 0, anchors 0/1 probe left 2/right 5, total-1, then left 3/right 5, total-1, then left 4/right 5, total 0. The unequal runs have sizes 1 and 1, contributing 1. Anchors 0/2 contribute 1 from values 0 and 2. Anchors 0/3 have sum 1 and finish after right moves. Anchors 1/2 contribute 1 from 0 and 1. Remaining anchors contribute 0. Total 3. Both zero positions remain possible anchors where their index bounds allow them.

## Strict and inclusive boundaries

For a strict-below query, a qualifying sum at left/right proves that all partners left+1 through right qualify for this left. Add right-left and advance left. Those disjoint rows count occurrences without any duplicate skipping. Otherwise retire right. For <= queries, equality also qualifies. An inclusive interval is count(<=upper) minus count(<lower). There is no lower-1 operation, so Long.MIN_VALUE is safe.

The [boundary pattern](../patterns/two-anchor-occurrence-boundaries.md) gives a separate template, proof and failure cases. The [owner ledger](../worked-examples/two-anchor-owner-ledger.md) traces both equality and threshold credits.

## Complete compiled implementation

The pair-prefix method is an alternative, not a stage after sorting. Its map stores frequencies of pairs ending strictly before the current third position. It can count in expected quadratic work at the price of quadratic map space. The [comparison](../comparisons/two-anchor-scan-versus-pair-prefix.md) proves that temporal separation prevents overlap without crossing pair buckets.

```java
package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts selections of four positions, not distinct value quadruplets. Never mutates input. */
public final class TwoAnchorQuadruples {
    private TwoAnchorQuadruples() {}

    /** Independent quartic baseline. Every increasing original-position tuple is visited once. */
    public static BigInteger equalByEnumeration(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < values.length - 3; i++)
            for (int j = i + 1; j < values.length - 2; j++)
                for (int k = j + 1; k < values.length - 1; k++)
                    for (int l = k + 1; l < values.length; l++)
                        if ((long) values[i] + values[j] + values[k] + values[l] == target)
                            total = total.add(BigInteger.ONE);
        return total;
    }

    /** Two occurrence anchors and a run-aware pair scan. Equal anchor values are NOT skipped. */
    public static BigInteger equalByPointers(int[] values, long target) {
        int[] a = sortedCopy(values);
        int n = a.length;
        if (n < 4 || target < minimum(a) || target > maximum(a)) return BigInteger.ZERO;
        if (a[0] == a[n - 1]) return chooseFour(n);
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) a[i] + a[j] + a[left] + a[right];
                    if (sum < target) left++;
                    else if (sum > target) right--;
                    else if (a[left] == a[right]) {
                        long width = right - left + 1L;
                        total = total.add(BigInteger.valueOf(width * (width - 1) / 2));
                        break;
                    } else {
                        int low = a[left], high = a[right];
                        long lows = 0, highs = 0;
                        while (left <= right && a[left] == low) { left++; lows++; }
                        while (left <= right && a[right] == high) { right--; highs++; }
                        total = total.add(BigInteger.valueOf(lows * highs));
                    }
                }
            }
        }
        return total;
    }

    /** Expected quadratic alternative. A map contains only pairs strictly before third. */
    public static BigInteger equalByPairPrefix(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        int n = values.length;
        // Four int values cannot leave this interval. This also makes target-pair safe below.
        if (n < 4 || target < 4L * Integer.MIN_VALUE || target > 4L * Integer.MAX_VALUE)
            return BigInteger.ZERO;
        Map<Long, Long> earlierPairs = new HashMap<>();
        BigInteger total = BigInteger.ZERO;
        for (int third = 2; third < n - 1; third++) {
            int second = third - 1;
            for (int first = 0; first < second; first++) {
                long sum = (long) values[first] + values[second];
                earlierPairs.merge(sum, 1L, Long::sum);
            }
            for (int fourth = third + 1; fourth < n; fourth++) {
                long pair = (long) values[third] + values[fourth];
                total = total.add(BigInteger.valueOf(earlierPairs.getOrDefault(target - pair, 0L)));
            }
        }
        return total;
    }

    /** Counts four-position sums strictly below target. */
    public static BigInteger below(int[] values, long target) {
        return boundary(sortedCopy(values), target, false);
    }

    /** Inclusive sum interval, using <=upper minus <lower without lower-1. */
    public static BigInteger inRange(int[] values, long lower, long upper) {
        Objects.requireNonNull(values, "values");
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        int[] a = sortedCopy(values);
        return boundary(a, upper, true).subtract(boundary(a, lower, false));
    }

    private static BigInteger boundary(int[] a, long target, boolean inclusive) {
        int n = a.length;
        if (n < 4) return BigInteger.ZERO;
        long min = minimum(a), max = maximum(a);
        if (min > target || (!inclusive && min == target)) return BigInteger.ZERO;
        if (max < target || (inclusive && max == target)) return chooseFour(n);
        BigInteger total = BigInteger.ZERO;
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) a[i] + a[j] + a[left] + a[right];
                    if (sum < target || (inclusive && sum == target)) {
                        total = total.add(BigInteger.valueOf(right - left));
                        left++;
                    } else right--;
                }
            }
        }
        return total;
    }

    private static long minimum(int[] a) { return (long) a[0] + a[1] + a[2] + a[3]; }
    private static long maximum(int[] a) {
        int n = a.length;
        return (long) a[n - 4] + a[n - 3] + a[n - 2] + a[n - 1];
    }
    private static BigInteger chooseFour(int n) {
        return BigInteger.valueOf(n).multiply(BigInteger.valueOf(n - 1L))
                .multiply(BigInteger.valueOf(n - 2L)).multiply(BigInteger.valueOf(n - 3L))
                .divide(BigInteger.valueOf(24));
    }
    private static int[] sortedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] a = values.clone();
        Arrays.sort(a);
        return a;
    }
}
```

## Numeric and input contract

All five public queries reject null. Empty arrays and lengths below 4 return zero. inRange rejects reversed limits, including for an empty array. Negative and repeated values are allowed. Arbitrary long targets are compared directly with complete four-int sums. Input is never mutated; concurrent mutation by a caller is outside this contract.

Four int values sum within [-8589934592,8589934588], safely inside long. Cast before the first addition. The run product and choose(width,2) fit long for any legal Java array length. A pair-frequency bucket also contains at most choose(n,2), which fits long. The final choose(n,4) total can exceed long, so it is BigInteger. The large equal case yields 66664666684999950000 for 200000 zeros. Casting after an int addition or forming target minus anchors with arbitrary long targets can overflow before a useful comparison.

The prefix method first rejects targets outside the four-int interval. This makes target minus a two-int sum safe in long. That guard is part of its arithmetic proof, not an optional speed trick.

## What the work costs

The pointer queries copy in O(n), sort in O(n log n), and scan O(n squared) anchor pairs with at most O(n) pointer movement per pair. The general bound is O(n cubed) primitive scan work plus exact-count arithmetic. If B is the result bit length, a conservative bit-aware bound includes O(n cubed times max(1, B)) for repeated count additions. Boundary shortcuts can return immediately after copying/sorting, and all-equal equality uses a closed count. They do not remove the cubic general bound.

The copy costs O(n) storage, with sorting workspace counted separately, plus O(B) count bits. Do not call this an in-place constant-space library. The returned count does not store all quadruplets. Pair-prefix uses expected O(n squared) hash operations under ordinary dispersion, O(s) entries for s distinct earlier pair sums, s<=choose(n,2), and O(B) count bits. It does not have an unconditional constant-time hash guarantee.

## Compiled output

Run from the repository root with Java 17 and Maven.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.TwoAnchorQuadruplesDemo
```

```text
Input [1, 0, -1, 0, -2, 2]
Equal zero occurrences 3
Pair-prefix occurrences 3
Below zero 6
Inclusive -1 to 1 9
Five zeros 5
Full-int sum 1
```

## Mistakes and pattern boundaries

Do not skip equal anchors when counting positions. Do not multiply all equal-value frequencies globally without checking how many positions of each value are needed. Do not insert a pair containing the current third index into its own prefix map. Do not infer a quadratic all-output algorithm from a quadratic count or existence algorithm. Crossing two large equal-sum pair buckets can still take quartic work.

Do not sort [1995 special quadruplets](../solutions/special-1995.md) or [2552 increasing quadruplets](../solutions/increasing-2552.md). Their original index order is part of the question. They are practice contrasts in state ownership, not sorted Four Sum problems. The [practice route](../problem-sets/two-anchor-quadruples-practice.md) links Easy, Medium and Hard work with increasing hints. Medium 18 directly uses the source technique and its existing solution stays unchanged. Medium 454 takes one occurrence from each independent array, a different candidate domain.

## Revision and interview questions

Why is sorting safe for this count? It gives a sum-preserving bijection on occurrence subsets, without promising original indices. Why two anchors? Every sorted selection has one first/second owner, leaving an ordered suffix pair. Why keep equal anchors? They are different occurrence choices. Why not right-left on equality? Only a strict qualifying boundary certifies the whole row; equality generally certifies endpoint runs only.

Why can a map frequency replace a pair list? Every stored pair ends before third, so all its occurrences are disjoint from third/fourth and have the same needed sum. Why BigInteger? Final selection counts can exceed long even though every sum and local frequency fits. When would I not sort? Original-order inequalities, contiguous ranges or original-index output need different state.

Before moving on, trace an unequal endpoint-run product, an equal suffix choose count and a strict-below row credit. State mutation and numeric behavior without looking at code. Then compare [unique values and ordered occurrences](../comparisons/quadruple-output-and-order.md).

[Chapter](../README.md) | [Repository](../../README.md)
