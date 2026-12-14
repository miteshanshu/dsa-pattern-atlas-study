[Queue](../README.md) | [Repository root](../../README.md)

# The Line and Its Two Ends

## Why indexes rather than values

The window's left edge moves, so a value in the line has to be testable against that edge. An index carries both facts at once: it says where the value sits, and the value is one array read away.

Storing values would leave no way to know whether the value at the front has left the window, and searching for it would cost a scan.

## The offer step

- Append the new index at the back.
- Before that, drop every index at the back whose value is not larger than the new value, because the new value is larger and stays in the window longer.
- The dropped values can never be answers again, which is why dropping them loses nothing.

After the offer, the values from front to back are strictly decreasing, and every one of them is still inside the window.

## The expire step

- Only the front can be out of the window, because indexes are appended in increasing order.
- So one comparison decides it: if the front is older than the window's left edge, remove it once.
- One removal per step is enough, because at most one index leaves the window on each shift.

## What it costs

- One offer per value, so `n` offers.
- At most one drop per index from the back over the whole sweep, so at most `n` drops.
- At most one expiry per step, so at most `n` expiries.
- The line holds at most one window's worth of indexes, so its size is the width.

That is why the whole sweep is linear even though one offer can drop several indexes.

## What the counters show

On the first sweep eight values give eight offers and seven drops, with no expiry at all, because the array keeps producing larger values and the front is always the newest index. On the second sweep nothing is dropped and three indexes expire from the front, because the values keep falling.

## Where it goes wrong

- Storing values instead of indexes, which leaves no way to test the window's edge.
- Dropping only one value behind the new index, which breaks the decreasing order.
- Expiring more than the front, which can remove an index that is still inside the window.
- Reading the front before expiring, which can report a value that has already left.


![Diagram: offer, drop, expire](../diagrams/sw-line.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer the new index"]
 A --> B["Drop smaller values behind"]
 B --> C["Expire the oldest index"]
```

</details>
