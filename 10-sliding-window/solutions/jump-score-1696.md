# Solution: Jump Game VI (1696)

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Problem and contract

Official 1696: start at index 0 and jump forward by 1 to `k` positions at a time until you reach the last index. The score is the sum of every visited value, including both ends. Return the maximum score. Official limits: `1 <= nums.length, k <= 100000` and values from -10000 to 10000. Note that `k` can be larger than the array length.

![Diagram: Solution: Jump Game VI (1696)](../diagrams/deque-solution-1696.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["score 0 equals nums 0"] --> B
 B["Expire index before i minus k"] --> C
 C["score i equals nums i plus front score"] --> D
 D["Pop scores at most score i"] --> E
 E["Append i, answer is last score"]
```

</details>

[Editable diagram](../diagrams/deque-solution-1696.mmd).

## Approach

Let `score[i]` be the best total for any path from 0 to `i`. Then `score[i] = nums[i] + max(score[j])` over the `k` positions before `i` that exist. That inner maximum slides one step per index, so keep a deque of indices whose scores never increase from front to back. Before using the front for `i`, expire indices smaller than `i - k`. Compute `score[i]`, pop back entries with score at most `score[i]`, and append `i`.

The deque does not store input values. It stores a computed table. The deque rule is the same, and the proof only needs the entries to be comparable numbers.

## Native code

```java
/** Standalone solution; k may exceed the length, so old indices expire by distance. */
public final class JumpScoreWindow {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] score = new int[n];
        int[] queue = new int[n];
        int head = 0, tail = 0;
        score[0] = nums[0];
        queue[tail++] = 0;
        for (int i = 1; i < n; i++) {
            while (queue[head] < i - k) head++;
            score[i] = nums[i] + score[queue[head]];
            while (tail > head && score[queue[tail - 1]] <= score[i]) tail--;
            queue[tail++] = i;
        }
        return score[n - 1];
    }
}
```

## Complexity

Time O(n). Space O(n) for the score table and the queue array. The largest possible total is 100000 times 10000, which is a billion and fits an `int`, but only barely. The most negative total fits as well.

## What was tested

The native class gives 7, 17 and 0 on the three official examples. It matches a straight DP that checks every reachable earlier position on 3000 random arrays with `k` ranging from 1 to `n + 3`. An array of 100000 values of -10000 with `k = 100000` gives -20000. These are local checks, not an online verdict.

## Mistakes to avoid

Forgetting that `k` can exceed the length. Nothing expires in that case, and that should just work. Seeding the answer from index 1 instead of 0, since the starting value counts. Popping on strictly smaller only is also fine here, since equal scores are interchangeable, but popping on at most-equal keeps the queue shorter.

## A dry run on 1 -1 -2 4 -7 3 with k 2

Official example 1 answers 7. Here are the scores and the deque after each index, front first.

- **index 0.** Score 1. Deque holds index 0.
- **index 1, value -1.** Best earlier score is 1, so the score is 0. Deque holds indices 0 and 1, scores 1 and 0.
- **index 2, value -2.** Index 0 is still within 2 steps. Best earlier score is 1, so the score is -1. Deque holds indices 0, 1 and 2, scores 1, 0 and -1.
- **index 3, value 4.** Index 0 is 3 steps back, so it expires. The best remaining earlier score is 0, so the score is 4. Every stored score is at most 4, so the deque holds only index 3.
- **index 4, value -7.** Best earlier score is 4, so the score is -3. Deque holds indices 3 and 4.
- **index 5, value 3.** Index 3 is 2 steps back, still in reach. The score is 4 plus 3, which is 7.

The path is 1, -1, 4, 3. Notice that index 2 never mattered after index 3 arrived, and the deque dropped it without any special case.

## Common wrong answers

Forgetting to count the starting value. Using the input values, not the scores, inside the deque. Expiring too early or too late by one. Assuming `k` is at most the array length, which the official limits do not promise. Choosing the best of the last `k` scores from a plain scan, which is O(nk) and fails on the largest inputs.

## Why the deque rule still holds

The deque argument needs only comparable numbers that arrive in order. Here those numbers are scores that were computed one step earlier. A later score that is at least as large as an earlier one in reach makes the earlier one useless for every future position, because the later one stays in reach longer. That is the same reasoning as in 239, applied to a table you build as you go.
