[Queue](../README.md) | [Repository root](../../README.md)

# The Rising Line and Its Two Ends

## Why the order is reversed

The previous row kept the line's values falling, because the answer was the largest value and the largest has to sit at the front. Here the answer is the smallest value, so the values rise from front to back and the smallest sits at the front.

Everything else is unchanged: the line still holds indexes, the back still drops what the new arrival has beaten, and the front still drops what the window has left behind.

## The offer step

- Append the new index at the back.
- Before that, drop every index at the back whose value is not smaller than the new value, because the new value is smaller and stays in the window longer.
- A dropped value can never be the answer again, so dropping it loses nothing.

After the offer the values from front to back are strictly increasing, and every index in the line is still inside the window.

## The expire step

- Only the front can be out of the window, because indexes are appended in increasing order.
- So one comparison decides it: if the front is older than the window's left edge, remove it once.
- One removal per step is enough, because at most one index leaves the window on each shift.

## What it costs

- One offer per value, so `n` offers.
- At most one drop per index over the whole sweep, so at most `n` drops.
- At most one expiry per step, so at most `n` expiries.
- The line holds at most one window's worth of indexes.

## What the counters show

On the first sweep eight values give eight offers and four drops, with one expiry. On the second sweep nothing is dropped and three indexes expire from the front, because the values keep rising and the oldest index is always the front.

## Where it goes wrong

- Keeping the falling order of the previous row, which puts the largest value at the front.
- Dropping only one value behind the new index, which breaks the increasing order.
- Expiring more than the front, which can remove an index that is still inside the window.
- Reading the front before the expiry, which can report a value that has already left.


![Diagram: offer, drop, expire](../diagrams/sw-min-line.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer the new index"]
 A --> B["Drop larger values behind"]
 B --> C["Expire the oldest index"]
```

</details>
