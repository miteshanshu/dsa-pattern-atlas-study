[Patterns](../README.md) | [Repository root](../README.md)

# Bitmask and And

## Central idea and why it works

A mask with a single one names a position, and the and of that mask with a value keeps only the bit they share. The answer is zero when the value's bit was clear and the mask itself when it was set, so one and answers one question about one position without changing the value. The whole technique is that identity: the mask carries the position, the and does the asking, and the test against zero reads the answer.

The rules:

- Build the mask from the position, so the question does not depend on the value.
- Keep the value unchanged, so one value can answer every position.
- Test the answer against zero, because a set bit answers the mask rather than one.
- Refuse a position outside the width instead of answering it clear.

## Complexity and when to choose it

One and costs one instruction whatever the width and the position, so a question about a bit is constant time and constant space. Choosing the mask over a shift is a question of what the code says: a mask keeps the position visible and leaves the value alone, where a shift moves every bit and hides the position in the size of the move.

## Template implementation

The row's engine: the walk's loop, which builds one mask per question and reads the answer against zero.

```java
        for (int step = 0; step < queries.length; step++) {
            int position = queries[step];
            if (position < 0 || position >= width) {
                throw new IllegalArgumentException("a question asks about a bit inside the width");
            }
            int mask = Mask.bit(position);
            boolean set = (value & mask) == mask;
            answers[step] = set;
            stats.record(position, set);
        }
```

## Where it goes wrong

- Testing the answer against one, which is right only for the lowest position.
- Shifting the value and then testing the original, so the answer belongs to a bit nobody asked about.
- Building the mask from the value, so the question changes with the answer.
- Counting positions from one, which puts every mask one place too high.
- Answering a value instead of a yes or a no, so the caller has to work out what the number meant.

![Diagram: a position, a mask, an and, an answer](diagrams/bitmask-and.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A position"]
 A --> B["A mask with one bit"]
 B --> C["And keeps that bit"]
 C --> D["Zero means clear"]
```

</details>
