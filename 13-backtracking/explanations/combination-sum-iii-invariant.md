# Why the bounds lose no answer

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

The bounded search returns exactly the sets of k different numbers from 1 to 9 that add up to n. The full walk over all 512 subsets returns the same sets. The two bounds are the only thing that separates them, so the claim to check is that a branch the bounds stop could not have finished with an answer.

![Diagram: The invariant](../diagrams/combination-sum-iii-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Next value is larger"] --> B
 B["Every set in one order"] --> C
 C["Slots bound the depth"] --> D
 D["Smallest sum stops early"] --> E
 E["Largest sum stops early"] --> F
 F["Same answers as the full walk"]
```

</details>

## Why every set appears once

A set of different numbers has one increasing order. The loop always starts at the value after the last choice, so the numbers of an answer are taken in increasing order, and there is exactly one path that builds that set. No other path can build it, because any other order would need a smaller number after a larger one, and the start value forbids that.

## Why the slots bound loses nothing

Suppose a branch has s slots open and starts at value v. If the numbers still available, from v to 9, are fewer than s, then no set of s different numbers can be built from here, so no answer is lost by stopping. The lesson checks the same fact through the smallest possible sum: if the smallest s values from v already pass n, every other choice passes n too, because a larger start only increases that sum.

## Why the sum bounds lose nothing

Two sums decide a branch. The smallest sum the open slots can reach is v plus the values after it. If it is larger than what is left of n, every completion overshoots, so the branch holds no answer. The largest sum the open slots can reach is the top values up to 9. If it is smaller than what is left of n, every completion undershoots, so the branch holds no answer either.

Both bounds are statements about all completions of a branch, not about one completion, which is why they can be applied before any take.

## What the tests hold this to

The test compares the bounded search and the full walk on 300 random pairs of k and n, and it compares the count of the bounded search against a table over the numbers and against a mask over the subsets. It also checks every answer of every pair for the three properties the claim rests on: the size is k, the sum is n, and the numbers are strictly increasing and inside 1 to 9. A bound that lost an answer would show up as a smaller count than the table gives.

## The same argument elsewhere

The argument does not depend on the numbers being 1 to 9. It needs an ordered list of choices, a size that must be met exactly, and a sum that must be met exactly. The same two sums appear in the practice problems as a walk over a range, as the count of combinations a design class hands out, and as the deletion budget of a bracket repair.
