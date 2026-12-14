[Stack](../README.md) | [Repository root](../../README.md)

# The rule that keeps the waiters

## The invariant

The stack holds the days still waiting for a warmer day, and their temperatures fall from the bottom to the top. Every day on the stack is waiting, no day on it has been answered yet, and the top is the coolest of them.

That order is maintained by the pops rather than by a sort: a day is pushed only after every waiter at or below its temperature has been popped, so everything below it is warmer.

## The loop

For each day from left to right:

- While the stack is not empty and the temperature at the top is below today's temperature, pop that day and set its wait to today's index minus its own.
- Push today.

The comparison is below, not below or equal, so an equal temperature does not pop. The question asks for a strictly warmer day, and an equal day is not one.

## Why the pop is the answer

Suppose the stack holds eighty and then seventy, and eighty five arrives. Eighty five is above seventy, so seventy is popped and its wait is the distance to this day. Eighty five is also above eighty, so eighty is popped too, and it takes its own distance. Nothing is left waiting, because eighty five is the warmest day so far.

If the stack had kept the seventy above the eighty, the eighty five would have been compared with the wrong day first and one of the two waits would be wrong.

## Why the total work is linear

Each day is pushed once and popped at most once, so the pops over the whole pass are bounded by the length. A rising array pops every day exactly once and still totals one pop per day.

## What the pass cannot do

It answers the wait, which is a distance, and it never revisits a day that was answered. A question that needs the warmer day itself rather than the distance reads the index from the same pop, and a question that needs the warmer day on both sides needs a second pass.

![Diagram: The stack falls to the top](../diagrams/dt-rule.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The stack falls to the top"]
 A --> B["A warmer day pops"]
 B --> C["The pop sets the wait"]
 C --> D["Cooler days wait"]
```

</details>

