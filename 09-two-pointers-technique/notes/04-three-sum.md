# Fix one choice, then prove the remaining pair walk

[Two pointers](../README.md) | [Repository](../../README.md)

Three chosen positions do not need three moving loops. I can fix the earliest sorted position and ask a pair question inside the suffix. Sorting gives that pair question a direction. The important part is deciding what a match means before adding duplicate skips.

The source maps this row to Sorting + Fixed Element + Two Pointers. The earlier [Arrays Three Sum lesson](../../04-arrays/notes/16-three-sum.md) already implements unique value triples and closest sums. It stays unchanged. This lesson develops the fixed-anchor reasoning through occurrence counts and sum boundaries. It does not complete the following Four Sum row. Read [sorted pair boundaries](03-pair-sum-in-sorted-array.md), [opposite-end exclusion](01-opposite-direction-two-pointers.md), [sorting costs](../../02-time-and-space-complexity/README.md) and [numeric types](../../01-programming-fundamentals/README.md) first.

## Recognise the reduction, not the number three

Look for three distinct selected positions, an additive condition and permission to reorder values without breaking the answer. Fix one position and the remaining condition is a pair relation. If positions must be adjacent, sorting destroys the question. If the answer is about original indices, sorted offsets are not valid witnesses. If an expression is not monotone in the partner values, sorting alone does not justify an inward walk.

For a sorted array a and anchor i, start left=i+1 and right=n-1. The strict order i&lt;left&lt;right prevents position reuse. Reset these two endpoints for every new anchor. A pair discarded under one anchor can become valid when the anchor changes. Carrying the old endpoints across anchors loses candidates.

Compare the full widened sum a[i]+a[left]+a[right] with target. When it is too small, every other available partner for this left is no larger than a[right]. None can reach target. Discard left. When it is too large, every available partner for this right is no smaller than a[left]. Discard right. The remaining interval still represents every unresolved pair for this anchor. Each move shrinks it, so the walk ends.

Every position triple in the sorted copy has exactly one earliest position. Processing every anchor and only its suffix covers every sorted position triple once. Sorting may permute equal occurrences, but it is still a bijection of occurrence positions. Reordering the three selected occurrences into sorted position order preserves their sum. That is why counting all occurrence triples survives sorting, even though original index witnesses do not survive as offsets.

## Equality depends on the requested answer

Four zeros have one distinct value triple [0,0,0], but four occurrence triples. The earlier unique-value implementation skips repeated anchor values and used endpoint values because they would repeat an answer. Those same skips are wrong for an occurrence count. Each equal anchor is a different owner of later position pairs.

For an exact occurrence count, a matching suffix has two cases. If left and right values differ, consume their equal-value runs. If the runs have lengths p and q, every low occurrence combines with every high occurrence. Add p times q, then continue between the runs. No other partner of that low value can match a different high value for this fixed target.

If endpoint values are equal, every remaining suffix value is that same value. With width w, any two distinct positions work, so add w times (w-1)/2 and finish this anchor. Do not use w times w or count both pair orders. The [output-contract comparison](../comparisons/triple-output-and-duplicate-rules.md) separates these obligations from closest-sum search.

## Count a whole row below a boundary

For strict sum&lt;target, a successful boundary pair proves every partner from left+1 through right also works with this anchor and left. Add right-left, then retire left. These rows are disjoint because their left position differs. If the boundary fails, every later left value makes the sum at least as large, so retire right instead.

For an inclusive boundary, equality belongs in the successful branch. An inclusive interval [lower,upper] is count(sum&lt;=upper) minus count(sum&lt;lower). The implementation does not compute lower-1, so Long.MIN_VALUE is safe. Equal anchors are never skipped for either boundary count.

## Complete Java implementation

This class returns exact BigInteger counts, not lists or index witnesses. It clones and sorts once per public pointer query. Null input is rejected. Fewer than three values produce zero. Reversed interval bounds throw IllegalArgumentException. The caller must not mutate the input concurrently with a call.

