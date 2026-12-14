# Subarray Sum Equals K

Read the compiled [TargetSubarrays class](../src/main/java/atlas/arrays/TargetSubarrays.java), its [independent tests](../src/test/java/atlas/arrays/TargetSubarraysTest.java), the [official 560 helper](../src/main/java/atlas/arrays/SubarraySumPractice.java) and the [binary variants](../src/main/java/atlas/arrays/BinarySumCounts.java) alongside this explanation.

## Central idea

I need to count contiguous, nonempty ranges whose sum is exactly a target. This is not the largest sum, the first matching range, or the longest matching range. Every valid pair of boundaries contributes one answer. Two ranges with identical values still count separately when their positions differ.

For `[1,-1,0]` and target zero, the answers are `[0,2)`, `[0,3)` and `[2,3)`. Their lengths are two, three and one. Returning one matching interval, or remembering only whether a prefix value appeared, loses answers.

The original source maps this row to **Prefix Sum + HashMap**. The prefix part turns a range sum into a difference of boundaries. The map part counts earlier boundaries with the needed value. Both parts matter. A prefix table alone still leaves a quadratic pair search; a set remembers existence but not multiplicity.

![Diagram: 13 subarray sum equals k](../diagrams/13-subarray-sum-equals-k.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count nonempty contiguous ranges with exact target"] --> B["Signed values allowed: no monotone sum window"]
 B --> C["Prefix equation: earlier = current - target"]
 C --> D["Need every matching start: store frequencies"]
 D --> E["Seed zero once; query before insertion"]
 E --> F["Expected linear scan; linear map storage"]
```

</details>

[Editable diagram source](../diagrams/13-subarray-sum-equals-k.mmd).

## Why this combination exists

A direct solution lists every start and end and sums the items between them. The same positions are added repeatedly. A running sum for each start removes the innermost scan. A prefix table can answer each range sum in constant time, but there are still n(n+1)/2 ranges to inspect.

Instead of asking about each possible start separately, I fix the right boundary and ask how many earlier prefixes would give the target. Every earlier boundary with that prefix value is a valid start. One frequency lookup replaces a full search over earlier starts.

This is a counting use of algebraic cancellation. It is not the earlier maximum-subarray prefix-minimum scan. For a maximum, one smallest earlier prefix is enough. For exact target counting, a specific value matters, and every occurrence of that value matters.

## Prerequisites and contract

Read [array traversal](01-array-traversal.md), [Maximum Subarray Sum](12-maximum-subarray-sum.md), the [Prefix Sum guide](../../patterns/prefix-sum.md) and the separate [mapped counting guide](../../patterns/prefix-sum-frequency-map.md). Prefix arithmetic does not require positive values or sorted input.

The reusable `TargetSubarrays` class accepts an int array and a long target, rejects null and leaves the input unchanged. Empty input returns zero because it contains no nonempty ranges. Empty input is a helper extension, not part of the official 560 or 930 domains. The result is long because the count itself can exceed an int even when every array item is zero.

A range `[left,right)` contains indices left through right-1. Define P[0]=0 and P[r] as the sum of the first r items. Its sum is P[right]-P[left]. The empty prefix is a boundary before the first item, not an empty answer.

The copied prefix-pair baseline needs a buffer with n+1 positions. It uses checked addition for that buffer length; an unrepresentable length raises ArithmeticException before allocation. Available memory can of course be smaller. The streaming frequency method has no copied prefix array but can still require a map of n+1 distinct values.

## First approach, rescan every range

Choose a start, choose an inclusive last position at or after it, and add every item in that range from scratch. Compare the resulting long sum with the target and increment the count on equality. This lists every nonempty range exactly once.

There are Theta(n^2) boundary pairs and a range can have length Theta(n). More exactly, total additions are n(n+1)(n+2)/6, so time is Theta(n^3). The loops depend only on length, not on whether a match appears. Extra algorithm state is O(1). No early exit is valid after the first match because all matches are requested.

The implementation uses an inclusive last index strictly below n. This avoids incrementing an exclusive endpoint past Integer.MAX_VALUE in the theoretical maximum-length array model. The loop shape is part of the boundary reasoning, not only a formatting choice.

## Remove repeated summing

For each start, initialize a sum to zero. Move the last position right and add only its newly included item. The live sum then equals that start's current contiguous range. There are still n(n+1)/2 extensions, but each costs constant time. `byRunningSums` therefore takes Theta(n^2) time and O(1) extra space.

A copied prefix table is another quadratic baseline. Build n+1 long prefixes, then test every pair with left<right. Each difference gives a range sum without rescanning. `byPrefixPairs` takes Theta(n^2) time and Theta(n) auxiliary storage. It is useful for understanding boundary cancellation, but not a speed improvement over running sums when all pairs are enumerated.

Do not stop extending when the sum exceeds the target. For `[3,-2]` and target one, the first extension has sum three and the later extension has sum one. Negative values can repair an apparent overshoot. Similarly, a smaller current sum does not prove that only rightward growth can help.

## Turn equality into a lookup

Rearrange P[right]-P[left]=target into P[left]=P[right]-target. Before processing an ending boundary, a map stores the number of earlier boundaries with each prefix value.

Start with `{0:1}`. After adding the next input value to the current prefix, look up `prefix-target`. Add that stored frequency to the answer. Then insert the current prefix by increasing its frequency. The order is lookup first, insert second.

The current boundary cannot be its own earlier start because that would be a zero-length range. When target is zero, inserting first would count that empty range on every step. On a singleton `[0]`, correct output is one, not two. The initial zero entry is different: it is the real earlier boundary zero and correctly allows a range starting at the first item.

The map value is a frequency, not a latest position or a Boolean. On three zeros, earlier zero-prefix counts are one, two and three. Contributions are one, two and three, totaling six distinct nonempty ranges.

## Proof and invariant

Immediately before the item at index i is processed, prefix equals P[i]. The map contains exactly boundaries 0 through i, grouped by their prefix values, and count contains all matching nonempty ranges whose right boundary is at most i.

Add values[i], obtaining P[i+1]. Every range newly eligible at this step ends at boundary i+1. By prefix cancellation it matches exactly when its earlier boundary has prefix P[i+1]-target. The stored frequency is precisely the number of such earlier boundaries. Adding it counts all new matches, once each, and no older range again.

Only after that query do I record boundary i+1. The map now has exactly the boundaries needed by the next step. This reestablishes the invariant. Initialization records only P[0], with no completed nonempty ranges, so it holds before the first item. Each iteration consumes one item. After n steps every possible right boundary has been considered, proving the final total.

Repeated equal prefixes are not a duplicate to remove. They represent different positions and therefore different ranges. The invariant deliberately retains their counts.

## Detailed dry run

Use `[1,-1,0]`, target zero. The initial prefix is zero, count zero, earlier map `{0:1}`.

At index zero, prefix becomes one. Needed prefix is one, which has frequency zero. Count stays zero. Record one, giving `{0:1,1:1}`.

At index one, prefix becomes zero. Needed zero has frequency one, the initial boundary. Add one for `[0,2)`. Only now increase zero's frequency to two. Count is one.

At index two, prefix is still zero. Needed zero has frequency two, representing boundaries zero and two. They give `[0,3)` and `[2,3)`. Add two, obtaining three. Increase zero's frequency to three for possible later endpoints. The scan ends.

A map display may show keys in another order because HashMap has no iteration-order guarantee. The trace uses a readable order, not a promise about Java's printed map order. Correctness depends on key equality and counts, never iteration order.

![Diagram: 13 prefix boundaries](../diagrams/13-prefix-boundaries.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Values: 1, -1, 0; target 0"] --> B["Boundary 0: prefix 0; earlier zero count 1"]
 B --> C["Boundary 1: prefix 1; need 1; add 0"]
 C --> D["Record prefix 1 once"]
 D --> E["Boundary 2: prefix 0; need 0; add 1"]
 E --> F["Range 0..2; record zero count 2"]
 F --> G["Boundary 3: prefix 0; need 0; add 2"]
 G --> H["Ranges 0..3 and 2..3; final count 3"]
```

</details>

[Editable diagram source](../diagrams/13-prefix-boundaries.mmd).

## Java implementation

The complete compiled `TargetSubarrays` class contains all four methods and their required imports, constructor and input checks.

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

The implementation is independently authored for this atlas. Practice wrappers use the same checked class explicitly; they are not claimed to be standalone judge submissions.

The demo prints `3`, `3`, `3`, `3`, `2`, `4`, `15`, `1`, one value per line. The first four agree on the signed trace. The next values use official practice examples, and the final one demonstrates a sum beyond the int range with two int-valued inputs. The actual demo output is retained and checked against these lines.

## Arithmetic and complexity

For an int array of length n, every prefix and contiguous range sum lies between `n * Integer.MIN_VALUE` and `n * Integer.MAX_VALUE`. With n at most Integer.MAX_VALUE, each magnitude is below 2^62. A long safely stores those sums. Addition occurs in long, not in int followed by a late cast.

The generic target may be any long. Subtracting Long.MIN_VALUE from a positive prefix would overflow without a policy. Before scanning, the frequency method rejects a target outside that conservative feasible range. For targets inside it, the largest possible magnitude of prefix-target is at most `n * (2^32 - 1)`, still below Long.MAX_VALUE for int-sized n. This bound is deliberately broad; being inside it does not promise a matching range.

There are at most n(n+1)/2 nonempty ranges. That count is below 2^61 for int-sized n, so long also safely stores every answer and prefix frequency. Map frequencies must not silently use int if the generic boundary model is being claimed.

`byPrefixFrequencies` performs a constant number of lookups and updates per item, expected Theta(n) time under the HashMap dispersion assumption. Peak map storage is O(n); at most n+1 distinct prefix values exist. All-zero input has only one map key, but still n queries and an answer quadratic in n. A large answer does not mean the algorithm enumerates that many ranges.

The impossible-target guard can return after the null check and bound calculation in O(1), without reading all values. For targets not rejected by that guard, every item is read. HashMap operations do not carry an unconditional constant-time guarantee, so the expected bound is qualified. Returned storage is one long, O(1), separate from the map.

![Diagram: 13 long arithmetic](../diagrams/13-long-arithmetic.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input ints: 2147483647, 1"] --> B["Long prefixes: 0, 2147483647, 2147483648"]
 B --> C["Target 2147483648; needed earlier zero"]
 C --> D["One valid full range; int sum would wrap"]
 D --> E["All zeros length 65536: count 2147516416"]
 E --> F["Count also needs long; int wrappers convert exactly"]
```

</details>

[Editable diagram source](../diagrams/13-long-arithmetic.mmd).

## Recognition and pattern choice

Choose this combination when a contiguous sum must equal an exact target, signed items are allowed, and all matching ranges must be counted. Use the algebra to identify the needed earlier prefix, then decide what metadata is required. Existence needs presence; count needs frequency; longest length needs the earliest eligible position. These are different map meanings.

A nonnegative exact-sum count can also use atMost(target)-atMost(target-1), with a separately proved monotone window. The binary practice demonstrates that restriction. The signed source contract does not inherit that proof. Nor is a single `if sum==target` per right endpoint enough when zeroes allow several valid starts.

Sorting destroys the original contiguous ranges. Kadane discards prefix information that exact target counting needs. A prefix-minimum scan solves a maximum, not an exact equality count. The comparison and root recognition guide make these decisions explicit rather than choosing from the word subarray alone.

## Edge cases and mistakes

Empty input yields zero; a singleton equal to the target yields one. Target zero must not include empty ranges. Repeated prefixes must retain multiplicity. Negative targets and all-negative input are valid. Zero-filled input produces a triangular answer. Integer.MAX_VALUE followed by one must not wrap to Integer.MIN_VALUE.

Do not omit the initial boundary, insert before querying, overwrite a frequency with one, or store only one matching start. Do not reset the prefix sum when it becomes negative. The prefix is the sum from the original beginning, not a promising current window. Do not mutate or sort the input as an incidental preprocessing step.

The practice int-return wrappers use Math.toIntExact. Official bounds make their correct answers fit int. Inputs beyond those official lengths are helper extensions and can raise ArithmeticException if a valid long count cannot fit the required return type. They do not silently wrap it.

## Verified practice

[Subarray Sum Equals K](../../problem-sets/subarray-sum-equals-k.md), official Medium 560, is the direct signed formulation. It compares running sums with the frequency map and gives increasing hints before full code.

[Binary Subarrays With Sum](../../problem-sets/binary-subarrays-with-sum.md), official Medium 930, keeps the exact count but restricts the input to zero and one. It compares a map, a dense prefix-frequency array and the conditional at-most window difference. It teaches why a different domain can justify a different tool without changing the answer being counted.

Both selected practices are Medium. An unrelated Easy or Hard problem is not added to fill a difficulty label. CSES Subarray Sums II is an additional verified external formulation with larger signed arithmetic bounds, not another claimed online solution. Later repeated atlas rows remain separately unfinished.

## Revision and interview questions

**Why does one lookup count several answers?** Every stored occurrence represents a different earlier boundary, and each forms a different range ending now. The algebra identifies their common prefix value without losing those positions' multiplicity.

**Why does seeding zero not count an empty range?** It records the earlier boundary before the array. A query happens only after at least one item has been consumed. The current boundary is inserted after that query.

**Can I replace the map with a set?** Only if I change the question to existence. On three zeros, a set would report one matching value per endpoint instead of contributions one, two and three.

**Why not use sliding window for signed values?** Removing or adding a signed item can move the sum in either direction. A discarded start may later become valid. `[3,-2]`, target one, is a short counterexample.

**What changes for longest length?** Store the earliest index for each prefix rather than its frequency, with a separate tie and eligibility policy. That belongs to the next original row and is not completed here.

**Why long for both keys and values?** Prefix sums can exceed int. Frequencies and the total count also have their own size bounds. Wide sums alone do not prevent answer overflow.

## Related material

Return to the [Arrays chapter](../README.md), [repository root](../../README.md), [mapped counting guide](../../patterns/prefix-sum-frequency-map.md), [Prefix Sum](../../patterns/prefix-sum.md), [Maximum Subarray Sum](12-maximum-subarray-sum.md), [comparison](../../comparisons/prefix-minimum-vs-prefix-frequency.md) and [pattern recognition](../../PATTERN-RECOGNITION.md). The next original source row, Longest Subarray, stays unfinished until its own complete review.
