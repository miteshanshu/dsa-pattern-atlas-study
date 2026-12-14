# The two directions and their sentinels

![Diagram: one predicate, two questions](../diagrams/bsa-directions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One predicate, two questions] --> B[Smallest candidate that passes]
    B[Smallest candidate that passes] --> C[Largest candidate that passes]
    C[Largest candidate that passes] --> D[Each keeps its own sentinel]
    D[Each keeps its own sentinel] --> E[The two answers meet at one boundary]
```

</details>

## The same loop, two sides kept

Both walks keep a range of candidates and halve it. The difference is which half survives a passing test. Looking for the smallest candidate that passes, a passing middle means the answer is at that middle or below it, so the top of the range moves down. Looking for the largest candidate that passes, a passing middle means the answer is at that middle or above it, so the bottom moves up. The other side of each loop is the mirror image.

## The sentinel for no answer

A range can hold no passing candidate at all, and the row's practices both have such a case: a pile size that serves nobody, and a load that no store count can hold. The walks therefore start their answer at a value outside the range and keep it when nothing passes. For the minimum that value is one more than the top, and for the maximum it is one less than the bottom. Returning the bottom or the top instead would report a candidate that was never tested.

## The ends of the range

A range of one candidate is still searched, which is why the loop runs while the bottom is not past the top rather than while it is strictly below. A range of eleven candidates takes four probes at most, and a range of a billion takes thirty, which the demo prints. The boundary of a saturated end is worth watching: when the answer is the top of the range, the largest passing candidate is the top itself, and when the test passes nowhere, the largest passing candidate is the sentinel below the bottom.

## The middle

The middle is the bottom plus half the width rather than the sum of the two ends halved. The second form overflows an int once both ends are large, which a range up to a billion reaches easily, and the overflow shows up as a middle outside the range and a walk that never ends.

## Where to read next

- [The predicate is the answer](bsa-predicate.md)
- [Three searches side by side](../comparisons/bsa-forms.md)
- [The ledger of cases](../worked-examples/bsa-ledger.md)
