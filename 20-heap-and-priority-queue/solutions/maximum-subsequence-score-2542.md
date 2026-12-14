[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 2542. Maximum Subsequence Score

## The statement

Given two arrays of the same length and a number k, choose k indexes, add the first array's values at those indexes, and multiply the sum by the smallest of the second array's values at those indexes. Return the largest score possible.

## Hints

1. The smallest second value of the chosen set is what the sum is multiplied by, so it is worth fixing that value and taking the best k first values under it.
2. Sorting the pairs by the second array downwards makes the pair being considered the smallest second value in the set.
3. Under a fixed second value, the best k first values are the largest ones, so a min heap of k values that drops its smallest keeps them.

## The solution

```java
import java.util.Arrays;
import java.util.PriorityQueue;

/** LeetCode 2542. Maximum Subsequence Score. */
public final class Q2542 {

    private Q2542() {
    }

    /**
     * The largest sum of a chosen subsequence of k values times the smallest of its paired values.
     *
     * <p>Sort the pairs by the second array downwards, so that the pair being considered is always the
     * smallest second value in the set. A min heap of the k largest first values keeps the sum as
     * large as it can be, and the smallest of the heap leaves as soon as a better value arrives.</p>
     */
    public static long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (x, y) -> nums2[y] - nums2[x]);
        PriorityQueue<Integer> chosen = new PriorityQueue<>();
        long sum = 0;
        long best = 0;
        for (int i = 0; i < n; i++) {
            int at = order[i];
            chosen.add(nums1[at]);
            sum += nums1[at];
            if (chosen.size() > k) {
                sum -= chosen.poll();
            }
            if (chosen.size() == k) {
                best = Math.max(best, sum * nums2[at]);
            }
        }
        return best;
    }
}
```

## What it costs

One sort of the pairs and one heap of at most k values, so the work is the sort plus one heap step per pair, each logarithmic in k.

## On the official examples

- The firsts 1, 3, 3, 2 with the seconds 2, 1, 3, 4 and k of three answer 12.
- The firsts 4, 2, 3, 1, 1 with the seconds 7, 5, 10, 9, 6 and k of one answer 30.

## Why the heap drops the smallest

Under a fixed second value the sum should be as large as possible, so the k values kept are the k largest. A min heap of exactly k values does that with one comparison: the value it holds at the front is the smallest of the k, so it is the one to drop when a larger value arrives.

![Diagram: the k largest first values](../diagrams/dl-solution-2542.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the pairs by the second value, largest first] --> B[Add the first value to a heap of k]
  B --> C[Drop the smallest when the heap is too big]
  C --> D[When k are held, score the sum against the current second value]
```

</details>

## Where to read next

- [The guide this row writes](../../patterns/sift-down.md)
- [The workers and their rate](minimum-cost-to-hire-k-workers-857.md)
- [The row that teaches the removal](../notes/04-heap-deletion.md)
