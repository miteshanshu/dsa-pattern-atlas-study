# Two forward target searches after fixing the first value

[Two pointers](../README.md) | [Repository](../../README.md)

[Easy 2367 Number of Arithmetic Triplets](https://leetcode.com/problems/number-of-arithmetic-triplets/) supplies a strictly increasing int array, length 3 through 200, values 0 through 200 andpositive diff&lt;=50. Return the number of i&lt;j&lt;k with both adjacent differences equal to diff. The native class uses exactly this promise and does not sort or mutate input.

## Baseline and recognition

Three loops over i&lt;j&lt;k check both differences. That is O(n cubed) time and constant control space. Strict increase lets a fixed first value determine secondValue=firstValue+diff and thirdValue=firstValue+2 times diff. Each target has at most one position. Binary search could locate each in O(log n), giving O(n log n). Because the targets increase as first advances, two forward cursors reduce the total search movement to O(n).

Keep second at least first+1. Move it until the value is at least the second target or the array ends. Keep third at least second+1, then move to at least the third target. Credit one only when both cursors are in bounds and both equalities hold. Stopping at a larger value is not a match.

## Proof and termination

For a fixed first position, second stops at the smallest legal position whose value is at least firstValue+diff. The next first value and its target cannot be smaller, so positions already passed by second cannot become later matches. Resetting second to at least first+1 also enforces distinct positions.

Third skips values below the nondecreasing target firstValue+2 times diff and stays after second. If second overshoots its current target, it is still a lower bound on the second position of every later valid match. Every later valid third must lie after that later second. Advancing third beyond the current second therefore cannot discard a future valid third. On a match, strict increase makes both later positions unique. The equality and bounds checks credit exactly that triple.

Each cursor increases at most n times. The first loop also has n iterations, so total time is O(n), space O(1). This bound includes the complete native method because no sorting or copying happens. Official bounds make first+2 times diff at most 300, safe in int. A general full-int API would widen these target calculations.

## Official dry runs

For [0,1,4,6,7,10], diff 3, first 1/value 1 finds 4 and 7 atpositions 2 and 4. First 2/value 4 finds 7 and 10 at 4 and 5. Other first values miss at least one target. Count 2. For [4,5,6,7,8,9], diff 2, starts 4 and 5 find (6,8) and (7,9), count 2.

## Complete native Java

```java
class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int second = 0, third = 0, count = 0;
        for (int first = 0; first < nums.length; first++) {
            second = Math.max(second, first+1);
            while (second < nums.length && nums[second] < nums[first]+diff) second++;
            third = Math.max(third, second+1);
            while (third < nums.length && nums[third] < nums[first]+2*diff) third++;
            if (second < nums.length && third < nums.length
                    && nums[second] == nums[first]+diff && nums[third] == nums[first]+2*diff) count++;
        }
        return count;
    }
}
```

## Boundaries and validation

The cursor reaching n is handled by bounds checks before array reads. Positive diff and strict increase imply first&lt;second&lt;third for any match. If duplicates or negative diff are allowed, this proof and count are not valid unchanged. Do not sort and silently change an index-sensitive extension. Two official examples,30000 seeded independent three-loop queries and maximum legal length pass locally. No online acceptance is claimed. Read the [practice hints](../problem-sets/fixed-anchor-triples-practice.md), [main note](../notes/04-three-sum.md) and [state comparison](../comparisons/fixed-anchor-versus-cardinality-state.md).

![Diagram: arithmetic-2367](../diagrams/arithmetic-2367.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Fix first value x"] --> B["Seek x+diff after first"]
 B --> C["Seek x+2diff after second"]
 C --> D{"Both exact matches?"}
 D -->|Yes| E["Credit one triple"]
 D -->|No| F["Credit none"]
 E --> G["Advance first, targets rise"]
 F --> G
```

</details>

[Editable diagram](../diagrams/arithmetic-2367.mmd).
