# Maximum Sum of Size K: keep the candidate length fixed

[Chapter](../README.md) | [Repository](../../README.md)

## The central idea

I need the largest sum among contiguous ranges containing exactly k positions. The length rule fixes every candidate before values matter. For [-5,4,-1,7,-8,7] and k=3, the four sums are -2, 10, -2 and 6. The answer is the original half-open range [1,4), with sum 10. Negative numbers do not change where a candidate begins or ends.

This row adds the best-candidate decision to the [previous fixed-width state lesson](01-fixed-size-sliding-window.md). That lesson explains maintaining sums and frequencies. Here the extra obligation is proving that the retained best range really wins, defining what happens on ties, and not confusing an absent candidate with a negative answer. The source maps this row to Fixed Window + Rolling Sum. The following Maximum Average source row remains unfinished.

## Why this problem is different

A maximum sum without a length rule can choose a single 7 in an all-negative neighborhood or keep a much longer positive run. Exactly k is a different feasible set. Sorting destroys original adjacency. Taking the largest k individual values can select positions that are not consecutive. Shrinking whenever a sum looks bad can discard a required fixed-width candidate.

Read [array indexing](../../04-arrays/README.md), [time and space](../../02-time-and-space-complexity/README.md) and [the fixed-width note](01-fixed-size-sliding-window.md). A half-open range [start,end) includes start and excludes end. Its length is end-start. A witness is the actual original range supporting the answer, not a copied or sorted arrangement.

## Contract before the loop

The Java core accepts any int values, including both int extremes. A width must be positive. Null input throws NullPointerException and a nonpositive width throws IllegalArgumentException. When k exceeds the array length, including an empty array with positive k, the result is Optional.empty(). There is no complete candidate in that case.

When a candidate exists, the result is an immutable Range(start,endExclusive,sum). The sum is long. Ties keep the earliest start. The input is never changed, and the record stores only scalar values, so later edits to the input cannot change the saved witness. The caller must not mutate the array concurrently during the scan.

A standalone judge-shaped template below requires a fitting positive width instead. Its long return has no absence representation, so it rejects an impossible width rather than inventing zero. The difference is deliberate, not an unnoticed mismatch.

## Start with every sum

Fix start from 0 through n-k, add exactly k values and compare that sum with the current best. Each possible answer has one of those starts, so this checks the complete feasible set. Start the best from the first real candidate or an explicit unset state. Starting from zero produces a fake winner for [-8,-2,-5] with k=2, whose answer is -7.

The [nested baseline](../src/main/java/atlas/window/MaximumSumK.java) rebuilds each range. For a fitting width, it performs (n-k+1)*k additions and uses constant working storage. Calling this O(nk) is an upper bound, not a description of every parameter choice: k=n leaves one O(n) candidate, while k=1 performs n additions.

## Remove only the repeated work

The first candidate needs k additions. After it, the next range loses values[right-k] and gains values[right]. Keep its old sum, remove the outgoing contribution and add the incoming contribution. Compare only after both updates. The candidate ending at right has start right-k+1 and exclusive end right+1.

The [rolling pattern](../patterns/maximum-sum-k-rolling.md) proves state maintenance and complete enumeration separately. The [witness pattern](../patterns/maximum-sum-k-witness.md) proves that strict improvement preserves the earliest optimum. A wrong boundary rule is not repaired by a correct sum update.

## Runnable scalar template

This is the full [standalone class](../native/maximum-sum-k-template/MaximumSum.java), not a fragment depending on the repository. The richer Optional/Range API, nested baseline and prefix alternative are in [MaximumSumK](../src/main/java/atlas/window/MaximumSumK.java).

```java
final class MaximumSum {
    private MaximumSum() { }
    public static long maximumSum(int[] values, int k) {
        java.util.Objects.requireNonNull(values, "values");
        if (k <= 0 || k > values.length) throw new IllegalArgumentException("fitting positive width required");
        long sum = 0;
        for (int i = 0; i < k; i++) sum += values[i];
        long best = sum;
        for (int right = k; right < values.length; right++) {
            sum -= values[right - k];
            sum += values[right];
            if (sum > best) best = sum;
        }
        return best;
    }
}
```

## Dry run and actual output

