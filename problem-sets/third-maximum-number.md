# Third Maximum Number

[Official problem 414](https://leetcode.com/problems/third-maximum-number/), Easy. Return the third distinct maximum. If fewer than three distinct values exist, return the maximum. The official length is one through 10000. Values can span the full signed int range.

The actual examples are `[3,2,1]` giving one, `[1,2]` giving two, and `[2,2,3,1]` giving one. The duplicate two occupies one distinct rank. The official follow-up asks for O(n) time.

## Required concepts and recognition

Read [Second Largest / Smallest](../04-arrays/notes/04-second-largest-smallest.md), [Multiple Variable Tracking](../patterns/multiple-variable-tracking.md) and [Linear Scan](../patterns/linear-traversal.md). Understand strict ranks, missing values and why an old rank must move before its variable is overwritten.

The requested rank is a fixed three, so a fixed number of summaries is enough. Sorting is not needed. A second or third slot containing MIN_VALUE cannot mean missing because that value is officially allowed. A valid third rank may itself be MIN_VALUE.

## Hints in increasing detail

1. Could repeated full-array scans find the maximum, the best value strictly below it, and then the next strict value?
2. What would three descending distinct values need to remember while reading one more number?
3. Skip a number equal to any present retained rank. If it becomes the new first, lower old ranks must shift down.
4. Move old second to third before moving old first to second. Keep presence flags for missing ranks. At exit return third only if present; otherwise return first, not second.

## Contract and ownership

Both course methods reject null with NullPointerException and reject empty input with IllegalArgumentException. A maximum of an empty array is not defined by this practice. Every nonempty full-int array is accepted and stays unchanged. No sorting, copy, growing set or retained input reference is hidden in the methods. The caller must not mutate concurrently.

The first rank is seeded from nums[0]. The second and third primitive slots have separate presence flags. Their initial zeros do not exclude zero or mean that zero was seen. Only a true flag makes a slot's payload meaningful.

## Approach 1, separate rank scans

Find the actual maximum. Then find the greatest value strictly below it. If none exists, return the maximum. Otherwise scan for the greatest value strictly below that second rank. Return it if present, else return the maximum.

This direct baseline uses up to three scans and constant state. It already meets the linear-time follow-up. Three is fixed, so this is not O(n^3). The threshold for each later scan is a completed previous rank, which makes its proof short.

## Approach 2, three ranks in one pass

Initialize first from the first occurrence and mark the other ranks absent. Ignore values equal to first or to any present second or third. For a new first, demote old second to third, including its presence flag, then old first to second, then assign first. A new second demotes the previous second to third before replacement. A value below second can improve only third.

If third was already present, inserting a new first or second evicts the old third because only the best three distinct values matter. A value below the retained third cannot affect the result. All assignments describe one enlarged prefix when the iteration finishes.

## Complete Java implementation

```java
package atlas.arrays;

import java.util.Objects;

/** Third distinct maximum, with maximum fallback; nonempty full-int input is read-only. */
public final class ThirdMaximumPractice {
  private ThirdMaximumPractice() {}

  public static int bySeparateRanks(int[] nums) {
    requireNonempty(nums);
    int first = nums[0];
    for (int value : nums) if (value > first) first = value;
    int second = 0;
    boolean hasSecond = false;
    for (int value : nums) {
      if (value < first && (!hasSecond || value > second)) {
        second = value;
        hasSecond = true;
      }
    }
    if (!hasSecond) return first;
    int third = 0;
    boolean hasThird = false;
    for (int value : nums) {
      if (value < second && (!hasThird || value > third)) {
        third = value;
        hasThird = true;
      }
    }
    return hasThird ? third : first;
  }

  public static int thirdMax(int[] nums) {
    requireNonempty(nums);
    int first = nums[0];
    int second = 0;
    int third = 0;
    boolean hasSecond = false;
    boolean hasThird = false;
    for (int i = 1; i < nums.length; i++) {
      int value = nums[i];
      if (value == first || (hasSecond && value == second) || (hasThird && value == third)) {
        continue;
      }
      if (value > first) {
        // Old lower ranks move before any higher rank is replaced.
        third = second;
        hasThird = hasSecond;
        second = first;
        hasSecond = true;
        first = value;
      } else if (!hasSecond || value > second) {
        third = second;
        hasThird = hasSecond;
        second = value;
        hasSecond = true;
      } else if (!hasThird || value > third) {
        third = value;
        hasThird = true;
      }
    }
    return hasThird ? third : first;
  }

  private static void requireNonempty(int[] nums) {
    Objects.requireNonNull(nums, "nums");
    if (nums.length == 0) throw new IllegalArgumentException("a maximum needs a value");
  }
}
```

Both approaches are in the exact [compiled class](../04-arrays/src/main/java/atlas/arrays/ThirdMaximumPractice.java). The default entry is thirdMax. The [demo](../04-arrays/src/main/java/atlas/arrays/SecondExtremaDemo.java) also demonstrates the missing-third fallback.

## Detailed dry run

![Diagram: third maximum number](diagrams/third-maximum-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 2, 1, 4, 3<br/>Descending distinct ranks<br/>Seed: 2, absent, absent"] --> B["Read 1<br/>Ranks: 2, 1, absent"]
 B --> C["Read 4<br/>Old second 1 moves to third<br/>Old first 2 moves to second<br/>Ranks: 4, 2, 1"]
 C --> D["Read 3<br/>Old second 2 moves to third<br/>Ranks: 4, 3, 2"]
 D --> E["Third rank exists<br/>Return 2"]
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable promotion trace](diagrams/third-maximum-number.mmd). On `[2,1,4,3]`, admitting four moves old second one to third before old first two moves to second. Admitting three then replaces second and demotes two. The answer is two.

For official `[2,2,3,1]`, seed first two. The repeated two does nothing. Reading three gives first three, second two, third absent. Reading one fills third with one. This is distinct rank, not the third array position.

## Why the fallback matters

![Diagram: third rank missing is not second](diagrams/third-rank-missing-is-not-second.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 5, 5, 4<br/>Seed first 5<br/>Other ranks absent"] --> B["Read equal 5<br/>No new distinct rank<br/>State stays 5, absent, absent"]
 B --> C["Read 4<br/>State becomes 5, 4, absent"]
 C --> D["Wrong fallback: return 4<br/>The statement asks for maximum<br/>when third rank is absent"]
 D -. "Correct finalization" .-> E["Return first: 5<br/>Presence is separate from payload<br/>MIN_VALUE may be a real third"]
 style D fill:#fce9e7,stroke:#ca382f
 style E fill:#e5f2ed,stroke:#347568
```

</details>

[Editable missing-rank trace](diagrams/third-rank-missing-is-not-second.mmd). `[5,5,4]` has only two distinct values. Returning four would answer a different question. The correct fallback is the maximum five. On `[MIN_VALUE,0,MAX_VALUE]`, third does exist and is MIN_VALUE; a sentinel test would lose it.

## Correctness and termination

For each baseline scan, a candidate is present exactly when an eligible value has been seen, and it is the greatest eligible value so far. The first scan gives the maximum. Restricting the second to values below first gives the second distinct maximum. Restricting the third to values below second gives the third. The explicit exits follow the official missing-third rule.

For tracking, before index i the present fields are the greatest up to three distinct values of positions zero through i-1, in descending order, with no gaps in presence. Initialization has exactly first. An equal retained value adds no distinct rank. A new greater first shifts the two best old values down. A new second shifts old second down. A new third replaces only the weakest retained rank. Every other value is too small. Those cases preserve ordered distinct ranks and consistent flags.

Each iteration advances the index even when the duplicate guard continues. The loop reaches the finite array length. At exit the prefix is complete. A present third is the required third distinct maximum. An absent third proves fewer than three distinct values exist, so first is the required fallback.

## Complexity and when to use it

Both methods take Theta(n) time and O(1) auxiliary space for nonempty input. The baseline makes two or three full scans depending on whether a second distinct value exists. The one-pass version reads the first value for initialization and visits n-1 later positions once. Neither method sorts or allocates an input-sized result.

Prefer separate scans when rereading is cheap and its simpler thresholds make review easier. Prefer the one-pass state when avoiding rereads matters. The asymptotic class is the same. An arbitrary input k would require a different state design; this fixed-three implementation does not solve every k-th ranking problem.

## Edge cases and common mistakes

Check singleton, two distinct values, all-equal input, duplicate maximum, duplicate second, ascending/descending order and a newly promoted maximum late in the scan. Check MIN_VALUE as the actual third, not merely as an input discarded by the answer.

Do not move first before preserving its old value. Do not let a duplicate second push itself into third. Do not compare an absent placeholder as though it were a rank. Do not return second when third is missing. Do not sort the caller's array and then describe the method as read-only.

## Verification and actual Java judge mapping

[Tests](../04-arrays/src/test/java/atlas/arrays/ThirdMaximumPracticeTest.java) check all official examples, fallback, duplicate guards, promotion order, full-int endpoints, null/empty rejection and unchanged aliases. An independent TreeSet oracle orders unique values and selects its third descending entry or first fallback. It does not copy the production demotion logic.

Both methods run on all 97655 arrays of lengths one through seven over `{-2,-1,0,1,2}`, 2000 seeded full-int cases and official maximum-length fixtures with ordered, repeated and endpoint values. These local checks do not claim an online accepted submission.

The actual Java judge entry is `public int thirdMax(int[] nums)` in Solution. Remove the package declaration, rename ThirdMaximumPractice to Solution, remove the private constructor bearing the old name, and remove static only from the chosen thirdMax entry. Keep the Objects import and validation helper. Other static helpers may stay. A default `new Solution()` instance must be possible. To submit the scan baseline, use its body as the one thirdMax entry and do not leave two identical method signatures. The complete course class is not an unchanged judge submission.

From the repository root, run `mvn -pl 04-arrays -am test`. The actual demo prints `third distinct maximum = 1` and `missing third falls back to maximum = 2` for its two practice calls.

## Revision and interview checks

Why does equality not create a rank here? Which old field moves first on promotion? Why can MIN_VALUE not mark absence? Why does the baseline already satisfy O(n)? Why does missing third return maximum rather than second? What changes for a positional third or a variable k?

[Source note](../04-arrays/notes/04-second-largest-smallest.md) | [Mapped guide](../patterns/multiple-variable-tracking.md) | [Pair-product practice](maximum-product-of-two-elements-in-an-array.md) | [Arrays](../04-arrays/README.md) | [Repository root](../README.md)
