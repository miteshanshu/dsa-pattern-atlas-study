[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# Worked example: one, two, three

## The values

Three values, so eight masks and eight subsets.

## The walk

- Mask zero: the empty subset.
- Mask one: one.
- Mask two: two.
- Mask three: one and two.
- Mask four: three.
- Mask five: one and three.
- Mask six: two and three.
- Mask seven: one, two and three.

Eight masks, twenty-four bit tests, and twelve values taken across all the subsets.

## What the counters say

The counters report eight masks, twenty-four steps and twelve values touched, which is the same walk counted rather than built. The oracle that takes or skips each value reaches the same eight subsets, so the two routes agree on the list as well as on the count.

## The same walk on other inputs

- One value gives two masks, the empty subset and the value itself.
- Four values give sixteen masks, and the last one takes all four.
- Zero values give one mask, the empty subset, which is why the walk still works with nothing to choose.

![Diagram: eight masks, twenty-four steps, twelve values](../diagrams/mk-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Three values] --> B[Masks eight]
  B --> C[Steps twenty four]
  C --> D[Values touched twelve]
  D --> E[Mask five takes one and three]
```

</details>
