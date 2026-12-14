# Binary Subarrays With Sum

The compiled [BinarySumCounts class](../04-arrays/src/main/java/atlas/arrays/BinarySumCounts.java) uses [TargetSubarrays](../04-arrays/src/main/java/atlas/arrays/TargetSubarrays.java) for its map and running-sum helpers. Its [independent tests](../04-arrays/src/test/java/atlas/arrays/BinarySumCountsTest.java) check all four methods and validation.

## Verified problem and domain

[Official problem](https://leetcode.com/problems/binary-subarrays-with-sum/description/), Medium 930, free. Given a binary array and a goal, count its nonempty contiguous subarrays whose sum equals the goal. The frontend number is 930; the official internal question identifier is 966. These are not two different problems.

The array has 1 to 30,000 positions. Each value is zero or one, and goal lies from zero through n. The ordinary-instance Java entry is `public int numSubarraysWithSum(int[] nums, int goal)`. Four local adapters preserve that signature with explicit production-class dependencies; each passes both official examples. No online submission or acceptance is claimed.

This problem has the same boundary-counting objective as [Subarray Sum Equals K](subarray-sum-equals-k.md), but its restricted values allow two additional implementations. A dense prefix table works because every prefix lies in [0,n]. A monotone sum window works because extending adds a nonnegative value and removing from the left cannot increase the sum. Neither fact is true for arbitrary signed arrays.

## Examples and what they count

For `[1,0,1,0,1]` and goal two, the output is four. The ranges are `[0,3)`, `[0,4)`, `[1,5)` and `[2,5)`. Leading or trailing zeros create different boundaries without changing a sum. Counting just one match per ending index misses some of them.

For five zeros and goal zero, every nonempty range matches. There are 5+4+3+2+1=15. Zero is not an exceptional non-answer, and the solution must not require a positive goal. It must still exclude empty ranges.

As another teaching example, `[0,0,1,0,0]` has nine ranges of sum one. The one must be included; there are three choices of start at or before it and three choices of ending boundary at or after it. This example explains multiplicity, not a new rule that should replace the general algorithm.

## Increasing hints

### Hint 1, keep the exact same baseline

List every start and extend a running sum through every later position. Count equality. This works for zeros as well as ones and gives a clear small-input reference.

### Hint 2, reuse prefix cancellation

For an ending prefix P, every earlier prefix equal to P-goal contributes one range. Equal prefix values can occur repeatedly because of zero items. Store their frequency and query before inserting the current prefix.

### Hint 3, inspect the key domain

A binary prefix starts at zero and increases by zero or one. Its value never exceeds n. A long frequency array indexed by prefix can replace the hash table, provided the whole binary contract is validated first.

### Hint 4, derive an alternative from two easier counts

For integer sums, exact(goal)=atMost(goal)-atMost(goal-1). In a nonnegative array, valid starts for an at-most ending window form a suffix of start positions. Keep the smallest valid left boundary and count every start between left and right.

## Baseline and general map

`byRunningSums` is Theta(n^2) time and O(1) auxiliary space after validation. It starts a sum at every left boundary and extends one position at a time. It counts every range once. The production helper retains the straightforward loop even though binary input would allow some early breaks; a clear independent baseline is useful for testing the faster methods.

`byPrefixFrequencies` delegates to the general signed prefix-frequency algorithm after validating every item as binary. Seed earlier[0]=1. For each new prefix, add earlier[prefix-goal], then increase earlier[prefix]. Expected time is Theta(n) under the HashMap dispersion assumption, with O(n) peak auxiliary storage.

The map method does not need binary monotonicity. It is included here so the differences are visible: the same algebra survives a wider signed domain, while dense indexing and the window proof need the narrower one.

## Dense prefix frequencies

Allocate a long array of n+1 frequency slots and initialize slot zero to one. Keep an int prefix because binary prefix values are between zero and n. For each item, add it to prefix. When prefix>=goal, the needed prefix is nonnegative, so add earlier[prefix-goal]. Then increment earlier[prefix].

For nonnegative goal, needed prefix cannot exceed the current prefix and hence cannot exceed n. The separate lower-bound check keeps indexing safe. Goals outside [0,n] return zero after full input validation. The input is not repaired, filtered or partially trusted.

Initialization of n+1 slots is Theta(n), not free. The scan is also Theta(n), so total time is deterministic Theta(n) after ordinary allocation, and extra storage is Theta(n). This removes expected hash operation assumptions but uses a dense table even when few prefix values occur. It is not constant-space merely because each lookup has a bounded index.

The buffer length uses Math.addExact(n,1). If the theoretical int-sized array length makes n+1 unrepresentable, it raises ArithmeticException instead of wrapping. Real available memory may impose an earlier allocation limit. Official n<=30000 is far inside the representable length range.

![Diagram: binary dense prefix counts](diagrams/binary-dense-prefix-counts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Binary values 1, 0, 1, 0, 1; goal 2"] --> B["Prefixes: 0, 1, 1, 2, 2, 3"]
 B --> C["Seed frequency slot 0 with 1"]
 C --> D["Boundary 3: prefix 2 needs 0; add 1"]
 D --> E["Boundary 4: prefix 2 needs 0; add 1"]
 E --> F["Boundary 5: prefix 3 needs 1; add 2"]
 F --> G["Total 4; slots 0..n suffice after binary validation"]
```

</details>

[Editable diagram source](diagrams/binary-dense-prefix-counts.mmd).

## At-most window invariant

Define atMost(L) as the number of nonempty ranges with sum at most L. For L<0, it is zero because every binary range has a nonnegative sum. That special case is necessary when goal is zero and the second call uses -1.

For a nonnegative L, extend right by one and add its item to sum. While sum>L, remove nums[left] and advance left. After this loop, `[left,right]` has sum<=L, or the range is empty with left=right+1. Every start from left through right is valid because removing nonnegative leading items cannot increase the sum.

Every start before left is invalid. Each was removed when its sum exceeded L; later nonnegative additions cannot make it valid again. Therefore the number of valid nonempty ranges ending at right is exactly right-left+1. Add that quantity as a long. Each right advances once and each left advances at most n times, so one at-most scan is Theta(n), not quadratic.

The invariant counts all valid starts, including several starts differing only by zeros. It does not increment only once when sum equals the goal. The two at-most scans partition integer sums into those at most goal-1 and the remaining exact goal layer.

## Why subtraction counts exactly

For a particular nonempty range, its integer sum is either at most goal-1, exactly goal, or greater than goal. A range in the first group contributes one to each at-most count and cancels. A range in the second contributes only to atMost(goal), leaving one. A range in the last contributes to neither. Summing that per-range identity proves the difference.

The arithmetic identity itself also holds for signed integer sums. What fails on signed input is this particular linear window for computing atMost, because sums no longer move monotonically. The implementation rejects nonbinary input rather than pretending the proof covers it.

For `[3,-2]` with an at-most limit one, throwing away the first item after sum three loses a later valid range whose total becomes one. A more subtle signed array can also break the claim that all starts between left and right are valid. Restricting the domain is part of correctness, not an incidental speed trick.

## Dry run of the window difference

Take `[1,0,1,0,1]`, goal two. For atMost(2), the numbers of valid ranges ending at indices zero through four are one, two, three, four and four. At the last step the sum becomes three, so remove the first one and leave left at one. The total is 14.

For atMost(1), the contributions are one, two, two, three and two. At index two the sum becomes two; removing the first one leaves left at one. At index four the sum again exceeds one, so remove the zero at one and the one at two, leaving left at three. The total is 10. Their difference is four, the exact required count.

On five zeros with goal zero, atMost(0) contributes one through five, totaling 15. atMost(-1) returns zero immediately. This avoids a shrinking loop that would otherwise keep trying to remove items from an impossible negative-limit window.

![Diagram: binary at most difference](diagrams/binary-at-most-difference.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Binary 1, 0, 1, 0, 1; exact goal 2"] --> B["At most 2: ending counts 1, 2, 3, 4, 4"]
 B --> C["Total 14"]
 C --> D["At most 1: ending counts 1, 2, 2, 3, 2"]
 D --> E["Total 10"]
 E --> F["Exact 2 = 14 - 10 = 4"]
 F --> G["Nonnegative values make removed starts stay invalid"]
```

</details>

[Editable diagram source](diagrams/binary-at-most-difference.mmd).

## Complete Java and validation policy

The full compiled `BinarySumCounts` class includes all four methods, the private atMost helper and complete validation.

```java
package atlas.arrays;

import java.util.Objects;

/** Binary-only variants. Every public method validates the whole input first. */
public final class BinarySumCounts {
  private BinarySumCounts() {}

  public static int byRunningSums(int[] nums, int goal) {
    validate(nums);
    return Math.toIntExact(TargetSubarrays.byRunningSums(nums, goal));
  }

  public static int byPrefixFrequencies(int[] nums, int goal) {
    validate(nums);
    return Math.toIntExact(TargetSubarrays.byPrefixFrequencies(nums, goal));
  }

  public static int byDensePrefixes(int[] nums, int goal) {
    validate(nums);
    if (goal < 0 || goal > nums.length) return 0;
    long[] earlier = new long[Math.addExact(nums.length, 1)];
    earlier[0] = 1;
    int prefix = 0;
    long count = 0;
    for (int value : nums) {
      prefix += value;
      if (prefix >= goal) count += earlier[prefix - goal];
      earlier[prefix]++;
    }
    return Math.toIntExact(count);
  }

  public static int byAtMostDifference(int[] nums, int goal) {
    validate(nums);
    if (goal < 0 || goal > nums.length) return 0;
    return Math.toIntExact(atMost(nums, goal) - atMost(nums, goal - 1));
  }

  private static long atMost(int[] nums, int limit) {
    if (limit < 0) return 0;
    int left = 0;
    int sum = 0;
    long count = 0;
    for (int right = 0; right < nums.length; right++) {
      sum += nums[right];
      while (sum > limit) sum -= nums[left++];
      count += right - left + 1L;
    }
    return count;
  }

  private static void validate(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    for (int value : nums) {
      if (value != 0 && value != 1) throw new IllegalArgumentException("binary input required");
    }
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

The map and running-sum methods depend explicitly on the separately linked and embedded `TargetSubarrays` class. The dense and window methods use only their own class and standard Java APIs.

Every public binary entry validates the whole input before an impossible-goal return. Thus `[0,1,2]` with goal -1 still raises IllegalArgumentException instead of hiding the invalid suffix. Null raises NullPointerException. Negative and greater-than-one items are rejected. Empty input returns zero as a helper extension outside the official constraints.

Counts accumulate in long. At the official maximum, the all-zero answer is 30000*30001/2=450015000, which fits int. The required result uses Math.toIntExact. Longer helper inputs can exceed that range; a checked exception is preferable to silently wrapping. Intermediate at-most totals also use long, even when their difference would be smaller.

## Comparison and when each fits

Use the running-sum baseline to establish a reference on short arrays. Use the map when a shared implementation must also handle signed values. Use dense prefixes when the validated prefix domain is small and direct indexing is useful. Use at-most difference when nonnegative monotonicity is proved and constant extra state is valuable.

Two window passes are still linear, with a different constant from one map scan. Validation adds a full pass to every binary method. The window's peak auxiliary state is O(1); dense frequencies use Theta(n); a map uses O(n) with expected lookup costs. All methods return only a count and leave the input unchanged.

Do not compare by pattern names alone. The map proof uses equality of earlier prefix values. The dense method changes storage but keeps that proof. The window changes the counting decomposition and needs its own monotonicity argument. Removing HashMap is not automatically an optimization if a different domain or proof was silently introduced.

## Tests and common mistakes

The independent oracle lists every range and explicitly counts ones inside it. It does not reuse prefix cancellation or the at-most difference. All 2,047 binary arrays through length ten are checked for goals -1 through n+1, alongside 1,000 seeded arrays through length twenty. These include many zero-multiplicity cases that a single-match window would miss.

Maximum 30,000-zero and 30,000-one shapes test efficient methods, with exact known counts. Invalid suffixes are checked even when the goal is impossible. Null, empty extensions, extreme goals and beyond-int answers on 65,536 zeros are checked. Exhaustive tests do not replace the invariant, but they catch update-order and boundary mistakes with independent results.

Do not store one occurrence per prefix, count empty ranges, treat a zero goal as automatically impossible, use an int total for a wider helper contract, or reuse this binary window for signed input. Do not allocate the dense table from an unchecked maximum item. Its bound comes from the validated binary prefix domain.

## Interview follow-ups

**Why two at-most calls?** Exact equality may have several valid starts at one endpoint because zeros do not change the sum. The difference of two cumulative counts isolates exactly the target layer.

**Can a negative goal match?** Not with binary values. The helper returns zero, but still validates input before doing so. Official goals are already nonnegative.

**Is dense indexing the same pattern as a window?** No. Dense prefixes retain earlier prefix frequencies, while the window retains a monotone range boundary. Their invariants are different.

**Does the map require sorted keys?** No. It needs equality lookup only. HashMap iteration order plays no role.

**What if input values are arbitrary nonnegative integers?** A separately implemented at-most window can retain its proof, but its sum type and domain validation need a new contract. The present public class deliberately remains binary-only.

Return to the [source note](../04-arrays/notes/13-subarray-sum-equals-k.md), [signed practice](subarray-sum-equals-k.md), [mapped pattern](../patterns/prefix-sum-frequency-map.md), [Arrays](../04-arrays/README.md) and [repository root](../README.md).
