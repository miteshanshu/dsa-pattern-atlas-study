[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- A scan from each position: read to the left until a greater value appears, quadratic on an array that falls all the way.
- A decreasing stack of candidates: each position waits once and is popped at most once, linear time up to the length.
- A decreasing stack that also carries a count or a span, which is what the practice problems and the later rows need.

The row compares the first two. The third is what a reader reaches for when the question is a count of subarrays or a span rather than a position.

## On the lesson array

- The scan reads fourteen pairs on eight values, because the five at position one and the eight at position five have no greater value before them, so every earlier value is read before the answer is known to be missing.
- The stack makes eight pushes and six pops, and reads each value once.
- A run of equal values answers nothing on either route, and the stack still pops twice, which is the opposite of the next smaller row.

## What separates them

The scan's cost depends on the order of the array, so it is quadratic on a falling array and linear on a rising one. The stack's cost does not depend on the order: one push and at most one pop per position.

The two differ in what they keep. Positions answer every question and cost one integer each; runs answer counts and cost a pair each, and they lose the positions, which is why the count problems cannot use them and the position problems cannot.

## When each is the answer

- A short array, or an array that rises throughout, where the scan is fine and the stack is extra work.
- A long array, or one that falls throughout, where the stack is the only linear route.
- A question that needs both bounds of a value, where two stack passes replace a nested scan, as in the sum of total strengths.

![Diagram: Three ways to ask](../diagrams/pg-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["A scan from each position"]
 B --> C["A decreasing stack"]
 C --> D["The stack reads once"]
```

</details>

