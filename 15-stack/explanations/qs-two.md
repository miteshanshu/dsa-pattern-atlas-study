[Stack](../README.md) | [Repository root](../../README.md)

# Two Queues, Moved on Push

## The shape

Two queues are used in turn. One is the front queue and holds the stack, newest value first. The other is spare and empty except while a push is in progress.

A push parks the new value in the spare queue, then moves every value from the front queue behind it, then swaps the two queues. After the swap the new value is at the front, the older values follow in the order they already had, and the spare queue is empty again.

## The push, step by step

Starting empty, push `1`, then `2`, then `3`:

- Push `1`: the spare queue holds `1`, the front queue is empty, so nothing moves and the swap leaves `1` at the front.
- Push `2`: the spare queue holds `2`, then `1` moves behind it, and the swap leaves `2`, `1`.
- Push `3`: the spare queue holds `3`, then `2` and `1` move behind it, and the swap leaves `3`, `2`, `1`.

Three pushes cost three moves in total, one for each value that had to be moved behind a newer one.

## The pop

The front queue now holds the stack newest first, so a pop is a plain dequeue and a top is a plain peek. Neither touches the spare queue, and neither moves any value.

That is the trade: the push pays for the ordering, and every removal is constant.

## The cost

A push is `k` moves where `k` is the number of values already in the stack, so the push is linear in the size, and a run of pushes costs the sum of the sizes, which is quadratic in the number of values pushed. A pop and a top are constant.

The form is worth choosing when removals are many and pushes are few, which is the opposite of the one-queue form.

## Where it goes wrong

- Moving the values into the spare queue before parking the new value, which leaves the newest value at the back.
- Forgetting the swap, which leaves the stack in the spare queue and the front queue empty.
- Moving the values in the wrong direction, which reverses the order of everything except the newest value.
- Reusing the spare queue without emptying it, which mixes values from two pushes.
- Treating the front queue as a stack and pushing onto its front, which is the queue operation the problem forbids.

![Diagram: two queues, moved on push](../diagrams/qs-two.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A push parks in the spare queue"]
 A --> B["Move the first queue behind it"]
 B --> C["Swap the two queues"]
 C --> D["A pop is a plain dequeue"]
```

</details>
