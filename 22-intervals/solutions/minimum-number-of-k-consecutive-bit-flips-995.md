# 995. Minimum Number of K Consecutive Bit Flips

## The statement

A binary array and a window length k. A move flips k consecutive values. Return the fewest moves that make every value one, or -1 when it cannot be done.

## Hints

1. The leftmost zero can only be flipped by a move that starts at it, so that move is forced.
2. A move that starts at a position ends k places later, so its effect can be recorded as two marks.
3. A running count of the moves in force says whether the current value is flipped, which avoids touching k cells each time.

## The solution

```java
    /** The fewest flips of length k that turn every value into one, or -1 when impossible. */
    public static int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int[] flipEnds = new int[n + 1];
        int flips = 0;
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += flipEnds[i];
            int value = nums[i] ^ (active & 1);
            if (value == 0) {
                if (i + k > n) {
                    return -1;
                }
                flips++;
                active++;
                flipEnds[i + k] -= 1;
            }
        }
        return flips;
    }
```

## Why the greedy pass is exact

At the leftmost zero no earlier move can still be in force that would have flipped it, so a move starting there is the only way to fix it. Making the forced move cannot hurt, because any solution has to flip that position with a move starting at it.

## What it costs

One pass over the array with one mark per move, so the array length, and a marks array one longer than the input.

## When it is impossible

A forced move that would run past the end means the leftmost zero can never be fixed, and the pass reports -1.

![Diagram: flipping runs of k](../diagrams/rng-solution-995.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Leftmost zero must flip] --> B[Flip ends k places on]
    B[Flip ends k places on] --> C[A running count says flipped]
    C[A running count says flipped] --> D[Past the end means impossible]
```

</details>
