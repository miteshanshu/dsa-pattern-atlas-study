[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask

## The three forms

- A scan from each position: read to the left until a smaller value appears, quadratic on an array that rises all the way.
- An increasing stack of candidates: each position waits once and is popped at most once, linear time up to the length.
- An increasing stack that also carries a span or a sum, which is what the practice problems and the rows after this one need.

The row compares the first two. The third is what a reader reaches for when the question is a count of submatrices or a sum of smallest values rather than a position.

## On the lesson array

- The scan reads twelve pairs on eight values, because the one at position four has nothing smaller before it and every earlier value is read before that is known.
- The stack makes eight pushes and five pops, and reads each value once.
- A run of equal values answers nothing on either route, and the stack still pops twice, which is the same choice the seventh row makes for a greater question.

## What separates them

The scan's cost depends on the order of the array, so it is quadratic on a rising array and linear on a falling one. The stack's cost does not depend on the order: one push and at most one pop per position.

The two differ in what they keep. Positions answer every question and cost one integer each; spans answer counts and cost a pair each, and they lose the positions, which is why the count problems cannot use them and the position problems cannot.

## When each is the answer

- A short array, or an array that falls throughout, where the scan is fine and the stack is extra work.
- A long array, or one that rises throughout, where the stack is the only linear route.
- A question that needs both bounds of a value, where two stack passes replace a nested scan, as in the count of all ones submatrices.

![Diagram: Three ways to ask](../diagrams/ps-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three ways to ask"]
 A --> B["A scan from each position"]
 B --> C["An increasing stack"]
 C --> D["The stack reads once"]
```

</details>

