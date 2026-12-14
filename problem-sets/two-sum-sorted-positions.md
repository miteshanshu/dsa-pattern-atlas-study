# Two Sum II: keep the sorted positions

[167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/), Medium, free. The complete official statement, three examples, constraints and ordinary-instance Java signature were verified on 23 November 2026.

## Required concepts and contract

The input numbers is already nondecreasing. Find two different positions whose values add to target. Exactly one valid answer is guaranteed. Return increasing **one-based** positions, not the values and not zero-based positions. The solution must use constant extra space.

The official domain has 2<=n<=30,000, values and target between -1000 and 1000, with one solution. The repository helper supports full-int values, long targets, no answer, empty input and duplicate-answer ties under its own explicit contract. Those extensions are not changes to the official problem.

The mapped [sorted two-pointer pattern](../patterns/two-pointers.md) fits because ordered endpoints can eliminate impossible partners without storing a map. [Earlier-value lookup](../patterns/earlier-value-complement.md) can find an answer but uses linear extra space and therefore does not meet this statement's constant-space rule.

## Increasing hints

1. Try each distinct pair as a correctness baseline. Which pairs repeat partner-search work?
2. Put one endpoint at the smallest value and one at the largest. If their sum is too small, can any smaller partner rescue the left endpoint?
3. A sum too small rules out the left endpoint; too large rules out the right. Move only the endpoint proved impossible. Convert to one-based positions only after finding a match.

## Baseline and why it is not the target solution

Nested loops try each i<j and compare a widened sum. Every legal pair is tried, so this is correct. Worst-case time is Theta(n^2), with constant auxiliary space and a constant-size answer. At the official maximum there can be 449,985,000 unordered pairs. Sorting is not needed because order is already supplied, and using a map would spend storage the problem disallows.

## Original optimized explanation

Start left=0,right=n-1. While left<right, compute a long sum of the endpoint values. On equality, remember these positions. If sum<target, every partner at or before right is no larger than a[right], so even the largest remaining partner was insufficient for a[left]. Drop left. If sum>target, even the smallest remaining partner a[left] made a[right] too large, so drop right.

Before each comparison every surviving valid pair lies between the endpoints. It is true initially and preserved because only impossible endpoints are discarded. The gap shrinks on each unequal comparison, so the walk terminates. If there is a solution, it cannot be lost and will be found before the endpoints meet. Negative values do not invalidate these sorted inequalities.

For numbers=[2,3,4], target six, left zero/right two sum to six immediately. The repository returns (0,2). The official answer is [1,3], adding one to each endpoint. This conversion belongs at the judge boundary, not inside the pointer arithmetic.

![Diagram: two sum sorted one based](diagrams/two-sum-sorted-one-based.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sorted 2, 3, 4; target 6"] --> B["Zero-based endpoints 0 and 2"]
 B --> C["2 plus 4 is 6; distinct positions match"]
 C --> D["Repository result: first 0, second 2"]
 D --> E["Judge requires one-based positions: return 1 and 3"]
 E --> F["Only add one at the judge boundary"]
```

</details>

[Editable diagram source](diagrams/two-sum-sorted-one-based.mmd).

## Ordinary-instance judge adapter

The exact current Java entry point is `public int[] twoSum(int[] numbers, int target)` in class Solution. This adapter depends explicitly on the compiled [atlas.arrays.PairSums](../04-arrays/src/main/java/atlas/arrays/PairSums.java) class. It is not a standalone LeetCode submission by itself: copy the inSorted method and IndexPair record into a local owning class with their imports if adapting outside the repository. The [complete Pair Sum note](../04-arrays/notes/15-pair-sum.md) shows the full production source.

```java
import atlas.arrays.PairSums;
class Solution {
  public int[] twoSum(int[] numbers, int target) {
    PairSums.IndexPair pair = PairSums.inSorted(numbers, target).orElseThrow();
    return new int[] {pair.first() + 1, pair.second() + 1};
  }
}
```

PairSums.inSorted fully validates nondecreasing input before scanning, rejects null and returns an Optional. The official one-answer guarantee makes orElseThrow unreachable on a valid judge input. It returns an immutable zero-based record, and this adapter allocates the required two-element one-based answer. The extra output is constant-sized and does not introduce an input-size map or copy.

## Official dry runs and local checks

- [2,7,11,15], target nine: sums 17, then 13, then nine as right decreases from three to one; repository (0,1), official [1,2].
- [2,3,4], target six: first endpoints already match; repository (0,2), official [1,3].
- [-1,0], target minus one: first endpoints match; repository (0,1), official [1,2].

All three official examples were run through this ordinary-instance adapter against the compiled production class. The source row also checks all 19,531 arrays through length six over five values across seven targets against an independent BigInteger oracle, then sorts copies for this method; full-int extremes and a 30,000-element valid sorted case are tested. These are local checks, not an online acceptance claim.

## Cost, edge cases and mistakes

The pointer scan is O(n) time and O(1) auxiliary space, shrinking the gap each iteration. The actual public helper first validates every adjacent pair, so its complete best and worst time are Theta(n) for growing valid input. A first-comparison match does not skip that validation cost. Its answer and Optional/record are constant-sized. No decorated copy or HashMap is created.

Equal values at two positions may match. One position cannot pair with itself, so use left<right. The official input always has at least two items; the repository's empty/no-answer behavior is broader. Do not subtract one from values or change the target to handle one-based indexing. Only the final positions change.

Do not use the endpoint movement on unsorted input, return values instead of positions, forget the plus-one conversion or build a linear-size map despite the space condition. Widen before adding full-int values in the broader helper. Do not claim the official narrow domain itself requires long to avoid overflow; it is the reusable helper's expanded domain that needs that protection.

## Revision questions

Why can the left endpoint be discarded when its largest partner is insufficient? Sorted order bounds every other partner below that largest value. What prevents one element from being used twice? The strict left<right condition. Why not use hashing here? It violates the required space bound when distinct stored values grow with n. Why does validation make the complete best time linear? It must check the entire sorted precondition before returning even an immediate match.

[Source note](../04-arrays/notes/15-pair-sum.md) | [Unsorted Two Sum](two-sum.md) | [Pattern comparison](../comparisons/pair-two-pointers-vs-hashmap.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
