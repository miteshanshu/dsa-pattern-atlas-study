[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- A walk back from each day: read the previous prices until a higher one appears, quadratic on a rising array.
- A decreasing stack of prices and spans: each day waits once and is popped at most once, linear time up to the length.
- A decreasing stack of indices, which answers the nearest higher position but not a span, because a position does not carry the run it covers.

The row compares the first two, and the third is what the seventh row uses for a different question.

## On the lesson prices

- The walk reads fifteen pairs on seven prices, because the last day has to walk back over six days before it reaches the hundred.
- The stack makes seven pushes and five pops and reads each price once.
- Both give the same seven spans, which is the check that the shortcut of adding a popped span is safe.

## What separates them

The walk's cost depends on the order of the prices, so it is quadratic on a rising array and linear on a falling one. The stack's cost does not depend on the order: one push and at most one pop per day.

The two differ in what they keep. A stack of indices costs one integer per waiting day and answers positions. A stack of pairs costs two integers per waiting day and answers counts, and it cannot answer positions, which is why the count problems cannot share the position route.

## When each is the answer

- A short array, or one that falls throughout, where the walk is fine and the stack is extra bookkeeping.
- A long array, or one that rises throughout, where the stack is the only linear route.
- A question about how far back a value reaches, which needs the pair, as in the span and in the count of subarrays whose ends are both fixed values.

![Diagram: Three ways to ask](../diagrams/ss-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["A walk back each day"]
 B --> C["A decreasing stack"]
 C --> D["One read per day"]
```

</details>