```java
package atlas.twopointers;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;

/** Counts occurrence triples, not distinct value triples. Input arrays stay unchanged. */
public final class FixedAnchorTriples {
    private FixedAnchorTriples() {}

    /** Independent cubic baseline over the original occurrence positions. */
    public static BigInteger equalByEnumeration(int[] values, long target) {
        Objects.requireNonNull(values, "values");
        BigInteger count = BigInteger.ZERO;
        for (int i = 0; i < values.length; i++)
            for (int j = i + 1; j < values.length; j++)
                for (int k = j + 1; k < values.length; k++)
                    if ((long) values[i] + values[j] + values[k] == target)
                        count = count.add(BigInteger.ONE);
        return count;
    }

    /** All i < j < k whose mathematical sum equals target, including repeated values. */
    public static BigInteger equalByPointers(int[] values, long target) {
        int[] a = sortedCopy(values);
        BigInteger count = BigInteger.ZERO;
        if (a.length < 3) return count;
        if (target < (long) a[0] + a[1] + a[2]
                || target > (long) a[a.length-3] + a[a.length-2] + a[a.length-1]) return count;
        for (int anchor = 0; anchor < a.length - 2; anchor++) {
            // Equal anchors own different occurrence triples. Do not skip them.
            int left = anchor + 1, right = a.length - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target) left++;
                else if (sum > target) right--;
                else if (a[left] == a[right]) {
                    long width = right - left + 1L;
                    count = count.add(BigInteger.valueOf(width * (width-1) / 2));
                    break;
                } else {
                    int low = a[left], high = a[right];
                    long lowCount = 0, highCount = 0;
                    while (left <= right && a[left] == low) { lowCount++; left++; }
                    while (left <= right && a[right] == high) { highCount++; right--; }
                    count = count.add(BigInteger.valueOf(lowCount * highCount));
                }
            }
        }
        return count;
    }

    /** All i < j < k with sum strictly below target. */
    public static BigInteger below(int[] values, long target) {
        return boundary(sortedCopy(values), target, false);
    }

    /** Inclusive sum interval. Does not compute lower-1, which could overflow. */
    public static BigInteger inRange(int[] values, long lower, long upper) {
        Objects.requireNonNull(values, "values");
        if (lower > upper) throw new IllegalArgumentException("reversed sum interval");
        int[] a = sortedCopy(values);
        return boundary(a, upper, true).subtract(boundary(a, lower, false));
    }

    private static BigInteger boundary(int[] a, long target, boolean inclusive) {
        int n = a.length;
        if (n < 3) return BigInteger.ZERO;
        long minimum = (long) a[0] + a[1] + a[2];
        long maximum = (long) a[n-3] + a[n-2] + a[n-1];
        if (minimum > target || (!inclusive && minimum == target)) return BigInteger.ZERO;
        if (maximum < target || (inclusive && maximum == target)) return chooseThree(n);
        BigInteger count = BigInteger.ZERO;
        for (int anchor = 0; anchor < n - 2; anchor++) {
            int left = anchor + 1, right = n - 1;
            while (left < right) {
                long sum = (long) a[anchor] + a[left] + a[right];
                if (sum < target || (inclusive && sum == target)) {
                    // Every partner left+1 through right belongs to this disjoint row.
                    count = count.add(BigInteger.valueOf(right-left));
                    left++;
                } else right--;
            }
        }
        return count;
    }

    private static BigInteger chooseThree(int n) {
        return BigInteger.valueOf(n).multiply(BigInteger.valueOf(n-1L))
                .multiply(BigInteger.valueOf(n-2L)).divide(BigInteger.valueOf(6));
    }

    private static int[] sortedCopy(int[] values) {
        Objects.requireNonNull(values, "values");
        int[] copy = values.clone();
        Arrays.sort(copy);
        return copy;
    }
}
```

The [demo](../src/main/java/atlas/twopointers/FixedAnchorTriplesDemo.java) uses [-1,0,1,2,-1,-4]. Build with Java 17, then run from the repository root.

```bash
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.FixedAnchorTriplesDemo
```

```text
Index triples equal to 0: 3
Index triples below 0: 12
Index triples in [-1,0]: 5
Four zeros equal to 0: 4
```

## Walk through both duplicate cases

For [1,1,2,2,2,2], target 5, anchor position 0 holds 1. The suffix contains one 1 and four 2 s. The first boundary sum 1+1+2=4 is too small, so left advances to 2. Now all four suffix 2 s can form a pair. Add choose(4,2)=6 and finish this anchor. Anchor position 1 also holds 1 and owns another six pairs. The total is 12. Skipping that equal anchor would halve the answer.

For [1,1,2,2,3,3,4,4,5,5], target 8, anchor 0/value 1 first matches 2+5. The suffix run sizes are 2 and 2, so add 4. It then matches 3+4, adding 4. The next anchor 1 owns another 8. The two anchors at value 2 contribute the remaining 4 through [2,2,4] and [2,3,3]. The total is 20, matching the official multiplicity example. The [ledger](../worked-examples/fixed-anchor-count-ledger.md) traces the exact writes and strict-boundary blocks.

## Baseline and alternatives

