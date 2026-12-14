# 1046. Last Stone Weight

## The statement

Stones with weights. Each round smashes the two heaviest together: equal weights vanish, unequal ones leave the difference. Return the weight of the last stone, or zero when none is left.

## Hints

1. Each round needs the two heaviest stones, which is a max heap's front twice.
2. Push the difference back unless it is zero.
3. Stop when at most one stone is left.

## The solution

```java
    /** The weight of the last stone, or zero when none is left. */
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            heap.add(stone);
        }
        while (heap.size() > 1) {
            int first = heap.poll();
            int second = heap.poll();
            if (first != second) {
                heap.add(first - second);
            }
        }
        return heap.isEmpty() ? 0 : heap.peek();
    }
```

## Why the greedy round is the whole answer

The rule of the game names the two heaviest stones, so there is no choice to make beyond reading them. The only thing to get right is that the difference goes back into the heap and that equal weights add nothing.

## What it costs

One heap of the stones, then at most one round per stone, each costing the logarithm of the stones. The heap shrinks by one or two every round.

## The empty and single cases

No stones answer zero, and one stone answers itself, which is why the loop stops at one and the empty heap is read as zero.

![Diagram: the last stone](../diagrams/mev-solution-1046.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Max heap of stones] --> B[Take the two heaviest]
    B[Take the two heaviest] --> C[Push their difference]
    C[Push their difference] --> D[Stop with one or none]
```

</details>
