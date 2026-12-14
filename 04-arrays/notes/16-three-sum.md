# Three Sum

I start with three loops. Every choice of positions i < j < k is a legal candidate, so the simple solution cannot accidentally reuse an element. The repeated work is the search for the last two values. Once I fix one value, I have a Pair Sum problem left. Sorting makes that suffix searchable with one inward walk instead of another pair of loops.

The source maps this row to Sorting + Two Pointers. This note derives that mapped approach. It does not mark the following Four Sum row complete. Read [Pair Sum](15-pair-sum.md), [sorting costs](../../02-time-and-space-complexity/README.md) and [Java numeric types](../../01-programming-fundamentals/README.md) first.

## Decide what the answer means

Three distinct positions may contain equal values. Input [0,0,0] has one legal triple. Input [0,0] has none. A unique-value answer lists [0,0,0] once even if four zeros create four different position triples. Sorting values does not preserve their original positions. This API returns values, not original indices and not the number of index combinations.

`Triple` stores three nondecreasing int values. Both exact methods return every distinct value triple summing to a long target, in lexicographic order. Empty or fewer than three values return an empty list. Null is rejected. Inputs are unchanged and the returned list is unmodifiable. The closest methods require at least three values, return a long sum and break equal-distance ties toward the smaller sum. They do not return a witness or every tie. Callers must not mutate input concurrently with a call.

