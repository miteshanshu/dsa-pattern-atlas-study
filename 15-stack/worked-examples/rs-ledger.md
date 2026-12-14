[Stack](../README.md) | [Repository root](../../README.md)

# Worked Example: Reversing Three Values

## The sequence

Push `1`, push `2`, push `3`, then reverse the stack. Every line below is written from the top of the stack to the bottom, so the left end is what a pop would return.

## Before the reversal

- push `1`: the stack is `1`.
- push `2`: the stack is `2 1`.
- push `3`: the stack is `3 2 1`.

The top is `3` and the bottom is `1`.

## The peel

- `reverse` removes `3`. The stack is `2 1`, and one frame holds `3`.
- `reverse` removes `2`. The stack is `1`, and two frames hold `3` and `2`.
- `reverse` removes `1`. The stack is empty, and three frames hold `3`, `2` and `1`.
- `reverse` finds the stack empty and returns.

Three pops so far, and the stack itself holds nothing.

## The insertion

- The innermost frame inserts `1` into the empty stack, which is one placement. The stack is `1`.
- The next frame inserts `2`: it lifts `1`, pushes `2` on the empty stack, then pushes `1` back. The stack is `1 2`.
- The outermost frame inserts `3`: it lifts `1`, lifts `2`, pushes `3` on the empty stack, then pushes `2` and `1` back. The stack is `1 2 3`.

Three placements, and three more pops while making room, so six pops in total.

## What the ledger shows

- The top is now `1`, and reading from the top gives `1`, `2`, `3`, which is the original order read upwards.
- The counts are three pushes, six pops, three placements and a depth of three, which is exactly the height of the stack.
- Every value was placed once, and no value was lost or duplicated.

## Checking it against a plain stack

A plain stack holding `1`, `2`, `3` read from the bottom gives the same list when the reversal is applied to a copy. The tests in the package run that comparison over fifty random sequences and over every size from zero to eight, and the native harness runs it over eighty more.

![Diagram: the ledger in four steps](../diagrams/rs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push 1, 2, 3"]
 A --> B["Peel 3, then 2, then 1"]
 B --> C["Place 1, then 2, then 3"]
 C --> D["Top is now 1"]
```

</details>
