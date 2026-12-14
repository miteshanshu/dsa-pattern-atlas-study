[Queue](../README.md) | [Repository root](../../README.md)

# Deque

## The row and what it asks

The three rows before this one kept a queue with one open end: a value entered at the back, left at the front, and the block reused the cells a poll freed. This row opens the second end. A value can now enter at the front or the back and leave at the front or the back, and the ring arithmetic has to keep the two ends apart while every one of those four moves stays constant time.

The row has one mapped technique, [Double-Ended Operations](../../patterns/double-ended-operations.md). The guide does not exist yet, so this row creates it: the page, its diagram and a template implementation taken from the row's own engine.

## What both ends mean

Four moves, and each one is a single index move on the ring:

- A front write moves the head back one cell, then writes at the head.
- A back write writes at the tail, then moves the tail on one cell.
- A front removal reads at the head, then moves the head on one cell.
- A back removal moves the tail back one cell, then reads there.

The two writes take their steps in opposite orders, and that is not a style choice. The head points at the oldest value, so a front write has to move the head out of the way before it writes. The tail points at the free cell, so a back write has to use that cell before it moves. Swapping either order silently overwrites a value that is still in the deque.

Moving the head back is `(head - 1 + length) % length`, and moving the tail back is the same expression on the tail. The addition of the length is what keeps the result positive, and it is the one step people leave out.

## The lesson

The block has four cells.

- Add at the back `1`, then `2`. The tail has moved from zero to two.
- Add at the front `0`, then `9`. Each front write moves the head back one cell, so the head walks from zero to three and then to two.
- Read both ends. The front is `9`, the back is `2`, the size is four, and the head and the tail are both at two. That is not a mistake: a full deque on a ring can have the two indices on the same cell, which is exactly why the size is kept.
- Add at the back `5`. The size equals the length, so the write is refused and both indices stay where they were.
- Remove at the back. It answers `2` and moves the tail back to one.
- Add at the back `5`. It is accepted and lands in the cell the removal just freed.
- Remove at the front. It answers `9` and moves the head on.
- Read the back. It answers `5`.

The counts are two front writes, three back writes, one front removal, one back removal, one refusal and a peak size of four.

## What the answer has to keep true

- Both ends answer in constant time, whichever end the value came in at.
- A full deque refuses a write at either end, and an empty deque refuses a removal at either end.
- The two indices always stay inside the block, and the tail stays `head + size` wrapped by the length.
- The values come out in the order they went in, read from the end the caller asks for.
- The ring agrees with a library deque on thousands of random scripts, in the tests and in the native harness.

## Where this goes next

The next row stops keeping the ends apart by hand and orders the values instead, so the value that leaves first is the smallest or the largest rather than the oldest.


![Diagram: both open ends](../diagrams/04-deque.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Both ends stay open"]
 A --> B["Each end writes and reads"]
 B --> C["A full deque refuses both writes"]
```

</details>
