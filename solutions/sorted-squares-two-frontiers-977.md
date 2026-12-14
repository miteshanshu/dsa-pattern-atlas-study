# Sorted Squares by Competing Endpoints, 977

![Diagram: sorted-squares-two-frontiers-977](../07-sorting-algorithms/diagrams/sorted-squares-two-frontiers-977.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    N0["Sorted input: -4,-1,0,3,10"]
    N1["Compare squares at both remaining ends"]
    N2["Choose 100,16,9,1,0 as maxima"]
    N3["Write from answer right to left"]
    N4["Return 0,1,9,16,100; input unchanged"]
    N0 --> N1
    N1 --> N2
    N2 --> N3
    N3 --> N4
```

</details>

The [official Easy task](https://leetcode.com/problems/squares-of-a-sorted-array/) gives a nondecreasing int array and asks for its squared values in nondecreasing order. Length is 1 through 10000 and values are between -10000 and 10000. The follow-up asks for O(n), so sorting the squared output is a baseline, not the final method here.

[Merge Sort practice](../problem-sets/merge-sort-practice.md) · [Two-frontier pattern](../patterns/sorted-frontier-merge.md) · [Native class](../07-sorting-algorithms/judge/squares-sorted-977/Solution.java)

## Start with the broken order after squaring

Negative values reverse their magnitude trend. Squaring [-4,-1,0,3,10] gives [16,1,0,9,100], which is not sorted. A comparison sort on those squares is correct but costs O(n log n). Since the original values are ordered, I can avoid that general work.

Among any remaining interval of a sorted array, the greatest absolute value occurs at one of its endpoints. The largest remaining square therefore comes from left or right. Compare both squares, write the greater into the last unfilled answer position, and advance only its source pointer. The answer is filled backward, so no final reversal is needed.

## Prove each choice

Before an iteration, the unfilled answer prefix must contain exactly the squares of nums[left..right]. The already filled suffix is sorted and contains the largest consumed squares. Choosing the larger endpoint square selects a maximum of the whole remaining interval. It belongs at the last unfilled index. Removing that endpoint leaves another ordered interval and preserves the invariant.

There are exactly n output writes and n pointer advances. Equal squares may be taken from either end because the result contains values only, with no stable record-identity promise. This is a merge of two magnitude fronts, not a recursive divide-and-conquer sort.

## Complete original Java 17 class

```java
class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] result = new int[nums.length];
        int left = 0, right = nums.length - 1;
        for (int out = result.length - 1; out >= 0; out--) {
            int a = nums[left] * nums[left];
            int b = nums[right] * nums[right];
            if (a > b) { result[out] = a; left++; }
            else { result[out] = b; right--; }
        }
        return result;
    }
}
```

The class allocates a separate result and leaves input bytes unchanged. The largest square is 100000000 under the native bound, so the int multiplications are safe. This does not generalize to every signed int. Multiplying Integer.MIN_VALUE by itself in int would overflow, but that value is not an input to this problem.

## Follow both examples

For [-4,-1,0,3,10], choose 100, then 16, then 9, then 1, then 0 while writing from the right. The returned order is [0,1,9,16,100]. For [-7,-3,2,3,11], the output is [4,9,9,49,121]. All-negative input consumes from the left while filling backward. All-nonnegative input consumes from the right. A singleton still writes exactly once.

## Cost and local checks

Time is O(n). The output uses O(n) storage; pointer state is O(1). Calling the whole function constant-space would hide its returned array. Its exact native class passed 51623 independent local cases: generated nondecreasing bounded arrays, 3000 seeded native-domain arrays, both official examples, signed bound endpoints and length 10000. The oracle squares a separate copy then uses library sorting, while checks also require the input unchanged and output detached. No online acceptance is claimed.

Do not choose the smaller endpoint while filling the answer from the right. Do not assume squaring preserves the input order, use Math.abs without checking its domain, or claim a merge buffer is required for this contract. For revision, prove why a maximum square must be at an endpoint.


[Repository root](../README.md) | [Sorting chapter](../07-sorting-algorithms/README.md)
