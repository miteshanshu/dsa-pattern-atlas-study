[Queue](../README.md) | [Repository root](../../README.md)

# Why n - 1 Rotations

## The move

A rotation takes the value at the front and puts it at the back. Every value behind it steps forward by one place, and the order of everything else is unchanged. One rotation on `1 2 3 4` gives `2 3 4 1`.

That is the whole toolkit. There is no second operation, so the question is only how many rotations a call needs.

## Counting to the newest value

The newest value is at the back. It has `size - 1` values in front of it, so it needs `size - 1` rotations to reach the front.

- On `1 2 3`, the newest is `3` and it needs two rotations: `2 3 1`, then `3 1 2`.
- Rotating once more would give `1 2 3` again, which is the original line, and the value at the front would be the oldest.
- So `size - 1` is the answer and `size` is a full turn back to the start.

## Why the rest stays in order

The values behind the newest one were already in arrival order, and rotation preserves relative order, so after the newest reaches the front the rest are still oldest first. That is exactly what the stack needs: the value that leaves next, after the newest, is the one that arrived just before it.

## Why the rotation happens at removal

A push has no reason to rotate: the new value joins the back and the line is still in arrival order. A removal is the only call that needs the newest value at the front, and the line has changed since the last removal, so the rotation has to happen again on every removal rather than once at the start.

That is the rule the guide states: rotate before every removal, because a push has put a newer value at the back since the last one.

## Why a read is different

A read must not change the structure. After rotating `size - 1` times the newest value is at the front, but removing it would turn the read into a removal. Rotating once more puts it back at the back, which restores the original line exactly, so the read costs `size` rotations and leaves the stack as it was.


![Diagram: the newest value walks to the front](../diagrams/rs-rotation.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The newest value sits at the back"]
 A --> B["Rotate n-1 times to reach the front"]
 B --> C["Then remove it from the front"]
```

</details>
