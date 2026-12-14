[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Turn a Line Around

## A stack

- Drain the line into a stack, then pour it back.
- One extra container holding every value.
- `2n` calls and `n` extra cells.
- The line is empty between the drains.

## Recursion

- Take the front, reverse the rest, then enqueue what was taken.
- No extra container, but one frame per value.
- `2n` calls and `n` frames.
- The line is never empty of everything at once, only of what is still to come.

## A block with two indices

- Read the block from both ends and swap, or write into a second block from the back.
- One pass of `n / 2` swaps, or one pass of `n` writes.
- The cheapest of the three when the container is a block and the values can be indexed.
- Not available when the container only allows enqueue and dequeue.

## How to choose

- Only queue operations, and a second container is allowed: the stack way, because it is two plain drains.
- Only queue operations, and no second container: the recursion way, if the depth is safe.
- A block that can be indexed: neither of the above, because swapping from both ends is one pass.

## What none of them change

The values move once out and once back in the two queue ways, so neither is cheaper in moves; the difference is only where they wait. The block way is the only one that touches each value once, and it is also the only one that needs an index.


![Diagram: three containers, one order](../diagrams/rv-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A stack costs one extra container"]
 A --> B["Recursion costs the call stack"]
 B --> C["Both move every value once"]
```

</details>
