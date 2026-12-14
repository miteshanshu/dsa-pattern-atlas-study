[Queue](../README.md) | [Repository root](../../README.md)

# 1984. Minimum Difference Between Highest and Lowest of K Scores

## What the problem asks

Scores are given along with a count `k`, and any `k` of the scores may be chosen. The question is the smallest gap between the highest and the lowest of the chosen scores.

The official contract is at https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/ and its examples answer `0` and `2`.

## Three hints, in order

- Only the two ends of a chosen set matter, so the middle scores of the set are irrelevant.
- Sorting puts any chosen set's best replacement next to each other, so only neighbouring scores need to be considered.
- So the answer is the smallest gap between two scores `k` places apart in the sorted array.

## The solution

```java
    public int minimumDifference(int[] nums, int k) {
        if (k <= 1) {
            return 0;
        }
        int[] scores = nums.clone();
        Arrays.sort(scores);
        int best = Integer.MAX_VALUE;
        for (int start = 0; start + k <= scores.length; start++) {
            best = Math.min(best, scores[start + k - 1] - scores[start]);
        }
        return best;
    }
```

The clone keeps the caller's array untouched, and the early return covers a `k` of one, where the highest and the lowest are the same score.

## What it costs

- One sort of the scores, which dominates the cost.
- One pass over the sorted array.
- A copy of the scores, so the input is not modified.

## What the tests check

- Both official examples.
- A `k` equal to the whole array, repeated scores, and a pair.


![Diagram: sort, slide, keep the gap](../diagrams/sw-min-solution-1984.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Sort the scores"]
 A --> B["Slide a window of k"]
 B --> C["Keep the smallest gap"]
```

</details>
