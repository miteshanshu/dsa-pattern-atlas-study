[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- A scan forward from each day: read the days after it until a warmer one appears, quadratic on a falling array.
- A decreasing stack of days: each day waits once and is popped at most once, linear time up to the length.
- A decreasing stack that carries a value with its wait, which is the span row's form and answers a count of days rather than a distance to the warmer day.

The row compares the first two, and the third is what the ninth row uses when the answer is how far back a price reaches rather than how far forward a warmer day sits.

## On the lesson temperatures

- The scan reads eleven pairs on eight days, and most of the reading happens on the two days nothing warmer follows.
- The stack makes eight pushes and six pops and reads each day once.
- Both give the same eight waits, which is the check that the pop really is the answer.

## What separates them

The scan's cost depends on the order of the days, so it is quadratic on a falling array and linear on a rising one. The stack's cost does not depend on the order: one push and at most one pop per day.

The two also differ in what a wait means at the end. The scan has to read to the end of the array before it can answer zero, and the stack answers zero only by leaving the day on the stack, which is why the waiters left at the end are the days with no warmer day at all.

## When each is the answer

- A short array, or one that falls throughout, where the scan is fine and the stack is extra bookkeeping.
- A long array, or one that rises throughout, where the stack is the only linear route.
- A question that needs the warmer day on both sides, or a count rather than a distance, where the stack is still the right shape but the payload changes.

![Diagram: Three ways to ask](../diagrams/dt-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["A scan forward"]
 B --> C["A decreasing stack"]
 C --> D["One read per day"]
```

</details>

