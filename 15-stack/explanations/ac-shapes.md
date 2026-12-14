[Stack](../README.md) | [Repository root](../../README.md)

# The four asteroid shapes

## Why the shapes matter

The pass reads every asteroid once and pushes at most once, whatever the row is, but the shape decides how many collisions happen and whether anything is popped at all.

## All moving right

Three right, four right.

- Two pushes and no comparison, because a positive never looks at the stack.
- Nothing is destroyed, and the answer is the row itself.

## All moving left

Three left, four left.

- Two pushes, again with no comparison, because the stack is empty when each arrives.
- Nothing is destroyed, and the answer is the row itself, which is the case readers forget.

## One pair, equal sizes

Eight right, eight left.

- One push, then one comparison that finds equal sizes.
- One pop and two destroyed, and the answer is empty.

## A run cleared by one arrival

One right, two right, five left.

- Two pushes, then the five compares with the two and pops it, compares with the one and pops it, and is pushed itself.
- Two pops, three destroyed, one kept.

## What the shapes share

Every asteroid is read once, and the pushes never exceed the length. The pops only happen when a left mover is bigger than the right mover in front of it, so a row that never has a larger left mover behind a smaller right mover pops nothing at all, which is the lesson's case.

![Diagram: Four shapes](../diagrams/ac-shapes.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["All right, none meet"]
 A --> B["All left, none meet"]
 B --> C["Equal sizes both go"]
```

</details>

