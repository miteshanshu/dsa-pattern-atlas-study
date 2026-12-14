# Earlier-value complement lookup

## Central idea

A pair equality gives the exact earlier value I need. While reading x at position j, look for target-x among positions before j. A map from a value to its earliest original position avoids searching that prefix again. The scan is over original input order, so sorting is unnecessary.

This map stores individual values and their positions. It does not store prefix sums, counts or voting balances. A similar-looking map is not a reason to reuse the wrong state. Start from the equation a[i]+a[j]=target, then solve for a[i].

## Recognition and prerequisites

Look for two distinct positions, additive equality and original positions in arbitrary input order. A single valid pair is enough. Keeping an extra entry per distinct earlier value must be acceptable. Negatives, zeros and repeated values are all allowed. The pattern does not need monotone input.

Read [linear traversal](linear-traversal.md), [sorted pair elimination](two-pointers.md) and [Pair Sum](../04-arrays/notes/15-pair-sum.md). If the input is already sorted and the problem requires constant extra space, use the sorted pattern instead. If the question is contiguous, derive a prefix-boundary equation rather than searching individual partner values.

This method is extracted byte-for-byte from [PairSums](../04-arrays/src/main/java/atlas/arrays/PairSums.java). Optional, IndexPair, Map, HashMap and Objects are explicit owning-class dependencies. It is a method template, not a standalone judge class. The full source note includes the complete runnable class.

## Template implementation

```java
  public static Optional<IndexPair> byEarlierValue(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Every possible sum of two int values fits this much smaller interval.
    // Rejecting outside it also makes target - current safe in long arithmetic.
    if (target < 2L * Integer.MIN_VALUE || target > 2L * Integer.MAX_VALUE) {
      return Optional.empty();
    }
    Map<Integer, Integer> earliestIndex = new HashMap<>();
    for (int second = 0; second < values.length; second++) {
      long complement = target - values[second];
      if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
        Integer first = earliestIndex.get((int) complement);
        if (first != null) return Optional.of(new IndexPair(first, second));
      }
      // Query first, then store. One input position cannot supply both endpoints.
      earliestIndex.putIfAbsent(values[second], second);
    }
    return Optional.empty();
  }
```

The API rejects null, returns Optional.empty when no pair exists, accepts full-int values and a long target, and leaves the input unchanged. A returned IndexPair has zero-based first<second. Among multiple pairs it chooses the smallest successful second position, then the earliest matching first. It does not promise lexicographic order by first position.

## Invariant and proof

Before iteration j, earliestIndex stores exactly one earliest original index for each distinct value in [0,j). No position at or beyond j has been inserted. Initially the prefix and map are empty. When a complement is found, its stored position is before j and its value plus the current value is exactly target. Thus every reported answer is a genuine distinct-position pair.

For completeness, take any legal pair i<j. When j is reached, a[i] was already recorded, possibly at an even earlier index with the same value. Its value equals target-a[j], so the lookup succeeds unless an earlier valid answer already returned. Finishing without success rules out all pairs. After a failed lookup, putIfAbsent records the current value only if no earlier occurrence exists, restoring the invariant and the tie policy.

The query must precede insertion. On one three with target six, the query misses and the method ends without a pair. On two threes, the second occurrence finds the first. A set alone can answer existence, but not the earlier original position unless that position is stored separately.


![Diagram: earlier complement query](diagrams/earlier-complement-query.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 3, 3; target 6; map empty"] --> B["At index 0, need 3: absent"]
 B --> C["Store value 3 at index 0"]
 C --> D["At index 1, need 3: found earlier index 0"]
 D --> E["Return positions 0 and 1"]
 E --> F["If input ended after index 0, no pair existed"]
 F --> G["Storing before querying would wrongly reuse one position"]
```

</details>

[Editable diagram source](diagrams/earlier-complement-query.mmd).

## Worked trace

For [3,2,4], target six, j=0 requests three and misses, then stores 3 at zero. j=1 requests four and misses, then stores 2 at one. j=2 requests two and finds index one. Return (1,2). The map is not iterated, so HashMap's unspecified iteration order cannot change this answer.

For [2,2,3], target five, both early twos are possible partners of the final three. putIfAbsent keeps position zero, giving (0,2). Replacing it with put would give (1,2), still valid for any-pair existence but wrong for this stated earliest-first-among-equal-second policy.

## Numeric safety

Two int values can only sum within [-4294967296,4294967294]. An arbitrary long target outside that interval cannot match and is rejected before subtraction. For a target inside it, target-current lies inside [-6442450943,6442450942], so long subtraction is safe. A complement outside int cannot equal any input value. Only narrow after checking both int bounds. Merely assigning an overflowing int expression to long is not a repair.

## Cost and tradeoffs

The scan does at most n lookups and n conditional insertions, storing at most d distinct values. With proper hash dispersion, Java's basic operations support expected O(n) total time. Auxiliary space is O(d), up to O(n), including keys, entries and backing capacity. Basic-operation constant time is conditional, not a universal worst-case guarantee. Boxing and map capacity also exist even though the asymptotic analysis counts entries.

A match among the first two values needs constant scan work. An impossible target returns before map creation. A successful example cannot prove a constant worst case; no-answer input can scan all n values. The returned Optional and index record are constant-size output.

## Variants and failure conditions

If only existence is needed, an earlier-value set can suffice. If every index pair is needed, keep all earlier positions or account for frequencies and potentially quadratic output. For an exact pair count, store multiplicities and add the number of earlier complements, taking care with a wider count. These are different output contracts, not features promised by this helper.

For a lexicographically first pair, the first successful second endpoint is not sufficient. [1,2,3,4], target five, returns (1,2) here but lexicographic order would prefer (0,3). A global best-pair scan needs changed update logic and proof. A streaming input can use earlier-state lookup, but returning an actual value from the past still requires retained state. A strict constant-space requirement rules out this map when d can grow with n.

## Common mistakes

Inserting before querying reuses the current position. Overwriting duplicates changes the tie guarantee. A plain set cannot return an earlier index. int complement subtraction can wrap. Narrowing a huge complement before checking bounds creates false matches. Sorting first and then reporting the map's new coordinates loses original identity. Prefix sums solve contiguous totals, not this individual-element equation.

## Practice and revision

Practice [Two Sum](../problem-sets/two-sum.md) with the current original-index contract. The [Pair Sum source note](../04-arrays/notes/15-pair-sum.md) includes the complete class, exact demo, BigInteger-oracle tests and dependency-explicit local judge checks. No online acceptance is claimed.

Ask what the key represents, what the value represents, and which positions are eligible before every query. If the answers are an earlier element, its earliest index, and only positions before j, the distinct-position proof follows directly.

Related: [frequency counting](frequency-counting.md), [prefix frequency map](prefix-sum-frequency-map.md), [sorted pair pattern](two-pointers.md), [pair choice comparison](../comparisons/pair-two-pointers-vs-hashmap.md), [root](../README.md). Java 17 HashMap qualifies hash costs; [integer operations](https://docs.oracle.com/javase/specs/jls/se17/html/jls-4.html) govern promotion and overflow. Official [Two Sum](https://leetcode.com/problems/two-sum/description/) governs the narrower judge problem.
