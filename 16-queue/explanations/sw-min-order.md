[Queue](../README.md) | [Repository root](../../README.md)

# Why the Front Is the Smallest

## The invariant

At every step the line holds a subset of the window's indexes in increasing order, and the values at those indexes strictly increase from front to back.

The front is therefore the smallest value of the window, because every value not in the line was dropped by something smaller, and every index in the line is still inside the window, because the front is expired and the indexes behind it are newer.

## Why dropping is safe

A value dropped behind a new arrival is not smaller than it and leaves the window earlier. So there is no window in which the dropped value could be the answer while the new value is present.

The front's argument is the one the previous row used: an index that has left the window cannot be the answer for the current window or any later one.

## The two sweeps side by side

On `1 3 -1 -3 5 3 6 7` the line is cleared twice, once by `-1` and once by `-3`, and then holds three indexes while the `-3` stays inside the window. On `1 2 3 4 5` nothing is cleared at all, so the line grows to three indexes and the front expires on every step after the window fills.

The two shapes are the mirror of the previous row's, which is the point: the container does not care whether the answer is the largest or the smallest, only which way its values are ordered.

## What the order costs

- The answer is a read at the front rather than a search.
- Each index enters once and leaves once, so the total work is linear.
- No heap and no sorting, because the drops maintain the order.

## Where it goes wrong

- Believing the line holds the window, when it holds only the candidates.
- Expecting the line's size to equal the width, when it can be smaller and can reach one more than the width between an offer and an expiry.
- Reading the back as the answer, which is the largest candidate.


![Diagram: increasing from the front](../diagrams/sw-min-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The front is the smallest"]
 A --> B["Behind it values rise"]
 B --> C["Expired indexes leave the front"]
```

</details>
