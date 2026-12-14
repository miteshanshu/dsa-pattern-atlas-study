[Stack](../README.md) | [Repository root](../../README.md)

# Worked Example: An Operation Ledger

## The sequence

Six operations on an empty stack, written down as they arrive:

- push `1`
- push `2`
- push `3`
- pop
- top
- pop

The ledger below follows the one-queue form, which rotates at removal time, and the two-queue form, which rebuilds the order at push time. Both are written front to back, so the left end of the queue is the end a dequeue takes from.

## The one-queue ledger

- push `1`: the queue is `1`. No rotations.
- push `2`: the queue is `1 2`. No rotations.
- push `3`: the queue is `1 2 3`. No rotations.
- pop: rotate `1`, then `2`, which gives `3 1 2`, then dequeue `3`. The queue is `1 2`. Two rotations, one pop.
- top: rotate `1`, which gives `2 1`, read `2`, then put it back, which gives `1 2`. One rotation.
- pop: rotate once, which gives `2 1`, then dequeue `2`. The queue is `1`. One rotation, one pop.

Four rotations and two pops, and the stack is left holding `1`.

## The two-queue ledger

- push `1`: the spare queue holds `1`, nothing moves, and the swap leaves the front queue at `1`.
- push `2`: the spare queue holds `2`, `1` moves behind it, and the swap leaves `2 1`. One move.
- push `3`: the spare queue holds `3`, `2` and `1` move behind it, and the swap leaves `3 2 1`. Two more moves.
- pop: dequeue `3`, leaving `2 1`. No moves.
- top: peek `2`. No moves.
- pop: dequeue `2`, leaving `1`. No moves.

Three moves and two pops, and the stack is left holding `1`.

## What the ledger shows

- The same six operations return the same three values in both forms: `3`, `2`, `2`.
- The one-queue form pays four rotations, all of them at the two removals and the read.
- The two-queue form pays three moves, all of them at the second and third pushes.
- Both end with one value, and the value is the first one pushed.

The totals differ here, unlike the shorter lesson sequence, because a top in the one-queue form costs a full rotation pass while a top in the two-queue form costs nothing.

## Checking it against a plain stack

A plain stack on the same six operations returns `3` from the first pop, `2` from the top, and `2` from the second pop, and is left holding `1`. The tests in the package run this comparison over sixty random sequences, which is the ledger above generalised.

![Diagram: the ledger in four steps](../diagrams/qs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push 1, 2, 3"]
 A --> B["Pop rotates twice"]
 B --> C["Pop gives 3"]
 C --> D["Top gives 2"]
```

</details>
