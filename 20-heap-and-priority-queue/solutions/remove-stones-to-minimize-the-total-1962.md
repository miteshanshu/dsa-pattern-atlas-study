[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# 1962. Remove Stones to Minimize the Total

## The statement

Given the piles of stones and a number of rounds k, remove half of one pile, rounded down, in each round, and return the smallest total the piles can reach. The same pile may be chosen more than once.

## Hints

1. Halving a pile of size p removes p divided by two, rounded down, so the larger the pile the more a round is worth.
2. Taking the largest pile every round is therefore the greedy choice, and it is optimal because any other choice removes no more.
3. The largest pile has to be found again after every round, which is what a heap of the largest gives.

## The solution

```java
import java.util.Collections;
import java.util.PriorityQueue;

/** LeetCode 1962. Remove Stones to Minimize the Total. */
public final class Q1962 {

    private Q1962() {
    }

    /**
     * The smallest total left after removing half of one pile, k times.
     *
     * <p>Halving the largest pile always removes at least as much as halving any other, so a max heap
     * of the piles gives the largest one in constant time and the halved pile goes back for the next
     * round.</p>
     */
    public static int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> largest = new PriorityQueue<>(Collections.reverseOrder());
        for (int pile : piles) {
            largest.add(pile);
        }
        for (int round = 0; round < k; round++) {
            int top = largest.poll();
            largest.add(top - top / 2);
        }
        int total = 0;
        for (int pile : largest) {
            total += pile;
        }
        return total;
    }
}
```

## What it costs

One heap of the piles, so k rounds cost k heap reads and k heap writes, each logarithmic in the number of piles, and the final sum is one pass.

## On the official examples

- The piles 5, 4, 9 with two rounds answer 12: the 9 becomes 5, and then a 5 becomes 3.
- The piles 4, 3, 6, 7 with three rounds answer 12 as well, because the three largest piles lose half of themselves.

## Why the greedy choice is right

A round removes half of the pile it is spent on, so spending it on a smaller pile can never remove more than spending it on a larger one. That exchange argument is the whole proof, and it is why the heap only has to keep the piles ordered by size.

![Diagram: the largest pile loses half](../diagrams/hp-solution-1962.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Put every pile in a heap of the largest] --> B[Take the largest and halve it]
  B --> C[Put the halved pile back]
  C --> D[Repeat exactly k times]
  D --> E[Add what is left]
```

</details>

## Where to read next

- [The guide behind the rule](../../patterns/heap-invariant-and-heapify.md)
- [The set that keeps what came back](smallest-number-in-infinite-set-2336.md)
- [The row that states the rule](../notes/01-min-heap.md)
