# Container With Most Water: retire a wall, not an answer

I start with the exact score: the distance between two positions times the shorter height. The intermediate walls do not subtract anything. I am choosing one rectangle, not summing rainwater above columns. The useful greedy choice is which endpoint can be retired safely. It is not a promise that the next area will increase.

[Chapter](../README.md) | [Repository](../../README.md)

## What must already be clear

Read [opposite-direction pointers](01-opposite-direction-two-pointers.md), [pair-sum movement](03-pair-sum-in-sorted-array.md) and the earlier [array container note](../../04-arrays/notes/24-container-with-most-water.md). Multiplication, minimum, array indices and the difference between candidate and best are enough. Heights need not be sorted. Their positions are part of the input.

## Visual certificate

![Diagram: 10-container-with-most-water](../diagrams/10-container-with-most-water.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pair score: width times shorter height"] --> B["Record widest surviving pair"]
 B --> C{"Which endpoint is no taller?"}
 C -->|Left| D["Every nearer partner of left is bounded"]
 C -->|Right| E["Every nearer partner of right is bounded"]
 D --> F["Retire left; keep saved best"]
 E --> G["Retire right; keep saved best"]
 F --> H{"Distinct active pair remains?"}
 G --> H
 H -->|Yes| B
 H -->|No| I["All pairs measured or bounded"]
```

</details>

[Editable source](../diagrams/10-container-with-most-water.mmd).

## Start with all pairs

For each left index, try every larger right index. The score is `(right-left)*min(h[left],h[right])`. Every distinct pair appears once, so the maximum is correct. There are n(n-1)/2 scores, quadratic time and constant working state. This is the baseline I use to test the greedy rule.

Sorting heights destroys their original widths. Choosing the two tallest walls ignores widths too. In [8,1,1,8,7], the two height 8 walls give 24, but the first and last walls give 28. A height-only answer is solving the wrong objective.

## The shorter endpoint is a whole family

Start with the widest surviving pair, left and right. Suppose h[left]<=h[right]. The recorded area is width times h[left]. Any nearer partner k for that same left endpoint has less width and usable height at most h[left]. Its area is no greater than the recorded candidate. No remaining partner can rescue left, so retire it. Apply the symmetric argument when right is shorter.

The invariant is stronger than a prediction about the next pair: every excluded pair has area at most the saved best. Initially nothing is excluded. Record the current candidate first. Retire only a family bounded by that candidate. The best can only increase, so the invariant survives. The active gap decreases. At termination no distinct active pair remains, and the saved pair actually attains the upper bound on all excluded pairs.

Zero caps require non-strict inequalities. For [0,0,0,0], every pair ties at zero. Either equal endpoint can be retired after measuring the current pair. Moving both is also safe for area or any witness, but not for listing all tied optima.

## Candidate can fall while best stays

For [2,9,1,8], measure (0,3): width 3, cap 2, area 6, best 6. Retire 0. Measure (1,3): width 2, cap 8, area 16, best 16. Retire 3. Measure (1,2): width 1, cap 1, area 1, best 16. Retire 2 and stop. The final candidate 1 is not the answer 16. The [full ledger](../worked-examples/container-family-ledger.md) records what each move discards.

## Skip already dominated runs

After recording a candidate with cap c, any wall of height at most c inside the current interval can only form a narrower rectangle of cap at most c. Skip such walls from both ends. At least one endpoint has height c, so each iteration removes something. Stop the skip loops at left==right.

This can measure fewer pairs on plateaus. It is still linear time, because each endpoint moves inward at most once. It does not create a better asymptotic bound than the one-step scan. The standard example measures 8 pairs one step at a time and 3 with run skipping. Both return 49 between 1 and 8.

## Complete checked Java 17 implementation

The complete class below is compiled separately from Markdown. It has no growing collection or hidden sorted copy. The unit APIs use index distance. The At APIs accept strictly increasing physical int coordinates, an explicit derived extension rather than a different claim about LeetCode 11.

```java
package atlas.twopointers;

import java.util.Objects;

/** Read-only maximum rectangles between two nonnegative vertical walls. */
public final class ContainerDominance {
    private ContainerDominance() {}

    /** Any maximizing pair. Each walk keeps its first measured optimum, not all tied optima. */
    public record Result(long area, int left, int right, long pairsMeasured, long endpointsRetired) {}

    public static Result allPairs(int[] heights) {
        validate(heights, null);
        return enumerate(heights, null);
    }

    public static Result shorterEnd(int[] heights) {
        validate(heights, null);
        return converge(heights, null, false);
    }

    public static Result skipDominated(int[] heights) {
        validate(heights, null);
        return converge(heights, null, true);
    }

    public static Result allPairsAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return enumerate(heights, positions);
    }

    public static Result shorterEndAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return converge(heights, positions, false);
    }

    public static Result skipDominatedAt(int[] positions, int[] heights) {
        Objects.requireNonNull(positions, "positions");
        validate(heights, positions);
        return converge(heights, positions, true);
    }

    private static Result enumerate(int[] h, int[] x) {
        long best = -1, measured = 0;
        int bestLeft = -1, bestRight = -1;
        for (int left = 0; left < h.length; left++) {
            for (int right = left + 1; right < h.length; right++) {
                long area = width(x, left, right) * Math.min(h[left], h[right]);
                measured++;
                if (area > best) {
                    best = area;
                    bestLeft = left;
                    bestRight = right;
                }
            }
        }
        return new Result(Math.max(0, best), bestLeft, bestRight, measured, 0);
    }

    private static Result converge(int[] h, int[] x, boolean skipRuns) {
        int left = 0, right = h.length - 1, bestLeft = -1, bestRight = -1;
        long best = -1, measured = 0, retired = 0;
        while (left < right) {
            int cap = Math.min(h[left], h[right]);
            long area = width(x, left, right) * cap;
            measured++;
            if (area > best) {
                best = area;
                bestLeft = left;
                bestRight = right;
            }
            if (skipRuns) {
                // Every removed wall is no higher than this recorded cap and has less width.
                while (left < right && h[left] <= cap) { left++; retired++; }
                while (left < right && h[right] <= cap) { right--; retired++; }
            } else if (h[left] <= h[right]) {
                left++;
                retired++;
            } else {
                right--;
                retired++;
            }
        }
        return new Result(Math.max(0, best), bestLeft, bestRight, measured, retired);
    }

    private static long width(int[] x, int left, int right) {
        // Widen before subtraction. Full-int ordered coordinates can be 4294967295 apart.
        return x == null ? (long) right - left : (long) x[right] - x[left];
    }

    private static void validate(int[] h, int[] x) {
        Objects.requireNonNull(h, "heights");
        if (x != null && x.length != h.length)
            throw new IllegalArgumentException("positions and heights need equal lengths");
        for (int i = 0; i < h.length; i++) {
            if (h[i] < 0) throw new IllegalArgumentException("negative height");
            if (x != null && i > 0 && x[i] <= x[i - 1])
                throw new IllegalArgumentException("positions must be strictly increasing");
        }
    }
}
```

## Contracts, output and arithmetic

Null arrays reject. Negative heights reject, including singleton inputs that have no pair. Coordinate arrays need the same length and strict increase. Empty and singleton valid inputs return area 0 and indices(-1,-1). Nonempty pairs include zero-area witnesses. Inputs remain unchanged.

Result returns any maximizing pair, the number of measured scores and the number of retired endpoints. Every method keeps its first measured optimum. All-pairs and convergence can therefore return different tied witnesses. It does not promise lexicographic order or all optimal pairs. The [tie and geometry ledger](../worked-examples/container-ties-and-coordinates.md) makes that visible.

Widen before multiplication and before physical-coordinate subtraction. Full-int ordered coordinates can differ by 4294967295. Multiplying by 2147483647 gives 9223372030412324865, which fits long. Widening only the final assignment would be too late. Arbitrary long coordinates are not supported by this bound.

## Complexity and boundaries

Validation scans all heights and coordinates in O(n) time. All-pairs then takes O(n squared), while each convergence method takes O(n). Both convergence methods retire exactly max(0,n-1) endpoints. The one-step method measures that many pairs; run skipping measures no more. The measured-work fields exclude validation, but these complexity claims include it. Auxiliary space and output size are O(1).

Test empty, singleton, two walls, all zeros, equal endpoints, plateaus, increasing and decreasing heights, full-int heights, nonuniform coordinates, invalid coordinates, input preservation and large arrays. A greedy rule needs both a proof and independent tests. Passing the two official examples alone is not enough.

## Recognise the pattern and reject lookalikes

Look for a pair objective whose width shrinks inward and whose cap is controlled by one endpoint. Write the inequality before moving a pointer. The [standalone template](../patterns/endpoint-family-dominance.md) packages that reasoning. Stock profit uses a prefix minimum. Rainwater sums per-column contributions. Sorted pair sum uses ordered sums. They are not interchangeable because all four happen to use indices.

## Practice, revision and interview checks

The [practice route](../problem-sets/container-dominance-practice.md) has verified Easy 121, Medium 11 and Hard 42 links, increasing hints and separate original solutions. Existing solutions remain unchanged. This row does not finish later rainwater or linked-list source rows.

Explain why a tall interior wall does not rescue a retired short endpoint. Give a counterexample to moving the taller endpoint. State why candidate values need not rise. Show a zero-height tie. Explain why all optimum pairs can require quadratic output. Derive the same bound for ordered physical coordinates without sorting. Then run the [demo](../src/main/java/atlas/twopointers/ContainerDominanceDemo.java) and compare its counters with your prediction.

[Algorithms compared](../comparisons/container-score-contracts.md) | [Earlier general endpoint pattern](../../patterns/opposite-endpoint-container.md)
