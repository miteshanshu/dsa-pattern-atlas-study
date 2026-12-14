[Greedy Algorithms](../README.md) | [Repository root](../../README.md)

# The parent array that jumps to a free slot

## The walking problem

The plain reading finds a job's slot by starting at its deadline and stepping back while the slots are taken. On a list where the early slots fill first, that walk can cross the same run of taken slots once per job, which is why a thousand jobs walked 119339 slots on the ledger's run while taking only 399 jobs.

## The parent array

Keep one number per slot: where to look next if this slot is taken. Every slot starts pointing at itself, which means free. When a slot is taken it is pointed at the slot before it, and a lookup follows the pointers until it lands on a slot that still points at itself. That is the union-find find, and it answers the same question the walk answers, in almost constant time.

Two details make it work. The first is that pointing a taken slot at the slot before it keeps the invariant that following pointers from any slot reaches the largest free slot at or before it, which is exactly the slot the reading wants. The second is path halving: as the lookup walks, it can point each slot it passes at its own parent's parent, so repeated lookups get shorter. The compiled reading does that in one line of the loop.

## What it costs

Each job costs one sort position and one lookup, and the lookups are almost constant after path halving, so the whole reading is the sort. The array is one integer per slot, which is the same space as the flag array it replaces.

## Where the two readings agree and differ

They agree on the answer, always: the same jobs in the same slots, and the tests check the profit and the count on random inputs. They differ in the work and in the steps the ledger counts. The plain reading's steps include the slots it walked past; the parent reading's steps are one per job, which is why the ledger prints both numbers side by side.

## When the plain walk is enough

When the deadlines are small, the walk never goes far and the parent array is more machinery than the problem needs. The walk is also easier to check by hand, which is why the row teaches it first and the parent array second.

![Diagram: The parent array and its jumps](../diagrams/jseq-union.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A slot that is taken points at the slot before it] --> B[A lookup follows the pointers]
  B[A lookup follows the pointers] --> C[It lands on the largest free slot]
  C[It lands on the largest free slot] --> D[Path halving shortens the next lookup]
```

</details>

## Where to read next

- [The row that teaches the reading](../notes/05-job-sequencing-with-deadlines.md)
- [Why the latest free slot is safe](jseq-slots.md)
- [Sorting + Slot Allocation](../../patterns/sorting-slot-allocation.md)
- [The ledger of this row](../worked-examples/jseq-ledger.md)
- [The two readings compared](../comparisons/jseq-forms.md)
