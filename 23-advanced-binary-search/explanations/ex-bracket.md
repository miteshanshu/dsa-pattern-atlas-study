# Why doubling finds the bound

## The invariant

Two indices are carried through the whole walk. The first is the last index known to fail, and it starts at nothing: index zero is tested once, and if it already passes then the answer is zero and the expansion never runs. The second is the first index known to pass, and it starts at the first probe that passes.

The expansion keeps the first at half the probe. That is why the halving starts there: the probe doubled from that index, so that index was probed and failed, and everything before it fails too because the array is sorted.

## Why the halving cannot miss

Inside the bracket the failing side is a prefix and the passing side is a suffix, with no gap, because the values are ordered. A middle probe therefore decides the whole half it sits in: failing, it and everything before it go; passing, it stays and everything after it may go.

That is the same invariant every halving in this chapter uses, and the expansion only supplies its two ends. The difference is that the ends cost a logarithm of the distance rather than being handed over.

## The end of the array

The probe can run past the last index, and the bracket then closes at that index. If it passes, the answer is at or before it and the halving finds where. If it fails, no index passes and the answer is minus one.

Refusing to handle that case is the usual mistake: a walk that stops the expansion at the last index without testing it reports a bracket that has no passing side at all, and the halving then returns the last index whether or not it passes.

## The equality check

A lower bound is the first index at or above the target, so it answers a search only after an equality check. A target that is absent lands on the next value above it, which is a real index and looks like an answer. The check is one read, and it is the difference between a bound and a search.

![Diagram: the bracket and the two ways it can close](../diagrams/ex-bracket.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Probe one: passes?] -->|yes| B[Answer zero]
    A -->|no| C[Double until it passes or passes the end]
    C --> D[Last failing index stays at half the probe]
    C --> E[First passing index at the probe or the end]
    D --> F[Halve the bracket]
    E --> F
    F --> G{Any index passes?}
    G -->|no| H[Minus one]
    G -->|yes| I[First index at or above the target]
```

</details>

## What it costs

The expansion costs one probe per doubling, which is the logarithm of the answer's index, and the halving costs one probe per halving of the bracket, which is the same logarithm again. The walk is therefore proportional to the logarithm of the index, with a small constant: the probe count is at most twice the logarithm.

## Where to read next

- [The row itself](../notes/22-exponential-search.md)
- [Two bounds inside the bracket](../explanations/ex-bounds.md)
- [The guide](../../patterns/exponential-bracketing-then-lower-bound.md)
- [Chapter 23](../README.md)
