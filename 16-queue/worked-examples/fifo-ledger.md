[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Four Accepted Offers and One Refusal

## The script

The queue has room for three values. The script is: offer `5`, `9`, `2`, then `11`, peek, poll twice, offer `7`, peek, poll twice, then poll once more.

## Step by step

- Offer `5`. It is written at index zero. Head zero, size one.
- Offer `9`. It is written at index one. Size two.
- Offer `2`. It is written at index two. Size three, and the block is full.
- Offer `11`. The size equals the length, so the offer answers `false` and nothing is written. Size stays three.
- Peek. It reads index zero and answers `5`. Nothing moves.
- Poll. It answers `5` and moves the head to index one. Size two.
- Poll. It answers `9` and moves the head to index two. Size one.
- Offer `7`. There is room, so it is written at `(2 + 1) % 3`, which is index zero, the cell `5` left behind. Size two.
- Peek. It reads index two and answers `2`, the older of the two values waiting.
- Poll. It answers `2` and moves the head to index zero. Size one.
- Poll. It answers `7` and moves the head to index one. Size zero.
- Poll. The queue is empty, so the call refuses.

## What the counts say

- Four offers were accepted and one was refused.
- Four polls answered values and the fifth refused.
- Two peeks answered values, and neither changed the queue.
- The peak size was three, which is the capacity, so the block was full once and never held more than it could.

## What the trace shows that the numbers do not

The wrap is visible only in the trace. The offer of `7` wrote into index zero while the head was at index two, so the queue's oldest value sat after its newest one in the block. The order is kept by the head and the size, not by the cells' positions.

## The two problems, traced

The recent counter pings `1`, `100`, `3001` and `3002`.

- Ping `1` keeps one time and answers `1`.
- Ping `100` keeps two and answers `2`.
- Ping `3001` drops `1`, because `1` is more than 3000 before `3001`, and answers `3`.
- Ping `3002` drops `100` and answers `3`.

The lunch line is served from `1, 1, 0, 0` with sandwiches `0, 1, 0, 1`.

- The first student wants `1` and the top sandwich is `0`, so the student goes to the back.
- The second student also wants `1` and rotates.
- The third student wants `0` and takes the top sandwich, which resets the lap.
- The fourth takes `1`, then the two rotated students take the remaining two.
- Nobody is left, so the answer is `0`.

The second official case is `1, 1, 1, 0, 0, 1` against `1, 0, 0, 0, 1, 1`, where three students are left holding a preference the remaining sandwiches cannot satisfy.


![Diagram: the lesson in four steps](../diagrams/fifo-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Offer 5, 9, 2"]
 A --> B["The fourth offer is refused"]
 B --> C["Poll 5 then 9"]
 C --> D["Offer 7 reuses a cell"]
```

</details>
