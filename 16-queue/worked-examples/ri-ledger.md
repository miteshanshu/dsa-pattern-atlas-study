[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: One Wrap and One Reused Cell

## The script

The ring has four cells. The script is: offer `10`, `20`, `30`, `40`, then `50`, peek, poll, poll, offer `50`, peek.

## The block, index by index

- Offer `10`. Write at zero. Head zero, tail one, size one.
- Offer `20`. Write at one. Tail two, size two.
- Offer `30`. Write at two. Tail three, size three.
- Offer `40`. Write at three. The tail moves to `(3 + 1) % 4`, which is zero. Size four and the ring is full. This is the wrap.
- Offer `50`. The size equals the length, so the offer is refused and the tail stays at zero.
- Peek. It reads index zero and answers `10`.
- Poll. It answers `10` and moves the head to one. Size three.
- Poll. It answers `20` and moves the head to two. Size two.
- Offer `50`. The write lands at the tail's zero, a cell the head has passed. The tail moves to one. Size three.
- Peek. It reads index two and answers `30`.

## Reading the block at the end

The block holds `50` at zero, `50` at one, `30` at two and `40` at three, with the head at two and the tail at one. Read from the head and wrapping once, the queue is `30`, `40`, `50`, which is the order the values entered.

## What the counts say

- Five offers were accepted and one was refused.
- Two polls answered values and two peeks answered values.
- The peak size was four, so the ring was full once.
- One wrap happened, at the offer of `40`.

## The index arithmetic in numbers

- The next cell after three in a block of four is zero, which is the wrap the ring counts.
- Three steps from index three in a block of four lands at two, because six leaves a remainder of two.
- The distance from index two to index one is three, because the forward walk is two, three, zero, one.
- Five steps from index three crosses two lengths, so it wraps twice.

## The two problems, traced

The circular queue class takes `1`, `2` and `3` into three cells, refuses `4`, answers `3` as its rear and reports itself full.

- A dequeue frees the cell at zero, and `4` then enters there with the head at one.
- The rear is the cell before the tail, which is `(1 + 3 - 1) % 3`, the cell that holds `4`.

The circular game is played with five friends and a count of two.

- Friend `2` leaves first, then `4`, then `1`, then `5`.
- The last friend left is `3`, which matches the recurrence that folds the answer one friend at a time.


![Diagram: the lesson in four steps](../diagrams/ri-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer 10, 20, 30, 40"]
 A --> B["The tail wraps to zero"]
 B --> C["Two polls move the head"]
 C --> D["Offer 50 writes at zero"]
```

</details>
