[Queue](../README.md) | [Repository root](../../README.md)

# The Front End and the Back End

## Two ends, four moves, one index each

A queue has one end that writes and one that reads. A deque has two ends that do both, so the moves are four rather than two, and each move belongs to exactly one index.

- The front end owns the head.
- The back end owns the tail.
- A write at an end moves that end away from the values it is about to add to.
- A removal at an end reads from where that end already points.

The rule that keeps the two ends from colliding is that each of them moves in only one direction: the head always moves on for a removal and back for a write, and the tail always moves on for a write and back for a removal. Neither index ever crosses the other, because the size reaches the length before that can happen.

## What a full block looks like

When the size equals the length, the two indices sit on the same cell. A reader who expects the indices to differ will read that state as empty. The state is full, and the size is the only thing that says so.

That also means the block can be full with the head at any index at all. The cells hold values in ring order, not in array order, so the same deque has as many block layouts as it has cells.

## The two ends in the lesson

The lesson fills four cells from both ends: `1` and `2` at the back, then `0` and `9` at the front.

- The back writes put `1` at zero and `2` at one, and leave the tail at two.
- The first front write moves the head from zero back to three and writes `0` there.
- The second moves it from three back to two and writes `9` there, which is the cell the tail is on, and that is how a full deque ends up with the two indices together.
- A removal at the back then reads the cell behind the tail, which is one, and answers `2`.
- A removal at the front reads at the head, which is two, and answers `9`.

Reading from the front gives `9`, `0`, `1`, `5` after the back write that follows, and reading from the back gives the reverse. Both readings are the same four values seen from the two ends.

## Why an end that refuses is part of the design

A bounded deque has a ceiling, so a write can fail. Both writes answer whether they were taken, and a refused write leaves both indices where they were. A refused write that still moves an index is the defect that shows up only after a few thousand calls, which is why the random scripts check the indices after every call and not only the values.

## What to say about it out loud

- Which index does this move own?
- Does it read before it moves, or move before it reads?
- What is the size after the call, and does the tail still equal head plus size?

Those three questions settle every move in the class, and they are the same three the circular queue needed.


![Diagram: one index per end](../diagrams/dq-ends.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["The front end moves the head"]
 A --> B["The back end moves the tail"]
 B --> C["Both ends are one step from the cell"]
```

</details>
