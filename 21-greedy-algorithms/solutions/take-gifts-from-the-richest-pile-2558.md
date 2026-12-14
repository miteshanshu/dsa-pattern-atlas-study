[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 2558. Take Gifts From the Richest Pile

## The statement

Every second, choose the pile with the most gifts and replace it with the floor of its square root. Return the gifts left after the given number of seconds.

## Hints

1. The fullest pile gives the most away, so it is the one to take from.
2. Keep the piles in a max-heap so the fullest is always on top.
3. Replace the root with its square root and repeat for the given number of seconds.

## The solution

```java
package atlas.greedy;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Takes gifts from the fullest pile each second, leaving the square root behind.
 *
 * <p>Every second the pile that gives the most is the one with the most gifts, and the replacement is the
 * floor of its square root, so taking from the largest each time is the choice that removes the most. A heap
 * of piles keeps the largest on top, and the answer is what is left after the given number of seconds.</p>
 */
public final class Q2558 {

    private Q2558() {
    }

    /** The gifts left after the given number of seconds. */
    public static long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int pile : gifts) {
            heap.add(pile);
        }
        for (int second = 0; second < k && !heap.isEmpty(); second++) {
            int top = heap.poll();
            heap.add((int) Math.sqrt(top));
        }
        long left = 0;
        for (int pile : heap) {
            left += pile;
        }
        return left;
    }

    /** The gifts left by rescanning the piles each second instead of keeping a heap. */
    public static long simulate(int[] gifts, int k) {
        int[] piles = gifts.clone();
        for (int second = 0; second < k; second++) {
            int biggest = 0;
            for (int at = 1; at < piles.length; at++) {
                if (piles[at] > piles[biggest]) {
                    biggest = at;
                }
            }
            piles[biggest] = (int) Math.sqrt(piles[biggest]);
        }
        long left = 0;
        for (int pile : piles) {
            left += pile;
        }
        return left;
    }
}
```

## What it costs

One heap of the piles and one root replacement per second, so a logarithmic step per second and one heap of the piles.

## On the official examples

- Piles 25, 64, 9, 4 and 100 with four seconds leave 29.
- Four piles of 1 with four seconds leave 4, because the square root of 1 is 1.

## Why the fullest

The replacement only ever shrinks a pile, so the fullest pile stays the one that gives the most away, and taking from anything else would give less for the same second. The heap is what makes finding it cheap, and the answer is the sum of what is left.

![Diagram: root the fullest pile](../diagrams/huf-solution-2558.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Each second takes from the fullest pile"] --> B["The fullest gives the most"]
 B --> C["Replace it with its square root"]
 C --> D["The answer is what is left"]
```

</details>

## Where to read next

- [Huffman merging](../../patterns/huffman-merging.md)
- [Minimum Operations to Halve Array Sum](minimum-operations-to-halve-array-sum-2208.md)
- [The practice route](../problem-sets/huf-practice.md)
