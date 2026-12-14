[Stack](../README.md) | [Repository root](../../README.md)

# Three ways to ask the same question

## The three forms

- A scan from each position: read to the right until a smaller value appears. No extra space, quadratic on a rising array.
- An increasing stack of positions: the waiters, popped by every smaller arrival, with the arriving position recorded as the answer of each. Linear time, space up to the length.
- An increasing stack of runs: the same pass with each distinct value carrying how many equal values have been seen since anything larger, which is the form the boundary problem on this row uses.

The row compiles the first two. The third is what a reader reaches for when the question is a count of subarrays rather than a position.

## On the lesson array

- The scan reads twelve pairs on eight values, because the position holding two reads five pairs before finding the one and the position holding eight reads one.
- The stack makes eight pushes and six pops, and reads each value once.
- A stack of runs would hold five, then two, then seven, then four, then three, then eight, then one, and it answers counts rather than positions, which is exactly what the practice problem wants.

## What separates them

The scan's cost depends on the order of the array, so it is quadratic on a rising array and linear on a falling one. The stack's cost does not depend on the order: one push and at most one pop per position.

The two stacks differ in what they keep. Positions answer every question and cost one integer each. Runs answer counts and cost a pair each, and they lose the positions, which is why the count problem can use them and the position problem cannot.

## When each is the answer

- A short array, or an array that falls: the scan is fine and needs nothing extra.
- One pass over a large array with positions wanted: the stack of positions.
- A count of subarrays whose ends are the largest value: the stack of runs, which is the form in the practice solution.

![Diagram: Three ways to ask](../diagrams/ns-forms.png)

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

