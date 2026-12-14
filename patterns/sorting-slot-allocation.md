[Patterns](../README.md) | [Repository root](../README.md)

# Sorting + Slot Allocation

![Diagram: sort by value and place each job in the latest free slot](diagrams/sorting-slot-allocation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Every job takes one slot and has a deadline] --> B[Sort the jobs by what they pay]
  B[Sort the jobs by what they pay] --> C[Place each one in the latest free slot at or before its deadline]
  C[Place each one in the latest free slot at or before its deadline] --> D[No free slot means the job is dropped]
  D[No free slot means the job is dropped] --> E[A parent array jumps to the next free slot]
```

</details>

## Central idea and why it works

The resource here is time, and every job takes exactly one unit of it and may start no later than its deadline. What is left to decide is which jobs to take, and the answer is to sort them by what they pay and place each one as late as it can go.

The exchange argument has two steps. First, taking a job never hurts if a slot exists for it, because every job is worth something and spends one slot. Second, the slot to use is the latest one at or before the deadline: a job with a later deadline can use any slot an earlier one could, so spending the latest possible slot leaves the earlier slots for jobs that cannot use anything else. Sorting by profit and taking the latest free slot is therefore safe, and the pass is one look per job.

The parent array is the same idea with the walking removed. When a slot is taken it is pointed at the slot before it, and a lookup follows those pointers until it lands on a free slot, which is the union-find find with path halving. The answer is identical and the work per lookup collapses to almost nothing after the first.

## Complexity and when to choose it

The sort costs the jobs times the logarithm of the jobs. The slot array can then walk back one slot at a time, which is the jobs times the deadlines in the worst case; the parent array makes each lookup nearly constant, so the whole reading is the sort. Choose the plain slot walk when the deadlines are small, and the parent array when they are not.

Choose this rule when the resource is a fixed number of slots and each job needs one of them. It is not the same as a knapsack: jobs cannot be split, and a job's deadline is a limit on where it goes rather than a weight.

## Template implementation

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

## Pitfalls

- Sorting by deadline instead of by profit. The deadline decides where a job goes, not whether it is worth taking.
- Taking the earliest free slot. It uses up the slots that jobs with tight deadlines need.
- Capping the deadline without noticing. A deadline past the last slot has to be read as the last slot, or the reading walks off the array.
- Forgetting the slot count in the check. A set of five jobs is not schedulable in four slots however generous the deadlines look, which is exactly the mistake an oracle without the cap makes.
- Treating a job's profit as a weight. Nothing is divided here, so a ratio is not the key; the profit alone is.

## Where to read next

- [Job Sequencing With Deadlines](../21-greedy-algorithms/notes/05-job-sequencing-with-deadlines.md)
- [Why the latest free slot is safe](../21-greedy-algorithms/explanations/jseq-slots.md)
- [The parent array that jumps to a free slot](../21-greedy-algorithms/explanations/jseq-union.md)
- [Minimum Number of Moves to Seat Everyone](../21-greedy-algorithms/solutions/minimum-number-of-moves-to-seat-everyone-2037.md)
- [Exchange Argument](exchange-argument.md)
