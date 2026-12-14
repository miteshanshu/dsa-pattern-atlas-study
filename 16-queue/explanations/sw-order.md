[Queue](../README.md) | [Repository root](../../README.md)

# Why the Front Is the Largest

## The invariant

At every step the line holds a subset of the window's indexes, in increasing order, and the values at those indexes strictly decrease from front to back.

Two facts follow at once. The front is the largest value of the window, because the line's values decrease from the front and every value not in the line was dropped by something larger. And every index in the line is still inside the window, because the front is expired and indexes behind it are newer.

## Why dropping is safe

When a new value arrives, every index behind it with a value not larger than the new one is dropped. Each dropped value fails on two counts: it is smaller, and it leaves the window earlier. So there is no window in which it could be the answer while the new value is present.

That is the whole argument for the back of the line. The front argument is simpler: an index that has left the window cannot be the answer for the current window or any later one.

## The window as a sliding rule

The window is defined by its left edge, which is the current index minus the width plus one. Everything before that edge is out, everything from the edge to the current index is in, and the line is exactly the part of that range that can still win.

## What the order costs

- The values in the line are ordered by construction, so the answer is a read rather than a search.
- Each index enters once and leaves at most once, so the total work is linear.
- No sorting and no heap is needed, because the line's order is maintained by the drops.

## What the two sweeps show

On `1 3 -1 -3 5 3 6 7` the line rarely holds more than two indexes, because each larger value clears what is behind it. On `5 4 3 2 1` nothing is ever cleared and the line holds a whole window until the front expires.

Same rule, two very different shapes, and the front is the answer in both.

## Where it goes wrong

- Believing the line holds the window, when it holds only the window's candidates.
- Expecting the line's size to be the width, when it can be smaller and can reach one more than the width for a moment between the offer and the expiry.
- Reading the back as the answer, which is the smallest candidate rather than the largest.


![Diagram: decreasing from the front](../diagrams/sw-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The front is the largest"]
 A --> B["Behind it values fall"]
 B --> C["Expired indexes leave the front"]
```

</details>
