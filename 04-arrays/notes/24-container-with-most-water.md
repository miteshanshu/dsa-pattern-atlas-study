# Container With Most Water: discard a whole endpoint

The source maps this row to **Opposite-Direction Two Pointers**. I start with the area of one pair, then ask which other pairs that area already rules out. Moving a pointer is useful only after that argument is clear.

This is not the same objective as [Trapping Rain Water](23-trapping-rain-water.md). Here I choose two walls and maximize one rectangle. I do not add water above each intermediate bar. On `[4,0,4]`, the best container area is eight, while trapped rain volume is four. On `[4,4,4]`, the container area is still eight, while trapped rain volume is zero.

## Prerequisites and the input model

Read [Array Traversal](01-array-traversal.md), [Maximum and Minimum Element](03-maximum-and-minimum-element.md) and [Pair Sum](15-pair-sum.md). I need distinct array positions, a running best and the idea of proving that an endpoint has no useful remaining partner. The container proof does not require sorted heights. The sorted pair-sum proof does.

The library accepts an `int[]` of nonnegative heights. Wall `i` stands at horizontal coordinate `i`. The walls have no thickness, so the distance from position `left` to position `right` is `right-left`, not `right-left+1`. I cannot tilt a wall. The water level is limited by the shorter endpoint:

```text
area(left,right) = (right-left) * min(heights[left],heights[right])
```

Intermediate walls do not reduce this selected rectangle. Their heights would matter to the rain-water objective, which is a different function. Sorting the heights would change their positions and therefore change the problem.

### Exact library contract

[WaterContainers](../src/main/java/atlas/arrays/WaterContainers.java) provides an all-pairs baseline, a one-endpoint scan and an equal-endpoint variant. All three reject null, reject every negative height and leave the caller's array unchanged. A negative singleton is rejected too, rather than escaping through an early return.

For fewer than two heights, the result has area zero and positions `(-1,-1)`. Otherwise the result contains a valid distinct pair, including when the best area is zero. `Work` contains `area`, `left`, `right`, `candidates` and `moves`. Area and work counts use `long`. Positions are zero-based.

A witness is not a promise about every optimum. Each method keeps the first maximizing pair it measures. The baseline visits increasing left index, then increasing right index. The pointer methods follow their own walks. With `[0,0,0]`, the baseline keeps `(0,1)` and the inward scan keeps `(0,2)`. Both areas are zero. Do not compare complete `Work` records across methods when the contract only requires equal maximum area and valid witnesses.

`candidates` counts measured pairs. `moves` counts removed endpoints in the pointer methods and is zero for the nested-loop baseline. Neither counter includes the common validation scan. A final equal-endpoint move can remove two walls even if the pointers cross. It does not measure a reversed or same-position pair.

## Why the quadratic baseline works

Try every `left<right`, calculate the area and keep the best. Each legal container appears exactly once. There are `n(n-1)/2` candidates. At `n=100000`, that is 4,999,950,000 area calculations. Avoiding a few duplicate arithmetic operations does not change that growth.

The baseline uses constant auxiliary state and never sorts or copies the input. Including validation, it takes Theta(n squared) time for growing valid input. Its purpose is clarity and independent comparison on small arrays, not a useful large-input solution.

## Find the removable endpoint

Start with the widest remaining pair, `left=0` and `right=n-1`. Measure it before moving anything. Suppose `heights[left] <= heights[right]`. The current area is:

```text
heights[left] * (right-left)
```

Now hold `left` fixed and choose any closer partner `k`, with `left<k<right`. Its water level cannot exceed `heights[left]`, even if `heights[k]` is enormous. Its width is smaller. Since heights are nonnegative:

```text
area(left,k)
    <= heights[left] * (k-left)
    <= heights[left] * (right-left)
     = area(left,right)
```

I have already measured a pair at least as good as every other remaining pair using `left`. There is no reason to keep that endpoint. Move `left` inward. When the right endpoint is shorter, the symmetric argument removes `right`.

The next measured area may be smaller. That does not break the proof. I am removing a family of pairs that cannot beat an area already seen. I am not promising that each move improves the current area. Keep `best` separate from the current candidate.

