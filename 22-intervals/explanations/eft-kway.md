# The k-way merge

## The rule

One cursor per schedule names the first interval not yet taken. A heap over those k fronts gives the smallest start in one read, and emitting it advances only that schedule's cursor by one place.

```java
    /** The k-way merge of schedules that are each sorted by start, as one sorted list. */
    public static int[][] mergeSchedules(int[][][] schedules) {
        PriorityQueue<int[]> fronts = new PriorityQueue<>(
                (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        for (int s = 0; s < schedules.length; s++) {
            if (schedules[s].length > 0) {
                fronts.add(new int[] {schedules[s][0][0], schedules[s][0][1], s, 0});
            }
        }
        List<int[]> out = new ArrayList<>();
        while (!fronts.isEmpty()) {
            int[] front = fronts.poll();
            out.add(new int[] {front[0], front[1]});
            int next = front[3] + 1;
            if (next < schedules[front[2]].length) {
                fronts.add(new int[] {schedules[front[2]][next][0], schedules[front[2]][next][1], front[2], next});
            }
        }
        return out.toArray(new int[0][]);
    }
```

## Why one heap is enough

Each schedule is sorted by start, so the smallest interval not yet taken is always one of the k fronts. The heap holds exactly the fronts, never an interval behind one, so it never grows past the number of schedules, and taking an interval costs one repair down the heap.

## Why the fronts are enough

An interval that is not a front has a front before it in the same schedule with a start no larger, so it cannot be the smallest untaken interval. That is the invariant the merge relies on, and it is why no cursor ever has to look behind itself.

## What it costs

The merge emits every interval once and repairs the heap after each, so the cost is the intervals times the logarithm of the number of schedules. Merging the schedules two at a time instead would compare an interval again in every round.

## When a heap is the wrong tool

With two schedules a single comparison of the two fronts is cheaper than a heap, and with schedules already interleaved by start the cursors can be walked in order without one. The heap earns its place when the number of schedules is large and unknown.

## Where to read next

- [Reading the gaps](../explanations/eft-gaps.md)
- [K-way merge with source cursors](../../07-sorting-algorithms/patterns/k-way-merge-cursors.md)
- [K-way merge by heap](../../patterns/k-way-merge-by-heap.md)

![Diagram: the k-way merge](../diagrams/eft-kway.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One cursor per schedule] --> B[The heap picks the smallest front]
    B[The heap picks the smallest front] --> C[Emit that interval]
    C[Emit that interval] --> D[Advance only its cursor]
    D[Advance only its cursor] --> E[Costs the intervals times log k]
```

</details>
