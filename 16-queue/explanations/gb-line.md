[Queue](../README.md) | [Repository root](../../README.md)

# The Line and Its Children

## Why the order holds

A binary string's children are longer than the string itself. So when a value's children are appended at the back, they land behind every value that is already waiting, and every one of those is at most as long. The line therefore always holds values in non-decreasing length, and within a length in increasing order.

That is why the answers come out in numeric order without any sorting: the family tree is walked level by level, and each level is a block of numbers of the same bit length.

## The three moves

- Take the front value and write it down, because a value is an answer before it is a parent.
- Append its children as text with `0` and then `1`, which keeps the left child before the right one.
- Stop when the count is reached, because the line still holds the next level.

## What it costs

- One dequeue and one write per answer, so `n` of each.
- Two enqueues per answer, so about `2n`, with the last few wasted because the loop stops before they are used.
- The line holds at most one level plus the level being built, so the space is the width of two levels, not `n`.

## What the counters show

Six answers cost thirteen enqueues: one seed, then two for each of the six values taken. The peak is seven, which is the seed plus two levels of children before the loop stopped, and seven values are still waiting when the six answers are done.

## Where it goes wrong

- Writing the value down after appending its children, which puts the children before their parent.
- Appending the right child before the left, which breaks the numeric order inside a level.
- Generating children for the last value when the count is already reached, which leaves more waiting than needed.
- Reading the line's emptiness as the stopping rule, which never triggers while children are being added.


![Diagram: take, write, append](../diagrams/gb-line.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Take the front value"]
 A --> B["Write it down as the next answer"]
 B --> C["Append zero and one behind it"]
```

</details>
