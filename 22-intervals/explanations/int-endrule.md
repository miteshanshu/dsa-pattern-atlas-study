# Why the end decides the move

## The claim

After reading the stretch two intervals share, the pointer of the interval that ends first is the one that moves, and the other stays.

## The argument

Every interval after the current one in the other list starts at or after that list's own current start, and the list is sorted, so its start is no earlier than the current interval's start. If the interval that ends first ends before those later intervals begin, no later interval in the other list can reach back to it, so it has no more partners and can be retired. The interval that stays may still meet the next interval of the other list, which is why it is not the one that moves.

## What a wrong move would cost

Moving the wrong pointer retires an interval that still had partners, and the walk then silently misses stretches: the answer comes back shorter than the truth with no error anywhere. That is why the tests compare the walk with a search over every pair of intervals on two hundred random lists.

```java
    /** The stretches two sorted lists of closed intervals share, in order. */
    public static List<int[]> intersect(int[][] first, int[][] second) {
        List<int[]> shared = new ArrayList<>();
        int left = 0;
        int right = 0;
        while (left < first.length && right < second.length) {
            int start = Math.max(first[left][0], second[right][0]);
            int end = Math.min(first[left][1], second[right][1]);
            if (start <= end) {
                shared.add(new int[] {start, end});
            }
            if (first[left][1] < second[right][1]) {
                left++;
            } else {
                right++;
            }
        }
        return shared;
    }
```

## The same rule in the touching case

Two intervals that share a single point end and begin at the same instant, so the interval that ends at that instant is retired after the point is read. The point is still emitted, because the closed reading counts it, and the half-open reading drops it without changing the move.

## What it costs

One advance per step and at most the two lengths together, so the walk is linear in the input once the lists are sorted.

![Diagram: why the end decides](../diagrams/int-endrule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read the shared stretch] --> B[The one that ends first]
    B[The one that ends first] --> C[Nothing later can reach it]
    C[Nothing later can reach it] --> D[So its pointer moves]
```

</details>
