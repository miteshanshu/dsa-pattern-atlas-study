[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: four items

## The state space

Four items give sixteen states, from zero to fifteen, and each state is one subset.

## The walk

- State zero is the empty subset.
- State ten is `1010`, which holds item one and item three.
- Add item three to state ten: it is already there, so the state stays ten.
- Remove item one: ten and the complement of two is eight.
- Toggle item two: ten xor four is fourteen.
- Count state ten: two items.

## What the counters say

The counters report sixteen states, four bits and fifteen as the highest mask. The oracle reads `1010` as ten and agrees that it holds item one and not item two.

## The same space on other widths

- Two items give four states and three as the highest mask.
- Eight items give two hundred and fifty-six states.
- Zero items give one state, the empty subset, which is why a table indexed by masks still has a row for nothing.

![Diagram: sixteen states, state ten holds one and three](../diagrams/ss-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four items] --> B[Sixteen states]
  B --> C[State ten holds one and three]
  C --> D[Add, remove, toggle keep it inside]
```

</details>