![Diagram: three sum duplicate values](../diagrams/three-sum-duplicate-values.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Input: 0,0,0,0 at four distinct positions"] --> B["Four index triples satisfy sum 0"]
 B --> C["All four have the same value triple 0,0,0"]
 C --> D["Unique-value contract emits it once"]
 D --> E["Skip repeated anchor values; skip used endpoints after match"]
 E --> F["Do not delete equal values from input first: three zeros are needed"]
```

</details>

[Editable diagram](../diagrams/three-sum-duplicate-values.mmd).

## The exhaustive baseline

Three nested loops choose i < j < k. Widen the first operand, then compare the exact mathematical sum with the target. A matching position triple is canonicalised into smallest, middle and largest values. A TreeSet removes equal value triples and sorts the output. The middle value is derived in long arithmetic; it is one of the input values, so its final int conversion is safe.

There are n(n-1)(n-2)/6 position candidates. Let h count matching candidates, including repeated values, and let u count unique output triples. Candidate work is Theta(n cubed). Tree insertion adds O(h log(u+1)); building the final list costs O(u). A safe overall bound for this exact implementation is O(n cubed + h log(u+1) + u), not an unexplained cubic claim that ignores its ordered deduplication. With no matches the scan is still cubic. The tree and final output each hold O(u) references/records; transient final copying can coexist with the tree. Excluding returned output, the tree is still O(u) auxiliary storage. For n<3, loops do constant work.

The closest baseline has no deduplication structure. It checks all candidates and keeps one best sum, so it uses Theta(n cubed) time and O(1) auxiliary space for valid n>=3. It is useful as a small-input oracle, not as the 3000-element practice solution.

## Sort, fix an anchor, reduce to Pair Sum

Copy the array, then sort the copy. For each anchor position a from 0 to n-3, initialise left=a+1 and right=n-1. The strict position order a < left < right proves three different elements are used. Compare the three-value sum directly with target; do not subtract an arbitrary long target into a narrower complement.

If the sum is too small, then for this left every eligible partner up to right is no larger than the current right. All those sums are too small. Discard left. If the sum is too large, then for this right every eligible partner from left onward is no smaller than current left. All those sums are too large. Discard right. This is block exclusion, not a guess that the pointers should move toward each other.

![Diagram: three sum exclusion](../diagrams/three-sum-exclusion.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fix anchor; consider only strict comparisons here"] --> B["If sum is below target"]
 B --> C["Even largest current partner is too small"]
 C --> D["Discard every pair using this left; left++"]
 D -.-> E["Alternative case: sum is above target"]
 E --> F["Even smallest current partner is too large"]
 F --> G["Discard every pair using this right; right--"]
 G -.-> H["Equality uses separate output-specific logic"]
```

</details>

[Editable diagram](../diagrams/three-sum-exclusion.mmd).

## Why it finds every unique triple once

At the start of a suffix iteration, any not-yet-reported value pair for this anchor is represented inside [left,right]. A strict comparison discards only impossible pairs by the inequalities above. A match emits the current values. Equal left values with this same right cannot produce a different value triple, and the same is true of equal right values. Skip those used values, retaining all different candidates inside. Each step shrinks the interval, so the scan terminates.

Across anchors, a value triple has a smallest sorted value. Its first eligible anchor occurrence can represent every necessary repeated copy in the suffix. Later equal anchors would only repeat value triples already available at that first occurrence. Skipping them is safe for unique values, but would be wrong for enumerating all original index combinations. Do not remove duplicate input values globally: that would destroy triples needing two or three equal values.

Completeness follows by considering the smallest sorted position of any legal triple. Its first equal-valued anchor has enough later copies to represent it; suffix exclusion cannot discard its pair unless an equal value pair was already emitted. Uniqueness follows from skipped equal anchors and used endpoint values. For fixed anchor, emitted left values increase, so triples are lexicographically ordered. Increasing anchors preserves that order.

![Diagram: 16 three sum](../diagrams/16-three-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort a copy: -4, -1, -1, 0, 1, 2"] --> B["Fix anchor index 1: value -1"]
 B --> C["left 2 = -1; right 5 = 2; sum 0"]
 C --> D["Emit -1,-1,2; skip used endpoint values"]
 D --> E["left 3 = 0; right 4 = 1; sum 0"]
 E --> F["Emit -1,0,1; pointers meet"]
```

</details>

[Editable diagram](../diagrams/16-three-sum.mmd).

## Detailed dry run

Input [-1,0,1,2,-1,-4], target 0 becomes [-4,-1,-1,0,1,2] in the copy.

|Anchor index/value|Left/right indices and values|Sum|Decision|
|---|---|---|---|
|0/-4|1/-1 and 5/2|-3|left becomes 2|
|0/-4|2/-1 and 5/2|-3|left becomes 3|
|0/-4|3/0 and 5/2|-2|left becomes 4|
|0/-4|4/1 and 5/2|-1|left becomes 5, scan ends|
|1/-1|2/-1 and 5/2|0|emit [-1,-1,2], left 3 right 4|
|1/-1|3/0 and 4/1|0|emit [-1,0,1], left 4, scan ends|
|2/-1|same anchor value|not probed|skip|
|3/0|4/1 and 5/2|3|right becomes 4, scan ends|

The input keeps its original order. The two emitted value triples are the entire answer. There is no early positive-anchor optimisation in this implementation; its ordinary comparisons still prove correctness for arbitrary targets.

## Complete compiled implementation

```java
package atlas.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.TreeSet;

/** Distinct-position triples, returned as unique sorted values. Inputs stay unchanged. */
public final class ThreeSums {
  private ThreeSums() {}

  public record Triple(int first, int second, int third) implements Comparable<Triple> {
    public Triple {
      if (first > second || second > third) {
        throw new IllegalArgumentException("triple values must be nondecreasing");
      }
    }

    public long sum() {
      return (long) first + second + third;
    }

    @Override
    public int compareTo(Triple other) {
      int result = Integer.compare(first, other.first);
      if (result == 0) result = Integer.compare(second, other.second);
      if (result == 0) result = Integer.compare(third, other.third);
      return result;
    }
  }

  /** All index triples are checked, then equal value triples are deduplicated. */
  public static List<Triple> byCubicEnumeration(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    TreeSet<Triple> answers = new TreeSet<>();
    for (int i = 0; i < values.length; i++) {
      for (int j = i + 1; j < values.length; j++) {
        for (int k = j + 1; k < values.length; k++) {
          if ((long) values[i] + values[j] + values[k] == target) {
            int low = Math.min(values[i], Math.min(values[j], values[k]));
            int high = Math.max(values[i], Math.max(values[j], values[k]));
            int middle = (int) ((long) values[i] + values[j] + values[k] - low - high);
            answers.add(new Triple(low, middle, high));
          }
        }
      }
    }
    return List.copyOf(answers);
  }

  /** Sorts a copy, fixes one value, and discards impossible endpoint rows or columns. */
  public static List<Triple> bySortingAndPointers(int[] values, long target) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) return List.of();
    if (target < 3L * Integer.MIN_VALUE || target > 3L * Integer.MAX_VALUE) {
      return List.of();
    }
    int[] ordered = values.clone();
    Arrays.sort(ordered);
    List<Triple> answers = new ArrayList<>();
    for (int anchor = 0; anchor < ordered.length - 2; anchor++) {
      if (anchor > 0 && ordered[anchor] == ordered[anchor - 1]) continue;
      int left = anchor + 1;
      int right = ordered.length - 1;
      while (left < right) {
        long sum = (long) ordered[anchor] + ordered[left] + ordered[right];
        if (sum < target) {
          left++;
        } else if (sum > target) {
          right--;
        } else {
          answers.add(new Triple(ordered[anchor], ordered[left], ordered[right]));
          int usedLeft = ordered[left];
          int usedRight = ordered[right];
          while (left < right && ordered[left] == usedLeft) left++;
          while (left < right && ordered[right] == usedRight) right--;
        }
      }
    }
    return List.copyOf(answers);
  }

  /** Returns the closest sum; equal distances choose the smaller sum. Requires three values. */
  public static long closestByCubicEnumeration(int[] values, int target) {
    requireThree(values);
    long best = (long) values[0] + values[1] + values[2];
    for (int i = 0; i < values.length; i++) {
      for (int j = i + 1; j < values.length; j++) {
        for (int k = j + 1; k < values.length; k++) {
          long sum = (long) values[i] + values[j] + values[k];
          if (better(sum, best, target)) best = sum;
        }
      }
    }
    return best;
  }

  /** Same closest-sum and tie contract, using a sorted copy and quadratic endpoint scans. */
  public static long closestBySortingAndPointers(int[] values, int target) {
    requireThree(values);
    int[] ordered = values.clone();
    Arrays.sort(ordered);
    long best = (long) ordered[0] + ordered[1] + ordered[2];
    for (int anchor = 0; anchor < ordered.length - 2; anchor++) {
      if (anchor > 0 && ordered[anchor] == ordered[anchor - 1]) continue;
      int left = anchor + 1;
      int right = ordered.length - 1;
      while (left < right) {
        long sum = (long) ordered[anchor] + ordered[left] + ordered[right];
        if (better(sum, best, target)) best = sum;
        if (sum == target) return sum;
        if (sum < target) left++;
        else right--;
      }
    }
    return best;
  }

  private static boolean better(long sum, long best, int target) {
    // Three int values minus an int target has magnitude below 2^34, far below long limits.
    long distance = Math.abs(sum - target);
    long bestDistance = Math.abs(best - target);
    return distance < bestDistance || (distance == bestDistance && sum < best);
  }

  private static void requireThree(int[] values) {
    Objects.requireNonNull(values, "values");
    if (values.length < 3) throw new IllegalArgumentException("three values required");
  }
}
```

## Closest sum uses the same exclusion with a different obligation

Before discarding an endpoint, compare the current sum with the best seen sum. When current sum is below target, every other sum using that left and a smaller right is no larger. It therefore cannot be closer than the just-inspected sum. Discarding left is safe after recording it. The symmetric argument holds above target. Equality has distance zero, so closest search may return immediately. Exact enumeration may not return after its first equality because more value triples may exist.

For equal distances, this API keeps the smaller sum. The official 16 contract promises a unique solution, so the tie rule is an explicit extension. A long target would make general long subtraction and absolute value unsafe near the long limits. The closest API deliberately accepts an int target. Three int values have sum between 3 × Integer.MIN_VALUE and 3 × Integer.MAX_VALUE; subtracting an int target has magnitude below 2^34. Long subtraction and Math.abs are safe within that bound. This is not a general claim that Math.abs(long) never overflows.

## Costs and ownership

For exact search, n<3 or a target outside the reachable three-int interval returns before copying. Otherwise copying costs Theta(n), sorting has the Java 17 documented O(n log n) performance, and n anchors each make O(n) pointer moves. Worst search work is Theta(n squared), including inputs with no answers. Duplicates may reduce anchors but do not justify a universal linear claim. Returning u unique triples costs O(u) output storage and a final O(u) list copy. Unique value triples can be quadratic in count, so a constant-space answer is impossible in general.

The pointer scan itself uses O(1) control space. This implementation has an O(n) owned array, plus the platform sorting workspace S_sort(n), and O(u) output/builder references. State auxiliary work as O(n + S_sort(n) + u) when counting the builder separately from returned output, or separate the O(n + S_sort(n)) non-output work from O(u) answer construction. Do not claim the whole method is in-place or infer a portable constant-memory sorting guarantee. Closest has the same quadratic worst time but one returned scalar, with O(n + S_sort(n)) auxiliary space.

## Recognition, alternatives and failure cases

Three selected elements, a sum condition, and no original-position requirement suggest fixing one anchor and sorting the rest for monotone pair search. Negative values do not break sorted inequalities. Unsorted endpoint walks do: in [2,-1,0,-1], moving an endpoint based on its value order is not justified until sorting. A contiguous-subarray question is different; choosing arbitrary positions changes its meaning. A sliding window is not a substitute.

A per-anchor HashSet can find complements in expected quadratic time with extra hash storage, but deduplicating value triples and defining output order still need care. It is an alternative, not the PDF's mapped technique. The previous [Pair Sum](15-pair-sum.md) chapter explains the hash assumptions. Binary-searching each third value after sorting gives O(n squared log n) search instead of a linear suffix walk per anchor. Counting every index triple requires duplicate multiplicities, not this API's skips. Original-index witnesses require decorated positions or a separate index-aware design, not reporting sorted offsets.

## Mistakes and edge checks

Use i<j<k in the baseline and anchor<left<right in the optimised method. Widen before the first addition; casting an already-overflowed int sum is too late. Use Integer.compare for record ordering rather than subtracting extreme values. Keep repeated equal values available as distinct positions. Skip equal anchors only after their first complete suffix scan. Advance after a match or the loop repeats forever. Do not hide copy/sort/output costs. Do not stop exact enumeration after one answer or closest search after one improvement.

Tests cover every sequence through length 6 over {-2,0,2}, every target from -7 through 7, 1500 seeded full-int arrays and targets, long target limits, duplicate multiplicity, tie order, null/short inputs, immutability and both official maximum lengths. Independent oracles enumerate positions and canonicalise separately. Tests are evidence for this implementation, not an online acceptance claim.

## Practice, revision and interview questions

Both selected practices are free Medium problems. [3Sum](../../problem-sets/three-sum-zero.md) checks all unique zero triples. [3Sum Closest](../../problem-sets/three-sum-closest.md) changes the output obligation and stopping rule. There is no irrelevant Easy or Hard exercise added merely to fill a label. Try the hints before the separate solution.

Before moving on, prove one endpoint discard in each direction, explain why four zeros give one value answer but four index answers, and account for every allocated structure. Why is the first equal anchor sufficient? Why can closest return on equality while enumeration cannot? Why is Math.abs safe here but not for arbitrary long values? Why do unsorted endpoints fail? How would an original-index or index-count output change duplicate handling?

Read the dedicated [fixed-anchor pattern](../../patterns/fixed-anchor-pair-search.md), [Arrays chapter](../README.md), source inventory and [repository root](../../README.md). Later Four Sum remains unfinished.
