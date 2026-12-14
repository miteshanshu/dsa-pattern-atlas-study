# Why every order appears exactly once

[Backtracking](../README.md) | [Repository root](../../README.md)

## The claim

For a set of different values, both forms write every order of those values once and only once, and they write nothing else.

The argument has two halves. The first half says that everything written is an order of the values: the search only ever places a value that is free, so no value is placed twice and no value is invented. The second half says that every order is written: take any order of the values and follow it through the search, choosing at each level the value that the order puts in that slot. That value is free at that moment, because the values before it are exactly the ones the order placed earlier, so the search accepts it. The search reaches the end of the order and records it.

![Diagram: One order, one path](../diagrams/generate-permutations-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["An order of the values"] --> B
 B["Its first value is free"] --> C
 C["The search takes it"] --> D
 D["Its next value is still free"] --> E
 E["The search takes it too"] --> F
 F["Every level accepts"] --> G["The order is recorded once"]
```

</details>

## Why the path is the only one

The search has no choice at a level once the order is fixed: the order names one value for that slot, and the search tries that value among its branches. Two different orders differ in some slot, so their paths separate at that level and never meet again. One order therefore gives one path, and one path records one order. That is why the answers hold no repeat and miss nothing.

## What the swap form adds

The swap form has the same argument with one change of wording. The values that are free are the ones in the tail of the array, and swapping moves a free value into the first free slot without disturbing the values already placed. The undo puts the array back, so the next branch starts from the same free set. Because the swap is its own undo, the array the caller passed in comes back unchanged, which the tests check.

## Repeating values break the claim, and the two fixes restore it

With a repeated value the argument fails at the first half, because two copies of the same value can be placed in swapped slots and produce the same order twice. Both fixes work by making the copies interchangeable instead of distinct: the used-array form sorts the values and refuses to take a copy while an equal copy before it is still free, so the copies are always taken in one fixed order, left to right. The swap form remembers the values already tried in the current slot and skips a repeat. Either way each distinct order has one path, so each appears once.

## What this does not cover

The argument is about a set of values, not about the values being sorted, and it says nothing about how many orders there are. That count is n factorial for different values, which the count method computes, and it is smaller when values repeat.
