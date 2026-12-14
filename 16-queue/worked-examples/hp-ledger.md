[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Six Values and One Growth

## The script

The block starts at four cells. The script is: offer `5`, `3`, `8`, `1`, `9`, `2`, read the root of both heaps, then drain both.

## The block, cell by cell

- Offer `5`. It lands at index zero, which is the root, so nothing sifts. Size one.
- Offer `3`. It lands at index one and swaps with `5`, so the root is `3`. Size two.
- Offer `8`. It lands at index two and stays, because its parent `3` is smaller. Size three.
- Offer `1`. It lands at index three and walks up: it swaps with `3` at index one, then with `5` at the root. The root is `1`. Size four, and the block is full.
- Offer `9`. The block doubles to eight cells, so `9` lands at index four. Its parent is `5`, so it stays. Size five.
- Offer `2`. It lands at index five, swaps with `5` at index two, and stops, because its new parent is `1`. Size six.

## Reading the roots

The min heap answers `1` and the max heap answers `9`. The block is not sorted, and neither root is the only value in its final place: everything below the root is ordered only against its own parent.

## Draining both

- The min heap answers `1`, `2`, `3`, `5`, `8`, `9`.
- The max heap answers `9`, `8`, `5`, `3`, `2`, `1`.

Each poll takes the root, moves the last value into it and sifts down, so the block is rewritten on every call and the answers come out in order without the block ever being sorted.

## What the counts say

- Six offers and six polls in each heap.
- The min heap sifted up four times and the max heap three.
- Both sifted down four times, which is one per poll.
- Both made fifteen comparisons, so the two orders cost the same here even though they are not the same order.
- One growth each, from four cells to eight, and a peak size of six.

## The two problems, traced

The gift piles are `25`, `64`, `9`, `4`, `100` and there are four seconds.

- The largest pile is `100`, and the square root of it is `10`.
- The next largest is `64`, which becomes `8`.
- The next is `25`, which becomes `5`.
- The next is `10`, which becomes `3`.
- The piles are then `5`, `8`, `9`, `4` and `3`, which add to `29`.

The buildings are `4`, `2`, `7`, `6`, `9`, `14`, `12` with five bricks and one ladder.

- The climbs are `5` at the second building, `3` at the fourth and `5` at the fifth.
- The first climb goes into the ladder heap, which holds one climb, so it stays.
- The second climb makes the heap two deep, so the smaller climb, `3`, is paid with bricks and the ladder keeps the `5`. Two bricks are left.
- The third climb makes the heap two deep again, so `5` is paid with bricks, and two bricks cannot pay five, so the walk stops at the fifth building. The answer is `4`.


![Diagram: the lesson in three steps](../diagrams/hp-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer 5, 3, 8, 1, 9, 2"]
 A --> B["The block doubles to eight cells"]
 B --> C["Polls answer 1, 2, 3, 5, 8, 9"]
```

</details>
