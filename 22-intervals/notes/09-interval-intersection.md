# 9. Interval Intersection

## The problem in one line

Two sorted lists of intervals are given, and the question is every stretch they share. The answer comes from one pointer per list: the stretch two intervals share runs from the later start to the earlier end, and the interval that ends first is the one whose pointer moves, because nothing later in the other list can reach back to it.

## The walk

At every step the two pointers name one interval from each list. Their shared stretch is the later of the two starts to the earlier of the two ends, and it counts only when that start is no later than that end. Then the pointer of the interval that ends first moves forward.

## Why the end decides the move

An interval that ends first cannot meet anything later in the other list, because every later interval there starts after this one ends. So moving its pointer loses nothing, and moving the other one could skip a pairing. That is the whole argument, and it is why one pass is enough.

## The touching point

Two intervals that meet at one instant share that instant, so the closed reading emits a stretch of length zero and the half-open reading drops it. The row prints both counts, and the lesson shows why they differ: three of its six stretches are single points.

## On the lesson runs

The lesson is four intervals from 0 to 25 and four from 1 to 26, which share six stretches, from 1 to 2 through 25 to 25, totalling 11 in length, with three of the six being single points. Two lists that never meet share nothing. A single interval 1 to 5 against 5 to 8 shares the point 5, which is one stretch of length zero and no stretch at all under the half-open reading. One interval 1 to 10 against 2 to 3 and 4 to 5 shares both inner stretches, and an empty list shares nothing.

## The code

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

## What it costs

Two sorts are already given, so the walk itself is one step per advance, and the number of advances is at most the two lengths together. The extra space is the answer list.

## What the walk does not answer

The walk says what the two lists share, not what either covers alone. Union and difference are different readings, and the chapter keeps them apart.

## Where to read next

- [Practice](../problem-sets/int-practice.md)
- [The ledger](../worked-examples/int-ledger.md)
- [The readings side by side](../comparisons/int-forms.md)
- [Two pointers for ordered streams](../../patterns/two-pointer-ordered-merge.md), the guide for the two-stream advance
- [Chapter 22](../README.md)

![Diagram: Interval Intersection](../diagrams/09-interval-intersection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One pointer per list] --> B[Later start to earlier end]
    B[Later start to earlier end] --> C[Starts no later than it ends]
    C[Starts no later than it ends] --> D[Move the one that ends first]
```

</details>