The cubic baseline enumerates original i&lt;j&lt;k positions, compares a widened sum and increments an exact count. It checks choose(n,3) candidates. That makes it a useful independent oracle for short inputs. Its worst scan is Theta(n cubed), including when nothing matches. Its BigInteger additions happen only on matches.

Sorting, fixing two positions and binary-searching the third gives O(n squared log n) search. Duplicates need lower/upper boundaries to count all third-position occurrences. A single arbitrary binarySearch hit is not a multiplicity count. Per-anchor hashing can give expected quadratic work, but counts must be updated in an order that prevents reusing a position. Hash assumptions, memory and value-output deduplication are separate tradeoffs. A small fixed value domain can favour frequency combinations, as Medium 923 permits. That is an alternative algorithm, not the sorted suffix walk shown here.

## Time, memory and numeric limits

The copy costs Theta(n); Java 17 documents O(n log n) primitive sorting performance. A fixed anchor makes at most O(n) endpoint moves. Across anchors there are O(n squared) pointer steps. Duplicate runs can reduce the work but do not prove a universal linear bound. The min/max shortcuts run only after the copy and sort, so even an impossible target does not make the whole public call constant-time.

Counts can be as large as choose(n,3), which grows cubically and can exceed long for a Java-sized array. BigInteger keeps the accumulated result exact. Its bit length is B=O(log(n+1)). Counting arithmetic uses O(B) bit work per addition or subtraction, so a safe bit-aware scan bound is O(n squared times B), plus sorting. This distinguishes pointer-step complexity from arithmetic cost. The exact-equality implementation adds once per matching run block; the boundary implementation can add once per successful row.

The class owns O(n) copied values plus sorting workspace S_sort(n) and O(B) live count bits. BigInteger is immutable, so successive additions also create temporary count objects. The scalar result does not require O(n squared) output storage. The earlier unique-value API may return that many triples and has a different output cost.

Three int values sum between -6442450944 and 6442450941. Widen before the first addition. Direct comparison with any long target is safe; subtracting an arbitrary target could overflow. A suffix run length is bounded by int-array length, so p times q is below 2^62 and w times (w-1) is below 2^62. Those local products fit long. The global chooseThree shortcut begins multiplication in BigInteger, not long.

## Boundaries, mistakes and failure conditions

Empty/short input, repeated anchors, all-equal suffixes, negative values, reverse-sorted data, full-int endpoints and extreme long bounds are meaningful cases here. Keep input occurrences even when values repeat. Reset the suffix for each anchor. Add right-left, not right-left+1. Do not return after the first exact match when counting all matches. Do not use the unique-value skip rules for occurrence counts. Do not hide copying or sorting behind a constant-space pointer claim.

Changing sum equality into a nonlinear expression, preserving contiguous order or asking for original index witnesses needs another proof or another representation. The [constraint comparison](../comparisons/fixed-anchor-versus-cardinality-state.md) shows why a Hard partition problem needs selected-count state before its pair walk. The shared pattern is reduction plus ordered exclusion, not that every three-looking problem uses this exact loop.

## Practice and revision

The [practice route](../problem-sets/fixed-anchor-triples-practice.md) reuses existing Medium 15 and 16 unchanged, adds Easy 2367 for monotone target searches, Medium 923 for duplicate occurrence counting and Hard 2035 for fixed-count meet-in-the-middle transfer. The Hard solution is not a Three Sum classification or proof of later source-row completion. Local checks are not online acceptance claims.

Before moving on, explain why an equal anchor is skipped for unique triples but retained for counts. Prove a strict boundary block contains right-left pairs. Explain why sorting preserves a total occurrence count but not original-index offsets. Find a counterexample to carrying suffix pointers into the next anchor. State copying, sorting, count arithmetic and output memory separately. Explain why BigInteger is needed globally even though each local run product fits long.

Read the [dedicated pattern](../patterns/fixed-anchor-counting.md), unchanged [unique-value template](../../patterns/fixed-anchor-pair-search.md), [chapter index](../README.md) and source inventory. Later Four Sum remains planned.

![Diagram: 04-three-sum](../diagrams/04-three-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy"] --> B["Fix earliest position i"]
 B --> C["Reset L=i+1 and R=n-1"]
 C --> D{"Compare widened sum"}
 D -->|Below| E["Retire L"]
 D -->|Above| F["Retire R"]
 D -->|Equal| G["Apply output contract"]
 E --> H["Continue this suffix"]
 F --> H
 G --> H
 H --> I["Then advance anchor"]
```

</details>

[Editable diagram](../diagrams/04-three-sum.mmd).
