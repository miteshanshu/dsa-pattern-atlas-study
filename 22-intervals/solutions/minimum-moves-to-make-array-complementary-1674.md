# 1674. Minimum Moves to Make Array Complementary

## The statement

An array of even length and a limit. A move replaces one value with any value from one to the limit. Return the fewest moves that make every mirrored pair add to the same total.

## Hints

1. A pair already adding to the target costs nothing; a pair that can reach it with one change costs one; every other pair costs two.
2. Every pair can reach a window of sums with one change, and only its own sum for free.
3. A difference array over the sums turns those ranges into one scoring sweep.

## The solution

```java
    /** The fewest moves that make every mirrored pair add to the same value. */
    public static int minMoves(int[] nums, int limit) {
        int[] diff = new int[2 * limit + 2];
        int pairs = nums.length / 2;
        for (int i = 0; i < pairs; i++) {
            int low = Math.min(nums[i], nums[nums.length - 1 - i]);
            int high = Math.max(nums[i], nums[nums.length - 1 - i]);
            diff[2] += 2;
            diff[2 * limit + 1] -= 2;
            diff[low + 1] -= 1;
            diff[high + limit + 1] += 1;
            diff[low + high] -= 1;
            diff[low + high + 1] += 1;
        }
        int best = pairs;
        int running = 0;
        for (int sum = 2; sum <= 2 * limit; sum++) {
            running += diff[sum];
            best = Math.min(best, running);
        }
        return best;
    }
```

## Why the marks move by one and two

Every pair starts at two moves, so the whole range of sums starts at two. Inside the window a pair can reach with one change the cost drops by one, and at the pair's own sum it drops by one more, which is what the three marks per pair do.

## What it costs

One pass over the pairs to write the marks, then one pass over the possible sums, so the pairs plus the limit, with the marks array one longer than the largest sum.

## The limits

Values run from one to the limit, which is what makes a pair's one-change window a contiguous range of sums; that is the property the difference array relies on.

![Diagram: scoring every target sum](../diagrams/rng-solution-1674.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Each pair marks a range] --> B[Two moves everywhere]
    B[Two moves everywhere] --> C[One move inside a window]
    C[One move inside a window] --> D[Zero at its own sum]
```

</details>