### Correctness invariant

Before each iteration, every pair excluded from the active interval has area at most the recorded best. Initially no pair is excluded. Measuring the active endpoints can only increase best. The inequality proves that removing the shorter endpoint excludes only pairs bounded by that measured candidate. The invariant is preserved.

The active gap decreases on every iteration. When `left>=right`, no distinct pair remains in the interval. All legal pairs have either been measured or excluded by the invariant, so the recorded best is globally optimal. Its stored witness comes from an actual measured pair, so the returned area is attainable.

Zero heights are a useful wording check. Narrowing a zero-height container gives another zero area, not a strictly smaller area. The proof needs a non-strict bound. It also explains why the algorithm need not retain every pair tied for zero.

## Equal endpoints

If the endpoint heights are equal, both endpoint families are bounded by the current pair. After measuring it, either endpoint can move. The ordinary method chooses the left endpoint, making its behavior repeatable. The second method removes both endpoints together.

Neither needs to inspect the next heights before deciding. That lookahead asks whether the next candidate is larger, but the proof asks whether a discarded family could beat the recorded best. Those are different questions.

For `[7,7]`, the equal-end method measures one area of seven, then moves both endpoints. They cross and the loop stops. It reports one candidate and two endpoint moves. For `[0,0,0]`, it may skip other optimal zero-area pairs. That is allowed by the one-witness contract, not evidence that it can enumerate all optimum pairs.