With width 3, first add -5, 4 and -1. Sum and best are -2 at [0,3). For right=3, remove -5, obtaining 3, then add 7, obtaining 10. The new range is [1,4), so save start 1. For right=4, remove 4 and add -8, obtaining -2 at [2,5). Keep the best. For right=5, remove -1 and add 7, obtaining 6 at [3,6). Again keep the best.

The [complete ledger](../worked-examples/maximum-sum-k-ledger.md) separates the temporary removal state from a complete candidate. Running MaximumSumKDemo after the tests prints:

```text
[0,3) sum=-2
[1,4) sum=10
[2,5) sum=-2
[3,6) sum=6
rolling=Range[start=1, endExclusive=4, sum=10]
recomputed=Range[start=1, endExclusive=4, sum=10]
prefix=Range[start=1, endExclusive=4, sum=10]
all-negative=Range[start=1, endExclusive=3, sum=-7]
no-window=Optional.empty
```

From the repository root run `mvn -pl 10-sliding-window -am test`, then `java -cp 10-sliding-window/target/classes atlas.window.MaximumSumKDemo`. Use Java 17. These are local executions, not online verdicts.

## Why it is correct and what it costs

Initialization constructs the sum of [0,k). Before each later observation the maintained state is exactly the next width-k range, by removing its sole expired position and adding its sole new position. The first range plus right=k through n-1 enumerate all n-k+1 starts once. The best invariant says the saved witness is the earliest highest-sum candidate among those already observed. A strict comparison replaces it only with a larger sum. At the last observation, every legal candidate has been included.

For fitting width the rolling scan is O(n) time in best and worst cases. It initializes k values and makes n-k constant-size transitions even if the first candidate is optimal. Working storage and final answer storage are O(1). It does not allocate an array of all window sums. The prefix alternative takes O(n) time and O(n) extra storage; it is useful when the same prefix state also serves other static range questions, not as a speedup over this one rolling scan.

## Arithmetic and boundaries

A long sum is necessary even for two Integer.MAX_VALUE values. Java does not widen an int subtraction just because its destination is long. The template uses two operations on long state, avoiding `sum += incoming - outgoing` with an overflowing int difference.

For an int[] with int-indexed length, even a sum of every possible int element fits long: magnitude is below 2^62. The intermediate removal state is also a sum of input positions, so it is covered by the same bound. This is not a promise for arbitrary long[] inputs. The prefix implementation checks its n+1 allocation length before conversion; allocating that storage can still fail for lack of memory.

Check k=1, k=n, k>n, zero width, all-negative arrays, all zeros, duplicate optima, a winner at the first or final start, and transitions between opposite int extremes. Never report right as an exclusive end. Never compare the temporary k-1 removal state.

## Recognition, failures and alternatives

The clues are contiguous positions, exactly k elements, an additive score and one best range. The values may be signed because the boundary rule comes from length. A score based on whether a character is a vowel is still additive. Picking k cards from either end is not itself a contiguous chosen range, but the unchosen middle is contiguous and has fixed width. These reductions are explained in the [practice route](../problem-sets/maximum-sum-k-practice.md).

For many arbitrary static ranges, prefix sums may be a better representation. For an unconstrained maximum sum, a different feasible-set argument is needed. For at-most-k length or a sum threshold, do not copy this loop without a new boundary proof. For three disjoint windows, a single best range does not encode compatibility. Read the [comparison](../comparisons/maximum-sum-k-alternatives.md).

## Revision and interview checks

Derive right-k and right-k+1 rather than memorising them. Explain why all-negative input still has an answer when k fits. Why does strict improvement keep earliest ties? Why do negative numbers not break this scan? What changes when no candidate exists? Show the first and last windows without adding a special last iteration.

Explain why a scalar rolling sum needs constant storage over an array, but a stream with no supplied outgoing values needs expiry storage. Explain why a wider return type alone cannot fix an overflowing expression. Compare one rolling scan with a prefix array without claiming the latter is asymptotically faster. The [practice solutions](../problem-sets/maximum-sum-k-practice.md) test these distinctions.

## Visual explanation

![Diagram: Maximum Sum of Size K: keep the candidate length fixed](../diagrams/02-maximum-sum-of-size-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Positive fitting width gives full candidates] --> B[Build first k values and first witness]
 B --> C[For each incoming position]
 C --> D[Remove outgoing then add incoming]
 D --> E[Observe next complete width k sum]
 E --> F[Replace best only on strict improvement]
 F --> G[After last candidate return earliest maximum]
```

</details>
