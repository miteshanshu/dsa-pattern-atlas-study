# The readings side by side

The row reads the same question three ways, and they agree on every case the demo prints.

| Reading | Looks | Counts |
| --- | --- | --- |
| stack | back at the kept digits | the kept digits |
| window | ahead k+1 positions | the chosen places |
| every set of removals | nothing | the best answer, by search |

## When each one is the right tool

The stack is the reading to reach for: one pass, one buffer, and the invariant that the kept digits never decrease.

The window reading is the one to explain, and the one that generalises when a limit on look-ahead appears. It is slower by a constant factor and reaches the same digits.

The search is not a solution at all. It tries every set of k positions, keeps the smallest result, and runs only on short numbers. It is what makes the other two tested rather than asserted.

## What the search proves

Two hundred random numbers of up to eight digits over a five-digit alphabet agree with the stack reading, and the window reading agrees with it on three hundred. The search also catches the two cases a reading can quietly get wrong: a run of leading zeros after a removal, and a number whose digits only rise, where the removals have to come off the end.

![Diagram: the readings](../diagrams/rkd-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[One question] --> B[Stack of kept digits]
    B --> C[Smallest digit in a window]
    C --> D[Every set of removals]
    D --> E[Same answer on every case]
```

</details>
