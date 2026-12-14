[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2530. Maximal Score After Applying K Operations

## The statement

Each operation picks a number, adds it to the score, and replaces it with the ceiling of a third of itself. Return the largest score after exactly the given number of operations.

## Hints

1. An operation adds the chosen number, so the largest number adds the most.
2. The replacement only ever shrinks a number, so the largest stays the best choice at every step.
3. Keep the numbers in a max-heap and take the root each operation.

## The solution

```java
package atlas.greedy;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Scores the most over a fixed number of operations, each taking a number and leaving a third of it behind.
 *
 * <p>An operation adds the chosen number to the score and replaces it with the ceiling of a third of itself,
 * so the number that adds the most is the largest one, and the replacement only ever shrinks. Taking the
 * largest each time is therefore the choice that scores the most, and a heap keeps it on top.</p>
 */
public final class Q2530 {

    private Q2530() {
    }

    /** The largest score after exactly the given number of operations. */
    public static long maxKelements(int[] nums, int k) {
        PriorityQueue<Long> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int value : nums) {
            heap.add((long) value);
        }
        long score = 0;
        for (int step = 0; step < k && !heap.isEmpty(); step++) {
            long top = heap.poll();
            score += top;
            heap.add((top + 2) / 3);
        }
        return score;
    }

    /** The largest score by trying every order of choices, for small rows only. */
    public static long brute(int[] nums, int k) {
        long[] values = new long[nums.length];
        for (int at = 0; at < nums.length; at++) {
            values[at] = nums[at];
        }
        return pick(values, k);
    }

    private static long pick(long[] values, int left) {
        if (left == 0) {
            return 0;
        }
        long best = Long.MIN_VALUE;
        for (int at = 0; at < values.length; at++) {
            long taken = values[at];
            long kept = values[at];
            values[at] = (taken + 2) / 3;
            long rest = pick(values, left - 1);
            values[at] = kept;
            best = Math.max(best, taken + rest);
        }
        return best;
    }
}
```

## What it costs

One heap of the numbers and one root replacement per operation, so a logarithmic step per operation and one heap of the array.

## On the official examples

- Five numbers of 10 with five operations score 50, because a third of 10 rounds up to 4 and the heap keeps choosing the largest.
- Numbers 1, 10, 3, 3 and 3 with three operations score 17.

## Why the largest

Every operation adds whatever it touches, so the operation that adds the most is the one applied to the largest number, and the replacement never makes a number larger than another. So the greedy choice is safe at every step, and the heap is what makes it cheap.

![Diagram: take the largest](../diagrams/rop-solution-2530.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each operation adds one number"] --> B["The largest adds the most"]
 B --> C["Keep a max-heap of the numbers"]
 C --> D["Replace the root with a third of it"]
```

</details>

## Where to read next

- [Huffman merging](../../patterns/huffman-merging.md)
- [Single-Threaded CPU](single-threaded-cpu-1834.md)
- [The row that teaches the reading](../notes/14-connect-ropes.md)
