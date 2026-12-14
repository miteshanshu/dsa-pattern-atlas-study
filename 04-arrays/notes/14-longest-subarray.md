# Longest Subarray

I first ask what makes a range valid. The word longest asks for a maximum length, but it does not say whether the range must have a target sum, equal counts, a small zero budget, or some other property. Those questions can have different answers on the same array.

The original source maps this row to **Sliding Window (when valid); Prefix Sum + HashMap**. The qualifier matters. This note uses longest exact-sum ranges to compare the two mapped approaches, then practices equal binary counts and an at-most-zero budget separately. It does not claim that one window solves every longest-range question.


![Diagram: 14 longest subarray](../diagrams/14-longest-subarray.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Longest contiguous range: first name its validity rule"] --> B["Exact sum with signed values"]
 B --> C["Earlier prefix = current prefix minus target"]
 C --> D["Maximize length: keep earliest matching boundary"]
 D --> E["Nonnegative exact sum is a separate valid window case"]
 E --> F["At most k zeros has another monotone rule"]
 F --> G["Neither window rule follows from the word longest alone"]
```

</details>

[Editable diagram source](../diagrams/14-longest-subarray.mmd).

## Why these approaches exist

A baseline tries every contiguous range. For each start, extend its end while maintaining the sum. Once a range has the target sum, compare its length with the best length. This is easy to check, but it still visits n(n+1)/2 nonempty ranges.

A prefix map avoids revisiting every possible start. Once the current prefix is known, a target equality tells me the exact earlier prefix value I need. For a fixed ending boundary, its earliest occurrence gives the longest candidate. A nonnegative window removes a different kind of repeated work: an overshot start can never become useful later, so it can be discarded permanently. That second argument fails with arbitrary signs.

These are alternatives justified by different facts. Sorting is not a repair for negative values. It changes adjacency and therefore changes the subarrays being searched.

## Prerequisites and exact contract

Read [array traversal](01-array-traversal.md), [Maximum Subarray Sum](12-maximum-subarray-sum.md), [Subarray Sum Equals K](13-subarray-sum-equals-k.md) and [Prefix Sum](../../patterns/prefix-sum.md). Be comfortable with a half-open range: [left,right) contains left through right-1, and its length is right-left.

The compiled LongestTargetRanges class accepts an int array and a long target. Null is rejected. It returns a Range with startInclusive and endExclusive and leaves the input unchanged. Only nonempty matches qualify. If none exists, including empty input, the result is (0,0). Among equal maximum lengths, the earlier start wins. Once length and start are fixed, the end is fixed too.

The general running-sum, prefix-pair and earliest-prefix methods accept arbitrary int values. The window method first checks every value is nonnegative and rejects the whole input if any negative appears. It performs that check even if the target is negative. A negative target on a valid nonnegative input has no answer. These general helper contracts are distinct from the narrower official binary practice domains below.

## Quadratic running sums

Choose each start. Set sum to zero, then extend an inclusive last index from start to n-1. Add only its newly included value. If sum equals the target, the candidate is [start,last+1). Keep it when longer, or when equally long with an earlier start. Every nonempty range has exactly one such start/last pair, proving that all candidates are considered.

This performs exactly n(n+1)/2 additions, so time is Theta(n^2), including already sorted or all-zero arrays. Live extra state is O(1). The implementation may allocate replacement immutable Range records as better candidates arrive. Those allocations do not change constant peak algorithm state, but cumulative allocation is not claimed to be zero. No copied subarray is needed.

For [1,-1,5,-2,3] and target three, start zero reaches sums one, zero, five, three and six. The fourth extension gives [0,4), length four. At start four, the singleton three also matches but is shorter. Do not stop when sum first exceeds the target: five was repaired by minus two.

## A prefix table is still only a baseline

Let P[0]=0 and P[r] be the sum of the first r items. Then [left,right) has sum P[right]-P[left]. Build a long table with n+1 entries and check each pair left<right. This gives another Theta(n^2) algorithm, with Theta(n) auxiliary storage. Constant-time range queries do not remove the quadratic number of queried pairs.

The implementation checks n+1 with Math.addExact before allocation. An unrepresentable buffer length throws ArithmeticException; insufficient memory can fail earlier. The streaming map does not allocate that prefix table, but its own distinct-prefix storage can still be linear.

## Keep the earliest matching prefix

Rearrange the target equation into P[left]=P[right]-target. At each new ending boundary, ask a map for the earliest previous boundary with that value. If it exists, subtract the boundary indices to get a length. Store the current prefix only if it was not seen earlier.

Initialize prefix zero at boundary zero. Consume item i to reach boundary i+1, query prefix-target, then record prefix at i+1 with putIfAbsent. The seed lets a matching range start at index zero. Querying before insertion keeps starts strictly earlier than the ending boundary, especially when target is zero.

The map value must be an earliest boundary, not a frequency or latest boundary. With four zeros and target zero, every boundary has prefix zero. Keeping boundary zero yields the full length four. Overwriting it with the latest position reduces each future candidate to a singleton. A frequency would count ten ranges rather than return the longest one.

### Invariant and proof

Before item i, prefix equals P[i], and the map stores the earliest boundary for each prefix value among boundaries zero through i. Best is the preferred longest match ending at or before i. This holds initially with only boundary zero and no nonempty answer.

After reading item i, every newly completed candidate ends at i+1. Target equality requires an earlier boundary with prefix P[i+1]-target. Among all matching earlier boundaries, the earliest one maximizes length. No later occurrence of the same value can improve it, so one stored boundary is enough. Compare that candidate with best using the stated tie rule.

Only then insert the current boundary if absent. An existing earlier boundary continues to dominate the current one for every future ending boundary. The invariant is restored. The scan consumes one item per step and, at termination, every possible ending boundary has been checked.


![Diagram: longest earliest boundary](../diagrams/longest-earliest-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 1, -1, 5, -2, 3; target 3"] --> B["Start boundary 0: prefix 0 first seen here"]
 B --> C["Boundary 1: prefix 1; need -2, absent"]
 C --> D["Boundary 2: prefix 0; need -3, absent"]
 D --> E["Keep prefix 0 at boundary 0, not boundary 2"]
 E --> F["Boundary 3: prefix 5; need 2, absent"]
 F --> G["Boundary 4: prefix 3; need 0 at boundary 0"]
 G --> H["Range 0 to 4 has sum 3 and length 4"]
 H --> I["Boundary 5: prefix 6; need 3 at boundary 4"]
 I --> J["Length 1 does not beat length 4"]
```

</details>

[Editable diagram source](../diagrams/longest-earliest-boundary.mmd).

### Full trace

For [1,-1,5,-2,3], target three, start with {0:0}, prefix zero and best (0,0). Boundary one has prefix one and needs minus two, absent, so record 1:1. Boundary two has prefix zero and needs minus three, absent. Keep 0:0 rather than writing 0:2.

Boundary three has prefix five and needs two, absent, so record 5:3. Boundary four has prefix three and needs zero. Earliest zero is boundary zero, giving [0,4), length four. Record 3:4. Boundary five has prefix six and needs three, first at boundary four, giving [4,5), length one. The answer stays [0,4). HashMap iteration order is irrelevant; the written trace order is only for reading.

## When a nonnegative window is valid

For nonnegative values, adding an item cannot lower a sum. If the current sum exceeds the target, retaining that start and adding more items can never repair it. Remove its leftmost value and advance left. Repeat while the sum is too large. Each discarded start is permanently unable to form an exact-target range with this or any later end.

After shrinking, the current start is the earliest start not ruled out by overshoot. If the sum equals the target and the window is nonempty, this is the longest candidate for the current end. If it is smaller, removing nonnegative values cannot raise it to the target, so wait for the next right item. Both pointers only move forward.

Do not shrink on equality. Leading zeros are real positions that increase length without changing sum. With [0,1,0,2,0], target three, the candidate [0,4) grows to [0,5) when the final zero arrives. Removing the first zero on equality would lose the preferred start. With all zeros and target zero, the full array is the longest match. After a positive value is removed for target zero, the window may be empty; the nonempty guard prevents treating that as a matching range.


![Diagram: nonnegative zero plateau](../diagrams/nonnegative-zero-plateau.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values 0, 1, 0, 2, 0; target 3"] --> B["left 0; read zero, sum 0"]
 B --> C["Read 1 then zero: sum 1; retain left 0"]
 C --> D["Read 2: sum 3; candidate 0 to 4, length 4"]
 D --> E["Equality does not remove leading zero"]
 E --> F["Read final zero: sum 3; candidate 0 to 5, length 5"]
 F --> G["Shrinking on equality would discard the longest start"]
```

</details>

[Editable diagram source](../diagrams/nonnegative-zero-plateau.mmd).

The signed counterexample is [3,-2], target one. Shrinking after reading three discards its start. The next value would have repaired the full range to one, but the start cannot be recovered. Nonnegativity is a sufficient condition for this exact-sum window, not a claim that every problem containing negatives forbids all possible windows. Other predicates need their own proofs.

## Complete compiled Java

The class below contains both quadratic baselines and both mapped alternatives. It is compiled independently of this Markdown, with normal Java 17 imports and a tested immutable result record.

```java
package atlas.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Nonempty exact-sum ranges; (0,0) means none. Equal lengths prefer earlier starts. */
public final class LongestTargetRanges {
  private LongestTargetRanges() {}

  public record Range(int startInclusive, int endExclusive) {
    public int length() {
      return endExclusive - startInclusive;
    }
  }

  private static Range better(Range best, int start, int end) {
    int length = end - start;
    if (length > best.length() || (length == best.length() && start < best.startInclusive())) {
      return new Range(start, end);
    }
    return best;
  }

  public static Range byRunningSums(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    for (int start = 0; start < values.length; start++) {
      long sum = 0;
      for (int end = start; end < values.length; end++) {
        sum += values[end];
        if (sum == target) best = better(best, start, end + 1);
      }
    }
    return best;
  }

  public static Range byPrefixPairs(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    long[] prefix = new long[Math.addExact(values.length, 1)];
    for (int i = 0; i < values.length; i++) prefix[i + 1] = prefix[i] + values[i];
    Range best = new Range(0, 0);
    for (int end = 1; end < prefix.length; end++) {
      for (int start = 0; start < end; start++) {
        if (prefix[end] - prefix[start] == target) best = better(best, start, end);
      }
    }
    return best;
  }

  public static Range byEarliestPrefix(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    Range best = new Range(0, 0);
    // Every int-array subarray sum lies in this bound. It also makes subtraction safe.
    long minimum = (long) values.length * Integer.MIN_VALUE;
    long maximum = (long) values.length * Integer.MAX_VALUE;
    if (target < minimum || target > maximum) return best;
    Map<Long, Integer> earliest = new HashMap<>();
    earliest.put(0L, 0);
    long prefix = 0;
    for (int i = 0; i < values.length; i++) {
      prefix += values[i];
      Integer start = earliest.get(prefix - target);
      if (start != null) best = better(best, start, i + 1);
      // Boundary indices, not element indices. A later equal prefix cannot improve length.
      earliest.putIfAbsent(prefix, i + 1);
    }
    return best;
  }

  public static Range byNonnegativeWindow(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    for (int value : values) {
      if (value < 0) throw new IllegalArgumentException("nonnegative values required");
    }
    Range best = new Range(0, 0);
    if (target < 0) return best;
    int left = 0;
    long sum = 0;
    for (int right = 0; right < values.length; right++) {
      sum += values[right];
      while (left <= right && sum > target) sum -= values[left++];
      // Keep leading zeros on equality: removing them would lose the longest candidate.
      if (sum == target && left <= right) best = better(best, left, right + 1);
    }
    return best;
  }
}
```

## Costs, arithmetic and input size

Running sums use Theta(n^2) time and constant live state. Prefix pairs use Theta(n^2) time and Theta(n) storage. Earliest prefixes use expected O(n) time with O(n) map entries under suitable hash dispersion. That is not an unconditional worst-case linear guarantee. An impossible target outside the conservative feasible bound returns after null/length checks without scanning the values. Otherwise every item is consumed.

The nonnegative window validates the whole array and then scans it. Right advances n times and left at most n times across the entire nested loop, not n times per right position. Time is Theta(n) for valid inputs, including already impossible negative targets after validation, and peak auxiliary state is O(1). Validation is part of the algorithm cost, not an uncounted free pass.

Any sum of at most n int values lies between `n*Integer.MIN_VALUE` and `n*Integer.MAX_VALUE` and fits long for an int-sized array. Prefix-pair subtraction equals an actual contiguous range sum, so it fits too. The earliest-prefix method accepts an arbitrary long target. It first rejects targets outside that conservative interval. Inside it, the greatest possible magnitude of prefix-target is at most `n*(2^32-1)`, still below Long.MAX_VALUE when `n<=2^31-1`. Thus the subtraction cannot wrap. Being inside the bound does not prove attainability: [2,2] still cannot sum to three.

A range length never exceeds n and fits int. Balance in the binary practice also stays between minus n and n. Large zero inputs stress storage differently: the earliest-prefix map needs only one key, while an input with distinct prefixes may need n+1. These are input-dependent storage cases within the O(n) worst-case bound.

## Practice by difficulty

Both selected practices are Medium and free in the official statements checked on 23 November 2026. [Contiguous Array, 525](../../problem-sets/contiguous-array.md) practices earliest repeated balance. [Max Consecutive Ones III, 1004](../../problem-sets/max-consecutive-ones-iii.md) practices a monotone at-most-zero budget. Each has increasing hints, two complete compiled methods, proof, trace, edge cases and local ordinary-instance example checks.

No Easy or Hard problem is inserted only to fill a label. Maximum Size Subarray Sum Equals k, 325, is paid-only in the checked official response and its full statement was unavailable, so it is not presented here as verified free practice. The generic exact-sum example above is fully explained and independently tested without claiming a judge submission.

## Runnable example and independent checks

Run `mvn -pl 04-arrays -am verify`, then `java -cp 04-arrays/target/classes atlas.arrays.LongestRangesDemo` from the repository root. The [demo](../src/main/java/atlas/arrays/LongestRangesDemo.java) prints:

```text
Range[startInclusive=0, endExclusive=4]
Range[startInclusive=0, endExclusive=4]
Range[startInclusive=0, endExclusive=5]
Range[startInclusive=0, endExclusive=3]
Range[startInclusive=0, endExclusive=2]
Range[startInclusive=0, endExclusive=3]
2
4
Range[startInclusive=0, endExclusive=0]
```

The first two records agree on the signed example. The next two retain zero positions in valid nonnegative windows. The next signed range is the overshoot counterexample. Then all zeros yield the full length, followed by the two distinct binary-practice answers and an impossible-target no-answer record.

[Tests](../src/test/java/atlas/arrays/LongestRangesTest.java) use an independent BigInteger rescan oracle for exact-sum ranges. Exhaustive ternary signed and nonnegative inputs, independent binary-count rescans, seeded full-int values and selected actual sums check correctness without relying on the optimized map as its own oracle. Separate cases cover null, empty/no-match, singleton, ties, leading zeros, repeated prefixes, long totals, arbitrary long targets, whole-input domain checks and official 100000-item limits. Baselines are tested on small inputs; optimized methods handle the large cases. Passing these tests is not an online acceptance claim.

## Mistakes and interview checks

A later equal prefix is not a better representative for length. A frequency is not an index. Boundary zero is not an empty returned match. Shrinking an exact-sum window on equality loses zeros. Shrinking a signed exact-sum window on overshoot can lose recoverable starts. Counting only inner while iterations per outer step exaggerates its total work, while ignoring whole-input validation understates it.

**Why not always use the map?** It handles signed exact sums, but nonnegative inputs admit a deterministic linear window with constant auxiliary storage. The chosen validity predicate and memory budget decide.

**Why is the earliest index enough?** For a fixed end and needed prefix value, all candidate lengths subtract their start boundary from the same end. The smallest boundary dominates all later equal-prefix boundaries.

**Is target zero special?** The algebra is unchanged, but it exposes incorrect insertion order and empty-window handling. Several repeated zero prefixes are legitimate earlier positions.

**Can an all-negative input have an answer?** Yes. The signed baseline and map support it. The nonnegative window deliberately rejects it rather than silently returning a guess.

**Does sorted input help?** Not by itself. Sorting a source array changes adjacency, and a sorted signed sequence still lacks the nonnegative overshoot proof.

## Revision and related choices

First name the validity rule and output objective. For signed exact sums and longest length, use cancellation plus earliest boundaries. For nonnegative exact sums, prove overshoot is irreversible and retain zeros on equality. For zero budgets, restore an inequality rather than search for an exact sum. Keep range boundaries and input contracts explicit.

Read the [earliest-prefix guide](../../patterns/earliest-prefix-boundary.md), [conditional-window guide](../../patterns/monotone-valid-window.md), [decision comparison](../../comparisons/longest-window-vs-earliest-prefix.md) and [recognition example](../../worked-examples/recognise-longest-range-contract.md). Compare the earlier [counting guide](../../patterns/prefix-sum-frequency-map.md) and [maximum-sum comparison](../../comparisons/prefix-minimum-vs-prefix-frequency.md). Later dedicated sliding-window, HashMap and Prefix Sum source topics remain separate unfinished work; this row does not complete them by mention.

Sources: official [525](https://leetcode.com/problems/contiguous-array/) and [1004](https://leetcode.com/problems/max-consecutive-ones-iii/), Java 17 HashMap and Math, [longest-sum educational derivation](https://www.geeksforgeeks.org/dsa/longest-sub-array-sum-k/) and [USACO window discussion](https://usaco.guide/gold/sliding-window). The educational exact-sum page has a wrong number in one example explanation; the independent tests verify the arithmetic rather than copying that sentence. No source implementation is copied.
