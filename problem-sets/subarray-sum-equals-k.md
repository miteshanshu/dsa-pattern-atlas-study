# Subarray Sum Equals K

The compiled [SubarraySumPractice helper](../04-arrays/src/main/java/atlas/arrays/SubarraySumPractice.java) depends on [TargetSubarrays](../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java). The [independent tests](../04-arrays/src/test/java/atlas/arrays/TargetSubarraysTest.java) check both the generic and required-result contracts.

## Verified problem and input

[Official problem](https://leetcode.com/problems/subarray-sum-equals-k/description/), Medium 560, free. Given an integer array and target k, return the number of contiguous nonempty subarrays whose sum is k. Original positions distinguish ranges. This is a count, not a list of ranges and not their greatest length.

The official array has 1 to 20,000 positions. Each value lies from -1000 through 1000; k lies from -10,000,000 through 10,000,000. Negative values are allowed. These details decide the pattern. I cannot justify a monotone sum window by assuming positives that the statement never promised.

The Java entry is an ordinary instance method `public int subarraySum(int[] nums, int k)`. The compiled teaching helper uses static methods in `SubarraySumPractice` and an explicit `TargetSubarrays` dependency. Two local ordinary-instance adapters preserve the official signature and pass both official examples each. This verifies those adaptations locally; no online submission or acceptance is claimed.

## Understand the examples

For `[1,1,1]`, k=2, the matches are positions `[0,2)` and `[1,3)`. They have the same sequence of values but different boundaries, so the output is two. A set of resulting arrays would answer a different question.

For `[1,2,3]`, k=3, the matches are `[0,2)` and `[2,3)`, again two. Matching ranges need not have equal length. The nonempty condition excludes every pair of identical boundaries, even when k is zero.

On the additional signed example `[1,-1,0]`, k=0, the output is three. This example is useful because it exposes repeated prefixes and more than one valid start for the same ending boundary. It is an independently chosen teaching example, not a third official example.

## Increasing hints

### Hint 1, state what identifies one answer

A start and an ending boundary identify a contiguous range. Try every pair with start<end and count an equality. Do not stop at the first answer or deduplicate equal-valued ranges.

### Hint 2, remove repeated work for one start

Keep the start fixed and extend a running sum one position at a time. Each extension adds only the new item. This removes the rescan of the whole range but still examines quadratically many ranges.

### Hint 3, use boundaries instead of rescanning

Define P[0]=0 and P[r] as the first r items' sum. Then the sum of `[left,right)` is P[right]-P[left]. Rearrange equality with k and ask which earlier prefix value is needed.

### Hint 4, decide the map value and update order

For a fixed right boundary, every earlier occurrence of prefix-k gives another valid range. Store frequencies, seed zero once, query before recording the current prefix, and add the entire frequency rather than one.

## Baseline and its invariant

The quadratic `byRunningSums` helper visits each possible start. For that start it initializes sum to zero, then extends right one item at a time. After each addition, sum is exactly the range beginning at that start and ending at the current item. Equality increments the answer.

Every nonempty range has a unique start and last item, so it is considered once. The method takes Theta(n^2) time because it performs n+(n-1)+...+1 extensions. Extra state is O(1). It is a useful baseline for a small oracle but does not exploit shared prefix information across different starts.

There is no safe `sum>k` break for the official signed domain. On `[3,-2]`, k=1, discarding start zero after sum three loses the later valid range. Continuing after a match also matters: a later zero can create another range with the same sum.

The more literal cubic rescan and the copied-prefix quadratic variant are taught in the [source note](../04-arrays/notes/13-subarray-sum-equals-k.md). Neither is described as an optimized linear solution.

![Diagram: target sum signed window failure](diagrams/target-sum-signed-window-failure.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Signed values 3, -2; target 1"] --> B["Read 3: sum exceeds target"]
 B --> C["A nonnegative-window rule removes start 0"]
 C --> D["Next item -2 would repair full range to 1"]
 D --> E["Discarded start cannot be recovered"]
 E --> F["Prefix map keeps its earlier boundary instead"]
```

</details>

[Editable diagram source](diagrams/target-sum-signed-window-failure.mmd).

## Frequency-map solution

Maintain current prefix as a long, total count as a long, and `Map<Long,Long>` of earlier prefix frequencies. Initially prefix=0, count=0 and earlier[0]=1.

For each item, add it to prefix. Needed earlier value is prefix-k. Add earlier.getOrDefault(needed,0) to count. Then increase earlier[prefix]. This is exactly the boundary algebra, with the map representing all eligible earlier boundaries.

A Boolean tells me whether one value exists but not how many starts it represents. A latest-position map loses older starts. An earliest-position map is useful for a longest-range question, not this total-count question. The required output decides which summary preserves enough information.

## Why the solution is correct

Before processing index i, the map represents all prefix boundaries from zero through i, while count includes matches ending at boundaries at most i. After adding the next item, the current prefix is P[i+1]. A new matching range must end at i+1, and its start must have prefix P[i+1]-k. The map frequency is exactly the number of those starts.

Adding that frequency counts every new matching range and no other range. Recording P[i+1] afterward prepares the next iteration without admitting the current boundary as an empty start. The initial zero boundary lets a range begin at index zero. After every item, all possible right boundaries have been considered, so count is the total.

This proof works for positive, zero and negative items. It does not depend on prefix values increasing. Hashing is a way to retrieve equal prefix values, not a claim that those values are sorted.

## Dry run with repeated values

For `[1,1,1]`, k=2, start with `{0:1}`. Prefix one needs -1, contributing zero; record one. Prefix two needs zero, contributing one for `[0,2)`; record two. Prefix three needs one, contributing one for `[1,3)`. The total is two.

Now use `[0,0,0]`, k=0. At the first item the earlier zero frequency is one; contribute one and record a second zero boundary. At the next item contribute two; at the last contribute three. Total six equals the number of nonempty ranges, 3*4/2. If the map held only membership, the result would incorrectly be three.

If insertion came before lookup, the first zero would see frequency two and count an empty range. If the initial seed were missing, `[3]`, k=3 would return zero instead of one. These tiny cases isolate separate bugs.

## Complete Java and adapter boundaries

The full compiled `SubarraySumPractice` class delegates to the complete original `TargetSubarrays` implementation. Both complete classes are included so no missing logic must be guessed.

```java
package atlas.arrays;

/** Official 560 entry-point helpers; empty input is an explicit helper extension. */
public final class SubarraySumPractice {
  private SubarraySumPractice() {}

  public static int byRunningSums(int[] nums, int k) {
    return Math.toIntExact(TargetSubarrays.byRunningSums(nums, k));
  }

  public static int byPrefixFrequencies(int[] nums, int k) {
    return Math.toIntExact(TargetSubarrays.byPrefixFrequencies(nums, k));
  }
}
```

```java
package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Counts nonempty contiguous ranges without changing the input. */
public final class TargetSubarrays {
  private TargetSubarrays() {}

  public static long byRescanning(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int start = 0; start < values.length; start++) {
      for (int end = start; end < values.length; end++) {
        long sum = 0;
        for (int i = start; i <= end; i++) sum += values[i];
        if (sum == target) count++;
      }
    }
    return count;
  }

  public static long byRunningSums(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long count = 0;
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        if (sum == target) count++;
      }
    }
    return count;
  }

  public static long byPrefixPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long[] prefix = new long[Math.addExact(values.length, 1)];
    for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
    long count = 0;
    for (int end = 1; end < prefix.length; end++) {
      for (int start = 0; start < end; start++) {
        if (prefix[end] - prefix[start] == target) count++;
      }
    }
    return count;
  }

  public static long byPrefixFrequencies(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    // Besides rejecting impossible targets, this bound makes prefix - target safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return 0;
    Map<Long, Long> earlier = new HashMap<>();
    earlier.put(0L, 1L);
    long prefix = 0;
    long count = 0;
    for (int value : values) {
      prefix += value;
      // Query first: the current boundary cannot start a nonempty range ending here.
      count += earlier.getOrDefault(prefix - target, 0L);
      earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1);
    }
    return count;
  }
}
```

The import/package and production-class links make that dependency explicit.

The ordinary-instance adapter is a thin wrapper around one chosen helper method. It is not advertised as code that can be pasted alone into the judge without its dependency. Both wrappers were independently compiled against the production classes and checked on both official examples.

`Math.toIntExact` converts the long count to the required int result. At official maximum length, the largest possible answer is 20000*20001/2=200010000, which fits int. Beyond the official domain, the helper can receive a larger array, and checked conversion raises ArithmeticException rather than wrapping an unrepresentable count.

## Time, space and numeric limits

The map version has expected Theta(n) time under the HashMap hash-dispersion assumption. Each position performs a constant number of key operations, and no range list is built. Peak auxiliary space is O(n) because n+1 distinct prefix boundaries can have distinct values. An all-zero input uses one key but still requires a scan.

For official values, sums also fit int, but the generic implementation intentionally uses long keys and additions. It accepts full int-valued inputs and a long target, with a conservative impossible-target guard that makes prefix-target safe. The proof of that guard appears in the source note rather than silently relying on the narrower judge bounds.

The answer can grow quadratically while runtime stays expected linear. A frequency addition accounts for many ranges in constant expected map work; it does not enumerate them. Returning the count costs constant space. A solution asked to return all ranges would have a different output-size lower bound.

## Edge cases and common mistakes

Check a singleton match and nonmatch, all zeros, all negatives, a negative k, repeated equal prefixes, ranges beginning at zero, and values whose prefix exceeds int. Input remains unchanged. Null is rejected; empty input returns zero as a clearly labeled helper extension outside the official domain.

Do not count empty ranges at k=0. Do not put the current prefix before querying. Do not replace a stored frequency with one. Do not reset negative prefixes like Kadane. Do not sort, because contiguous original ranges would be lost. Do not use a set when multiplicity is the requested output.

The checked implementation and tests include 1,093 exhaustive ternary signed arrays through length six across seven targets, 1,500 seeded full-int arrays with both random and real-range targets, long extreme targets, 65,536 zeros for a beyond-int answer, and official maximum shapes. The independent reference sums every range with BigInteger, rather than reusing the same prefix identity as the method under test.

## Interview follow-ups

**Why query before insert?** The map must contain strictly earlier boundaries. At target zero, querying after insertion includes the current boundary and counts an empty range.

**Why not use the smallest prefix?** The smallest prefix finds the greatest possible sum. An exact target needs one particular earlier prefix value, and all its occurrences.

**Can I return one range?** Yes, with a position map and a separately stated choice policy. That is a different output contract. The counting frequency does not preserve all positions.

**Could sliding window work if all entries were nonnegative?** A separately proved at-most difference can count exact sums, including zeros. The [binary practice](binary-subarrays-with-sum.md) shows that restricted case. The signed official domain does not supply its monotonicity.

Return to the [source note](../04-arrays/notes/13-subarray-sum-equals-k.md), [mapped pattern](../patterns/prefix-sum-frequency-map.md), [Arrays](../04-arrays/README.md) and [repository root](../README.md).
