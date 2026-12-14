[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Both Ends on Four Cells

## The script

The block has four cells. The script is: add at the back `1`, add at the back `2`, add at the front `0`, add at the front `9`, read both ends, add at the back `5`, remove at the back, add at the back `5`, remove at the front, read the back.

## The block, cell by cell

- Add `1` at the back. It writes at zero and moves the tail to one. Head zero, tail one, size one.
- Add `2` at the back. It writes at one and moves the tail to two. Head zero, tail two, size two.
- Add `0` at the front. The head moves back to three and writes there. Head three, tail two, size three.
- Add `9` at the front. The head moves back to two and writes there. Head two, tail two, size four. The deque is full, and the two indices are on the same cell.
- Read both ends. The front is `9` at the head, the back is `2` at the cell behind the tail, which is one.
- Add `5` at the back. The size equals the length, so it is refused. Head two, tail two, size four, unchanged.
- Remove at the back. The tail moves back to one and the read answers `2`. Size three.
- Add `5` at the back. It writes at one, the cell the removal freed, and moves the tail back to two. Size four.
- Remove at the front. It answers `9` and moves the head to three. Size three.
- Read the back. The tail is at two, so the back is one cell behind it, which is one, and it holds `5`.

## Reading the block at the end

The block holds `9` at zero, `5` at one, `1` at two and `0` at three, with the head at three and the tail at two. Read from the head and wrapping once, the deque is `0`, `1`, `5`, which is the order the values went in once the two removals are taken out.

## What the counts say

- Two writes at the front and three at the back were accepted.
- One removal at the front and one at the back answered values.
- One write was refused, at the moment the deque was full.
- The peak size was four, so the block was full once.
- The head was moved back twice and the tail back once, and each of those moves needed the addition of the length to stay inside the block.

## The index arithmetic in numbers

- One cell back from zero in a block of four is three, because `0 - 1 + 4` is three.
- One cell back from three is two, which is a plain subtraction that the modulo leaves alone.
- The back value when the tail is at two is the cell at one, which is `(2 - 1 + 4) % 4`.
- The front value when the head is at two and the size is four is the cell at two, because the tail is `(2 + 4) % 4`, which is two as well.

## The two problems, traced

The circular deque class takes `1` and `2` at the back and `3` at the front into three cells, refuses `4` at the front because it is full, answers `2` as the rear, reports itself full, drops the rear, takes `4` at the front and answers `4` as the front. The official output for those ten calls is `null, true, true, true, false, 2, true, true, true, 4`.

The ticket line has three people who want `2`, `3` and `2` tickets, and the third one is the one being timed.

- The line rotates: `2`, `3`, `2` serves the first, then the second, then the third, and one second passes each time.
- After four seconds the first person has finished and left, and after six the third person has finished too, so the answer is `6`.
- The second official example answers `8` for a line of `5`, `1`, `1`, `1` where the first person is the one timed.


![Diagram: the lesson in four steps](../diagrams/dq-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["addFirst 9 and addLast 1, 2"]
 A --> B["A full deque refuses 5"]
 B --> C["pollLast answers 2"]
 C --> D["addLast 5 fills the freed cell"]
```

</details>