![Diagram: 24 container with most water](../diagrams/24-container-with-most-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Active endpoints left and right; left is shorter"] --> B["Measure current width times left height"]
 B --> C["Any closer partner keeps height capped by left"]
 C --> D["Every remaining pair using left is no better"]
 D --> E["Save best, discard left, shrink active interval"]
 E --> F["Equal endpoints: either family or both can be discarded"]
 F --> G["No active pair remains: best measured area is optimal"]
```

</details>

[Editable diagram source](../diagrams/24-container-with-most-water.mmd).

## Detailed dry run

Use `[1,8,6,2,5,4,8,3,7]` and move the left endpoint on equality.

| L | R | hL,hR | Gap | Area | Best | Drop |
| --- | --- | --- | --- | --- | --- | --- |
| 0 | 8 | 1,7 | 8 | 8 | 8 | left |
| 1 | 8 | 8,7 | 7 | 49 | 49 | right |
| 1 | 7 | 8,3 | 6 | 18 | 49 | right |
| 1 | 6 | 8,8 | 5 | 40 | 49 | left |
| 2 | 6 | 6,8 | 4 | 24 | 49 | left |
| 3 | 6 | 2,8 | 3 | 6 | 49 | left |
| 4 | 6 | 5,8 | 2 | 10 | 49 | left |
| 5 | 6 | 4,8 | 1 | 4 | 49 | left |

The best pair is `(1,8)`, with width seven and usable height seven. The two tallest heights, both eight, would give only forty. Looking only for the two tallest walls loses the width-height tradeoff.

After the first move, every pair using position zero has area at most eight. After measuring forty-nine and removing position eight, every remaining pair using position eight has area at most forty-nine. The walk can pass through eighteen and forty without losing the earlier answer.

The equal-end variant shares the first four measured pairs, then removes positions one and six together. Its remaining areas are twelve, ten and two. It measures seven candidates rather than eight, with the same best pair. This constant-factor saving does not change linear asymptotic time.

## Java implementation

The complete compiled production class is shown below. It has no input-sized collection or recursion. The checked official adapter is separate because the library supports wider inputs than the judge statement.

```java
package atlas.arrays;

import java.util.Objects;

/** Maximum pair area between unit-spaced nonnegative walls. Inputs remain unchanged. */
public final class WaterContainers {
  private WaterContainers() {}

  /**
   * A maximizing pair and measured work, excluding the common validation scan. For fewer than two
   * walls, area is zero and both positions are -1. Ties retain the first pair on that method's
   * walk, not a shared lexicographic answer. Candidate count measures evaluated pairs; moves counts
   * removed endpoints, including both endpoints when the equal-end variant removes them together.
   */
  public record Work(long area, int left, int right, long candidates, long moves) {}

  /**
   * Every distinct pair, in increasing left then right order. Theta(n squared) time, O(1) space.
   */
  public static Work bruteForce(int[] heights) {
    validate(heights);
    long best = -1;
    long candidates = 0;
    int bestLeft = -1;
    int bestRight = -1;
    for (int left = 0; left < heights.length; left++) {
      for (int right = left + 1; right < heights.length; right++) {
        long area = (long) (right - left) * Math.min(heights[left], heights[right]);
        candidates++;
        if (area > best) {
          best = area;
          bestLeft = left;
          bestRight = right;
        }
      }
    }
    return new Work(Math.max(0, best), bestLeft, bestRight, candidates, 0);
  }

  /** Moves the shorter endpoint, choosing the left endpoint on equal heights. Theta(n) time. */
  public static Work twoPointers(int[] heights) {
    return scan(heights, false);
  }

  /** Removes both equal endpoints after evaluating their pair. Theta(n) time, O(1) space. */
  public static Work equalEndsTogether(int[] heights) {
    return scan(heights, true);
  }

  private static Work scan(int[] heights, boolean removeBothEqual) {
    validate(heights);
    int left = 0;
    int right = heights.length - 1;
    int bestLeft = -1;
    int bestRight = -1;
    long best = -1;
    long candidates = 0;
    long moves = 0;
    while (left < right) {
      // Cast before multiplying. Assigning an int product to long would be too late.
      long area = (long) (right - left) * Math.min(heights[left], heights[right]);
      candidates++;
      if (area > best) {
        best = area;
        bestLeft = left;
        bestRight = right;
      }
      // Save this comparison before moving either endpoint.
      int comparison = Integer.compare(heights[left], heights[right]);
      if (comparison < 0 || (comparison == 0 && !removeBothEqual)) {
        left++;
        moves++;
      } else if (comparison > 0) {
        right--;
        moves++;
      } else {
        left++;
        right--;
        moves += 2;
      }
    }
    return new Work(Math.max(0, best), bestLeft, bestRight, candidates, moves);
  }

  private static void validate(int[] heights) {
    Objects.requireNonNull(heights, "heights");
    for (int height : heights) {
      if (height < 0) throw new IllegalArgumentException("heights must be nonnegative");
    }
  }
}
```

The sentinel `best=-1` matters. With nonnegative heights, every valid pair has area at least zero, so the first pair is recorded even when all areas are zero. Starting at zero and updating only on `>` without initializing a valid witness would return invalid positions for a valid all-zero input.

`Integer.compare` is saved before either pointer changes. In the equal-end branch, both decisions describe the original endpoints. Re-reading one endpoint after moving the other could mix two different states.

### Overflow and the judge boundary

The reusable library supports every nonnegative `int` height. `[Integer.MAX_VALUE,0,Integer.MAX_VALUE]` has area 4,294,967,294, which does not fit `int`. Cast an operand before multiplication. Assigning an already-overflowed `int` product to a `long` variable cannot restore its mathematical value.

The largest possible nonnegative int height times the largest valid int-index gap fits in signed `long`. Index subtraction is safe because both positions are valid nonnegative indices and `right>left`. No floating-point approximation is needed.

The current official [problem 11](https://leetcode.com/problems/container-with-most-water/) has `n<=100000` and heights at most `10000`. Its largest possible area is `99999*10000 = 999990000`, which fits `int`. [The ordinary-instance adapter](../src/main/java/atlas/arrays/adapters/maxcontainer/Solution.java) returns `Math.toIntExact` of the library area. It is safe throughout the official domain and fails loudly if a broader caller supplies an area too large for the required return type. It does not claim to validate every official upper bound.

## Cost and alternatives

| Method | Pairs | Time | Space |
| --- | --- | --- | --- |
| All pairs | n(n-1)/2 | Theta(n squared) | O(1) |
| One endpoint | max(0,n-1) | Theta(n) | O(1) |
| Equal ends together | at most n-1 | Theta(n) | O(1) |

These are complete valid-input costs including validation. For the one-endpoint method with at least two items, exactly one endpoint moves per measured pair, so candidates and moves both equal `n-1`. The equal-end variant removes one or two endpoints per iteration. It can remove `n` endpoints when the final two are equal, but it still measures only distinct pairs. Validation alone reads the entire valid array, so even a favorable equal-end walk does not make the whole public method sublinear.

The returned immutable record has constant size. It contains a witness, not a copied array. There is no input-sized allocation traffic hidden behind an apparently constant live stack.

Sorting, binary search, prefix maxima and a monotonic stack are not needed for this objective. Prefix maxima and stack layers are useful in [rain water](23-trapping-rain-water.md), where each interior elevation affects the summed volume. A sorted pair-sum walk uses ordering to prove sum bounds. Reusing its syntax without changing the proof would miss the reason this unsorted-height scan works.

## Recognition and failure conditions

Look for a pair of positions, width that shrinks inward, and an endpoint that caps every remaining partner. The useful clue is a dominance inequality that discards a whole endpoint family. Two pointers are justified by that inequality, not merely by seeing the words array, pair or water.

Do not apply this exact rule when walls may have negative heights, when the objective adds per-column water, when all optimum pairs must be returned, or when the requested tie-break is not preserved by the walk. Arbitrary increasing horizontal coordinates can support a related width argument, but this API accepts unit-spaced array positions only. A different geometry needs a different contract and tests.

Read the [dedicated endpoint-elimination pattern](../../patterns/opposite-endpoint-container.md), [container versus rain water](../../comparisons/container-vs-trapped-rain-water.md), and [worked elimination trace](../../worked-examples/container-endpoint-elimination.md).

## Edge cases and common mistakes

- Empty or singleton input has no pair. This is an explicit library extension beyond the official minimum length two.
- Equal or zero heights do not need lookahead. Record the candidate before removing either endpoint.
- Negative input is rejected. The nonnegative condition is used when multiplying the width bound.
- Never sort heights by value. That changes the positions that define width.
- Use `right-left`, not an inclusive count and not `right-left-1`. The last expression belongs to interior columns in other problems.
- Use the smaller endpoint height, not the larger height or their sum.
- Keep the best-so-far value when the next area is smaller.
- Moving the taller endpoint has no valid elimination proof for the other endpoint family and can discard the optimum.
- Do not claim to enumerate every pair or return every maximizing witness. Most pairs are deliberately not measured.
- Do not return zero-based positions when adapting an unrelated one-based pair-sum problem. Each judge contract is separate.

## Practice and verification

[Container contracts and transfer practice](../../problem-sets/container-endpoint-contracts.md) contains increasing hints and separate original solutions. Medium [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) is the direct exercise. Medium [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) is a contrast exercise: the same inward shape uses a different sorted-sum proof. No Easy or Hard problem is added merely to fill a difficulty heading.

The new tests compare all three container methods against an independently ordered oracle for all 87,381 arrays through length eight over heights zero through three, then 1,000 seeded full-int arrays. They check valid witnesses, ownership, validation, full-int products, zero-area tie differences, exact work counts and 100,000-item plateau and ordered inputs. Independent ordinary-instance adapters run all two direct examples and all three retained sorted-sum examples. These are local checks, not an online submission or acceptance claim.

## Revision notes and questions

The area is width times the shorter endpoint. A shorter endpoint cannot gain by keeping it and shrinking its partner distance, so I measure its widest remaining pair and remove the endpoint. Every excluded pair is bounded by best-so-far. Equality allows either endpoint or both, but the output contract decides which tied witnesses may be skipped.

Why is the first candidate measured before moving? It is the bound used to justify the deletion. Why can the next candidate get worse? Correctness preserves the best area, not monotonic candidate values. Why are unsorted heights fine? The proof uses a height cap and ordered positions, not sorted values. Why does `[0,0,0]` matter? It separates maximum-area correctness from a prescribed witness tie-break. Why does the library return `long`? Its full-int domain is wider than the official judge domain.

[Arrays](../README.md) | [Rain Water](23-trapping-rain-water.md) | [Pair Sum](15-pair-sum.md) | [Root](../../README.md)
