[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Why a pair cancels

## The identity

`v ^ v` is zero for every value, because every bit agrees with itself. And `0 ^ v` is `v`, because zero has no bit to disagree with. So a pair contributes nothing to the fold and the single value contributes itself.

## The same identity seen twice

XOR is its own inverse: applying the same value twice returns what you started with. That is why a pair cancels, and it is also why folding the answer back into the array returns zero.

## What the counters say

The fold reads every value, so its steps are the length of the array. The pairs it cancelled are half of the values that are not the single one, which is `(length - 1) / 2` for a well-formed array. Those two numbers are what the demo prints beside the survivor.

## Where it goes wrong

- Thinking the pair must be adjacent, when order does not matter.
- Using the count of pairs as the number of steps.
- Forgetting that the identity needs equal values, not equal parity.

![Diagram: pairs cancel, four remains](../diagrams/xr-cancel.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four one two one two] --> B[Pairs cancel]
  B --> C[Four remains]
  C --> D[One pass, no extra memory]
```

</details>
