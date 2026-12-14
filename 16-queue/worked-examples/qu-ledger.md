[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Four Offers and a Growth

## The lesson

The queue starts empty with a block of two cells. The offers are `4`, `8` and `15`, then a peek, one poll, and a fourth offer of `16`.

## The block, cell by cell

- Offer `4`. Write at index zero. `head` is zero, `tail` moves to one, size one. Block: `4, _`.
- Offer `8`. Write at index one. `tail` wraps to zero, size two. Block: `4, 8`. The block is full.
- Offer `15`. The size equals the length, so the block doubles to four and copies in queue order: index zero gets `4`, index one gets `8`. `head` becomes zero and `tail` becomes two. Then the offer writes at index two. Block: `4, 8, 15, _`.
- Peek reads index zero, which is `4`. Nothing changes.
- Poll reads index zero and moves `head` to one. It returns `4`. Block: `_, 8, 15, _`.
- Offer `16`. Write at index two, which the tail already points at, and move the tail to three. Block: `_, 8, 15, 16`.
- Peek now reads index one, which is `8`.

The queue ends with three values, a block of four cells and a head of one. The growth reset the head once and the ring never wrapped after it.

## The chain, node by node

- Offer `4`. Both references point at the new node. Size one.
- Offer `8`. The tail's link points at the new node and the tail moves to it. Size two.
- Offer `15`. The same two writes. Size three.
- Peek reads the head's value, `4`.
- Poll returns `4` and moves the head to the node holding `8`. The chain is not empty, so the tail stays where it is.
- Offer `16` appends at the tail. Size three again, and the head's value is `8`.

## What the counts say

- Both forms report four offers, one poll, no moves and a peak of three.
- The peak is three because the queue never held four values at once, even though the block grew to four cells.
- The block's capacity is four and its size is three, which are two different numbers and are reported as two.

## The two problems, traced

The front middle back queue takes `pushFront 1`, `pushBack 2`, `pushMiddle 3`, `pushMiddle 4`, then pops front, middle, middle, back, front.

- After the four pushes the queue is `1, 3, 4, 2`, with the front half holding `1, 3` and the back half holding `4, 2`.
- `popFront` returns `1`, leaving `3, 4, 2` and a front half of `3`.
- `popMiddle` returns `3`, the frontmost of the two middles, leaving `4, 2`.
- `popMiddle` returns `4`, and `popBack` returns `2`.
- The last `popFront` finds nothing and answers `-1`, which is the contract's answer for an empty queue.

The senate vote is run on `RD` and on `RDD`.

- On `RD` the radiant senator at position zero acts before the dire one at position one, bans it, and the answer is `Radiant`.
- On `RDD` the dire pair outnumbers the single radiant, the first dire senator bans it, and the answer is `Dire`.


![Diagram: the lesson in four steps](../diagrams/qu-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer 4, 8, 15"]
 A --> B["Peek reads 4"]
 B --> C["Poll returns 4"]
 C --> D["Offer 16, peek reads 8"]
```

</details>
