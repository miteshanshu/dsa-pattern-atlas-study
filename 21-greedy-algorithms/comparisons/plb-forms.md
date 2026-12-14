# The readings side by side

The row reads the same question three ways, and they agree on every case the demo prints.

| Reading | Passes | Counts |
| --- | --- | --- |
| running maximum | two | the furthest last index seen |
| closure | one and a half | the end of the part being built |
| every set of cuts | nothing | the best partition, by search |

## When each one is the right tool

The running maximum is the reading to reach for: two passes, one integer, no case analysis.

The closure is the reading to explain, and the one that generalises when the rule changes. It costs a little more work per part because it can revisit positions, and it returns exactly the same sizes.

The search is not a solution at all. It tries every set of cuts, rejects the ones where a character crosses a part, and keeps the partition with the most parts. It runs only on short strings, and it is what makes the other two tested rather than asserted.

## What the search proves

Two hundred random words of up to eight letters over a four-letter alphabet agree with the running maximum, and the closure agrees with it on three hundred words. The search also catches the case a reading could get wrong quietly: abac, where the returning a stretches the first part to three.

![Diagram: the readings](../diagrams/plb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One question] --> B[Running maximum]
    B --> C[Closure from the first character]
    C --> D[Every set of cuts]
    D --> E[Same sizes on every case]
```

</details>
