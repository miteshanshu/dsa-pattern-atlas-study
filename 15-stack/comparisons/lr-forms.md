[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- An expansion from each bar: read left and right while the neighbours are at least as tall, quadratic on a flat histogram.
- An increasing stack of open bars: each bar is pushed once and closed once, linear time up to the length.
- An increasing stack that carries a running sum or a count, which is what the sixth row and the practice problems here do with the same shape.

The row compares the first two, and the third is what a reader reaches for when the answer is a count of subarrays or a sum of areas rather than one largest area.

## On the lesson heights

- The expansion reads twenty five neighbours on seven bars, because the bar of height three reads across the whole left side and the bar of height one reads across everything.
- The stack makes seven pushes and seven pops and reads eight positions, which is the bars plus the final zero.
- Both give twelve, which is the check that closing a bar early does not lose the wider run.

## What separates them

The expansion's cost depends on the heights: it is quadratic on a flat histogram and linear on a strictly falling one. The stack's cost does not depend on them at all.

The two also differ in what they keep. The expansion can name the run it measured, because it read the whole run; the stack keeps only the open bars, and a closed bar's run is known only at the moment it closes.

## When each is the answer

- A short histogram, or one that falls throughout, where the expansion is fine and the stack is extra bookkeeping.
- A long histogram, or one that is flat or rising, where the stack is the only linear route.
- A question that stacks a matrix onto the histogram row by row, where the pass is run once per row and the linear cost is what makes the whole matrix cheap.

![Diagram: Three ways to ask](../diagrams/lr-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["Expand from each bar"]
 B --> C["An increasing stack"]
 C --> D["One read per bar"]
```

</details>

