[Queue](../README.md) | [Repository root](../../README.md)

# Two Ways to Write the Numbers

## A line with children

- Seed `1`, then take a value, write it down and append its two children.
- The order comes out right with no comparison and no conversion.
- The line holds one level plus the next, so the space is the width of two levels.
- The count decides when to stop, and the line keeps the next level.

## A loop over the integers

- Count from `1` to `n` and write each number in base two.
- No container and no waiting values.
- The conversion is a loop of its own, one division or shift per bit.
- The order is guaranteed by the counter rather than by the structure.

## Which is which

- The line shows where the order comes from, which is the point of the row.
- The loop is shorter and needs no container, and it is what a library conversion does.
- The line generalises to families that cannot be counted, which the loop cannot do.
- The line's cost is one dequeue and two enqueues per answer, and the loop's is one conversion per answer.

## What both keep

Both produce the same strings in the same order, and the tests compare them directly on hundreds of counts. Neither converts a string back to an integer to check its order, which is the property the row is really about.


![Diagram: two ways, one order](../diagrams/gb-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A line generates in order"]
 A --> B["A loop can count up instead"]
 B --> C["Both read one number at a time"]
```

</details>
