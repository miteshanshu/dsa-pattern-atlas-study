[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 1665. Minimum Initial Energy to Finish Tasks

## The statement

Every task spends some energy and needs a certain amount in hand before it can start, and the tasks may be done in any order. Return the least energy needed before the first task so that all of them can be finished.

## Hints

1. The answer is the worst moment of the chosen order, which is the energy already spent plus what the current task needs to start.
2. A task that needs much more than it spends should come early, while there is still energy to show for it.
3. Sorting by the gap between what a task needs and what it spends, largest gap first, makes that worst moment as small as it can be.

## The solution

```java
package atlas.greedy;

import java.util.Arrays;

/** LeetCode 1665. Minimum Initial Energy to Finish Tasks. */
public final class Q1665 {

    private Q1665() {
    }

    /**
     * Returns the least energy needed before the first task.
     *
     * @param tasks pairs of the energy a task spends and the energy needed to start it
     * @return the least starting energy that finishes every task
     */
    public static int minimumEffort(int[][] tasks) {
        int[][] byGap = tasks.clone();
        Arrays.sort(byGap, (one, other) -> Integer.compare(
                other[1] - other[0], one[1] - one[0]));
        long spent = 0;
        long needed = 0;
        for (int[] task : byGap) {
            needed = Math.max(needed, spent + task[1]);
            spent += task[0];
        }
        return (int) needed;
    }
}
```

## What it costs

The sort costs the tasks times the logarithm of the tasks, and the pass after it is one look per task, so the reading is the sort. Two running totals are kept, and both are held in a wider type because the energy adds up past a small integer.

## On the official examples

- Tasks [1, 2], [2, 4] and [4, 8]: the order with the largest gaps first needs 8, which is the last task's need plus nothing spent before it.
- Five tasks mixing cheap and expensive ones need 32, which is reached at the last task.
- Six tasks with gaps of six each need 27.

## Why the gap is the key

At any point the energy in hand is the starting energy minus what has been spent, so a task is affordable when the starting energy is at least the spent total plus its need. The order that keeps that maximum smallest is the one that puts the tasks with the largest gap between need and spend first, because those are the tasks that gain the most from arriving while the total spent is still small. Swapping two neighbouring tasks that disagree with that order never raises the maximum, which is the exchange argument, and repeating the swap leaves the sorted order.

That is the row's shape again: an order computed from one number per job, and an exchange argument that says the order is safe. What is different is the number: the sequencing row sorts by what a job pays, and this one sorts by what a task demands of the energy still in hand.

![Diagram: Sort by the gap and track the worst moment](../diagrams/jseq-solution-1665.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the tasks by the gap they leave] --> B[Keep the energy spent so far]
  B[Keep the energy spent so far] --> C[The worst moment is spent plus need]
  C[The worst moment is spent plus need] --> D[The answer is that maximum]
```

</details>

## Where to read next

- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
- [Minimum Number of Moves to Seat Everyone](minimum-number-of-moves-to-seat-everyone-2037.md)
- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
