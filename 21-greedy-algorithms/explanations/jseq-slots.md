[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# Why the latest free slot is safe

## The question

Every job takes one slot and has a deadline, so the answer is a set of jobs that can be laid out in the first slots without any of them starting after its deadline. Two choices are being made at once: which jobs to take, and where each one goes.

## Taking a job never hurts

Every job is worth something and spends exactly one slot, so if a slot exists for a job the reading can take it and the answer only grows. There is no weight, no ratio and no capacity to divide: the only reason to drop a job is that no slot is left for it. That is why the sort is by profit alone.

## The slot to use is the latest one

A job with a deadline of 5 can use any of the first five slots, and a job with a deadline of 2 can use only the first two. So when a job is placed, spending the latest slot it is allowed leaves the earlier ones for the jobs that cannot use anything else. Placing it in the earliest free slot instead spends a slot that a tighter job needed, and the exchange argument makes the difference concrete: any answer that puts a job earlier than it could go can be rewritten with the job moved later and the other jobs shifted back, and every deadline still holds.

## The exchange in full

Take any best answer and let `j` be the most profitable job it leaves out while the reading takes it. If the answer leaves a slot free at or before `j`'s deadline, adding `j` there is possible and improves the answer, which contradicts its being best. Otherwise every slot up to `j`'s deadline is full, so some job `k` in the answer sits in a slot that `j` could use, and `j` pays at least as much as `k` because the reading takes jobs in profit order. Swapping `k` out for `j` keeps the answer the same size and never lowers its profit, and repeating the swap leaves exactly the reading's answer.

## What the deadline does and does not decide

The deadline does not decide whether a job is worth taking; it decides where the job may go. Sorting by deadline instead of by profit still gives a feasible schedule, but a poor one: it fills the early slots in deadline order, so a cheap job with a tight deadline takes the slot a valuable one needed, and the answer is whatever is left rather than the best set that fits.

![Diagram: Why the latest slot is the right one](../diagrams/jseq-slots.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Sort the jobs by profit] --> B[Take the latest slot the deadline allows]
  B[Take the latest slot the deadline allows] --> C[Earlier slots stay free for tighter jobs]
  C[Earlier slots stay free for tighter jobs] --> D[No slot left means the job is dropped]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
- [The parent array that jumps to a free slot](jseq-union.md)
- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
- [Exchange Argument](../../patterns/exchange-argument.md)
- [The ledger of this row](../worked-examples/jseq-ledger.md)
