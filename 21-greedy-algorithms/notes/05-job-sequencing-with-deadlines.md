[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# 5. Job Sequencing With Deadlines

## The problem in one line

Every job takes one unit of time and must start no later than its deadline, so the most profit comes from sorting the jobs by what they pay and placing each one in the latest slot at or before its deadline.

## The two readings

| Reading | Finds the slot by | Work |
| --- | --- | --- |
| a slots array | walking back one slot at a time | jobs times log of jobs, plus the walking |
| a parent array | following pointers to the next free slot | jobs times log of jobs |

Both readings sort the jobs by profit first. The first keeps a flag per slot and walks backwards from the deadline until it finds a free one; the second keeps a parent pointer per slot and jumps to the next free one, which is the union-find version the source names.

## On the lesson runs

| Case | Profit | Taken |
| --- | --- | --- |
| the lesson jobs | 142 | 3 |
| one job | 40 | 1 |
| three jobs on one slot | 30 | 1 |
| a deadline past the slots | 110 | 2 |
| no jobs | 0 | 0 |

| Case | Slot steps | Parent steps |
| --- | --- | --- |
| the lesson jobs | 8 | 5 |
| a thousand jobs | 119339 | 1000 |

The lesson jobs are deadline 2 worth 100, deadline 1 worth 19, deadline 2 worth 27, deadline 1 worth 25 and deadline 3 worth 15, with three slots. Sorted by profit they are 100, 27, 25, 19 and 15; 100 takes slot 2, 27 takes slot 1, 25 finds both taken and is dropped, 19 is dropped and 15 takes slot 3, so the profit is 142.

The steps are the slots the reading looked at, taken or not, which is why the lesson takes 8 of them: the dropped jobs walked back through taken slots. The parent array answers the same question in 5 steps, one per job, and the thousand-job run shows the gap plainly: 119339 slot steps against 1000 parent steps for the same profit.

The three jobs on one slot are the smallest case that shows the sort doing the work: only the best of the three is taken. The job with a deadline past the slots is the case that needs the cap, because the last slot is the only one it can use.

## The code

```java
    /** Sorts by profit and places every job in the latest free slot at or before its deadline. */
    public static Run bySlots(int[][] jobs, int slots) {
        int[][] byProfit = jobs.clone();
        Arrays.sort(byProfit, (one, other) -> Integer.compare(other[1], one[1]));
        boolean[] used = new boolean[slots + 1];
        int profit = 0;
        int taken = 0;
        int steps = 0;
        for (int[] job : byProfit) {
            steps++;
            int slot = Math.min(job[0], slots);
            while (slot >= 1 && used[slot]) {
                slot--;
                steps++;
            }
            if (slot >= 1) {
                used[slot] = true;
                taken++;
                profit += job[1];
            }
        }
        return new Run(profit, taken, steps);
    }
```

## What it costs

The sort costs the jobs times the logarithm of the jobs. The slot walk adds up to the deadline per job in the worst case, which is why a thousand jobs with four hundred slots walked 119339 slots; the parent array makes each lookup almost constant, so its whole reading is the sort. One array of slots or parents is the only extra space.

![Diagram: Sort by profit and place in the latest free slot](../diagrams/05-job-sequencing-with-deadlines.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the jobs by profit] --> B[Take the latest free slot at or before the deadline]
  B[Take the latest free slot at or before the deadline] --> C[No free slot means the job is dropped]
  C[No free slot means the job is dropped] --> D[A parent array jumps to the next free slot]
```

</details>

## Where to read next

- [Why the latest free slot is safe](../explanations/jseq-slots.md)
- [The parent array that jumps to a free slot](../explanations/jseq-union.md)
- [The two readings and the sort that feeds them](../comparisons/jseq-forms.md)
- [The ledger of this row](../worked-examples/jseq-ledger.md)
- [Practice route: seats and energy](../problem-sets/jseq-practice.md)
- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
