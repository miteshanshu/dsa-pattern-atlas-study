# Opposite endpoints when one wall caps the answer

I use this pattern when I can remove every remaining pair involving one endpoint after measuring its widest surviving partner. The useful property is the bound, not the pointer syntax.

The direct example is [Container With Most Water](../04-arrays/notes/24-container-with-most-water.md). For nonnegative unit-spaced heights, a pair `(l,r)` has area `(r-l)*min(h[l],h[r])`. Start with the widest pair. If the left wall is no taller than the right wall, keeping that left wall while moving its partner inward cannot produce a larger area. The height stays capped by the left wall and the width decreases.

## Recognition clues and prerequisites

The question chooses two positions rather than an entire subarray sum. Their separation contributes positively to the answer. One endpoint limits the usable height. I can bound every other remaining partner for that endpoint by the current candidate.

I need distinct positions, nonnegative heights and positions whose order is fixed. I do not need the heights to be sorted. Sorting heights destroys their original horizontal distances. Read [Pair Sum](../04-arrays/notes/15-pair-sum.md) for a similar-looking scan whose movement instead depends on sorted values.

A problem that merely asks for a pair does not establish this pattern. I first write the objective, then prove what an endpoint move removes. If I cannot prove that deletion is safe, I keep the quadratic baseline while looking for a different structure.

## Turn the baseline into endpoint elimination

The baseline tries every `l<r`. It is correct because every legal pair is measured. There are `n(n-1)/2` pairs and only constant working state, so time is quadratic and auxiliary space is constant.

The inward scan maintains a remaining interval `[left,right]` and a best measured pair. It starts at the full interval. On each iteration it measures the active endpoints, saves an improvement and removes a shorter endpoint.

If `h[left]<=h[right]`, every closer `k` satisfies:

```text
(k-left) * min(h[left],h[k])
    <= (k-left) * h[left]
    <= (right-left) * h[left]
     = area(left,right)
```

No remaining partner can rescue `left`. The symmetric inequality removes a shorter right endpoint. If both heights are equal, both endpoint families satisfy the bound after measuring the current pair. Either endpoint, or both, may move.

## Why the whole walk is correct

At the start of each iteration, every pair already excluded has area at most best. The statement is initially true because nothing has been excluded. Measuring a candidate can only increase best. The inequality shows that removing one endpoint adds only pairs bounded by that measured area. The invariant remains true.

The active gap decreases, so the loop terminates. When the endpoints meet or cross, no distinct pair remains inside. Every pair has been measured or bounded by best, and the saved pair actually attains best. That proves maximum area, not just a plausible direction to try.

For zero heights use "no greater", not "strictly less". A zero-height family can contain many equal zero-area candidates. Removing those ties is safe for maximum area, but not a promise to return all optimum pairs.

![Diagram: opposite endpoint container](diagrams/opposite-endpoint-container.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Want a best pair over fixed ordered positions"] --> B["Write exact pair objective"]
 B --> C{"Can one endpoint cap all its remaining partners?"}
 C -->|"No"| D["This deletion rule is not justified"]
 C -->|"Yes, nonnegative container heights"| E["Measure widest surviving pair first"]
 E --> F["Save improvement, remove shorter endpoint"]
 F --> G{"Any distinct active pair left?"}
 G -->|"Yes"| E
 G -->|"No"| H["Saved area is optimal; tied witnesses may differ"]
```

</details>

[Editable source](diagrams/opposite-endpoint-container.mmd).

## Implementation dependencies

This is the exact scan method in [WaterContainers](../04-arrays/src/main/java/atlas/arrays/WaterContainers.java). It belongs inside that class and depends on its `Work` record and `validate` method. It is not a standalone class. The [complete source note](../04-arrays/notes/24-container-with-most-water.md#java-implementation) shows the full compiled class, including those dependencies.

## Template implementation

```java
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
```

Calling `twoPointers` selects the one-endpoint mode. Calling `equalEndsTogether` selects the mode that removes both equal endpoints. Validation rejects null and negative heights before scanning. Empty and singleton input return area zero with positions `(-1,-1)`. Valid pairs have nonnegative area, so initializing best to minus one records even the first zero-area candidate.

The returned `Work` record carries one witness. It retains the first optimum measured by that particular walk. It does not promise lexicographically smallest positions or every maximizing pair. The library leaves the input unchanged and uses a widened `long` product before multiplying. A long destination alone would not protect an int multiplication.

## Worked example and the saved best

For `[2,9,1,8]`, the outer pair `(0,3)` has width three, height cap two and area six. All closer partners for position zero have width at most two and height cap at most two, so that family cannot beat six. Remove zero.

Pair `(1,3)` has width two and height cap eight, giving sixteen. Remove the shorter right endpoint. Pair `(1,2)` has width one and height cap one, giving one. The new candidate is worse, but the saved best remains sixteen. Remove right again and stop.

The pointer candidates are six, sixteen and one. There is no monotonic increase in candidate areas. The eliminated families, not immediate improvement, justify the algorithm.

## Costs and measured work

The one-endpoint scan measures exactly `max(0,n-1)` pairs and removes one endpoint per candidate. The equal-endpoint mode measures at most that many pairs and removes at most `n` endpoints, including a possible final crossing. Both use constant auxiliary state and linear time, including the common complete validation pass.

The result record is constant-sized output. No stack, map, sorted copy or prefix array grows with the input. Equal-endpoint removal can reduce the number of measurements, but does not improve the asymptotic bound.

## Variants and where the rule fails

Removing both equal endpoints is a safe constant-factor variant for the maximum-area and one-witness contract. Skipping additional heights no greater than an already removed cap can also be proved, but it adds loop conditions without changing linear time. The supplied implementation keeps one-step moves so the work and invariant are easy to inspect.

Do not use this exact deletion for [summed rain water](../04-arrays/notes/23-trapping-rain-water.md). That function finalizes per-column water using boundary maxima. Do not use it for sorted pair sum without proving the sorted-sum inequality. Do not assume it preserves all tied optima, a requested lexicographic order, arbitrary wall geometry or negative heights.

For an arbitrary pair score with no useful endpoint bound, two pointers may skip a better pair. Brute force remains a correct baseline. A monotonic stack, binary search, hashing or dynamic programming needs its own reason to fit, rather than being chosen because it also uses array indices.

## Practice and interview checks

Use the increasing hints and separate solutions in [container contracts](../problem-sets/container-endpoint-contracts.md). Medium [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) directly uses this cap argument. Medium [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) tests whether I can explain a different deletion proof despite similar code.

Why measure before moving? That candidate bounds the family about to be discarded. Why not move the taller endpoint? Keeping the shorter cap cannot help by narrowing width, but that observation does not justify discarding the taller endpoint's other partners. Why is no lookahead needed on equality? Both endpoint families are already bounded by the current pair. What if I need every optimum? This one-witness walk does not provide that contract. Why is sorting wrong? Position differences are part of the original objective.

[Detailed trace](../worked-examples/container-endpoint-elimination.md) | [Container versus rain water](../comparisons/container-vs-trapped-rain-water.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
