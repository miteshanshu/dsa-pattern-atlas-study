[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Five Values, Two Drains

## The script

The queue starts empty with two cells. The script is: push `1`, `2`, `3`, peek, drain, push `4`, `5`, drain again. The two-queue variant runs the same script so the two costs can be compared.

## Call by call

- Push `1`, `2`, `3`. Each joins the back of the line, which grows from two cells to four. The line reads `1 2 3` and no rotation has happened.
- Peek. Two rotations bring `3` to the front, the read answers `3`, and one more rotation puts it back. The line is `1 2 3` again and the rotation count is three.
- Pop. Two rotations bring `3` to the front and the removal answers `3`. Five rotations so far.
- Pop. One rotation brings `2` to the front and the removal answers `2`. Six rotations.
- Pop. No rotation is needed, because one value is already at the front. The removal answers `1`. Seven rotations, and the line is empty.
- Push `4` and `5`, then drain. The first pop rotates once and answers `5`, the second needs no rotation and answers `4`.

## What the counters say

- Five pushes, five pops, one peek.
- Seven rotations: three for the peek, two for the first pop, one each for the second and the fourth, and none for the rest.
- A peak of three values, which is the most the line ever held.

## The same script on two queues

- The pushes cost nothing on the first value, one move on the second and two on the third, because each push drains everything already held.
- After the drain the full queue is empty, so the pushes of `4` and `5` cost nothing and one move.
- Four moves in total, against seven rotations, and the pops cost nothing beyond the removal.

## Reading the two numbers

Both counts are work that has to happen somewhere. Rotation pays at every removal and the drain pays at every push, and neither is free. The script's peek is what makes the rotating total larger than the drain's, because a read on a rotating stack has to walk the newest value to the front and back again.

## The two problems, traced

The exclusive time problem reads a log of function starts and ends.

- `0:start:0` opens frame `0` at the start of timestamp 0.
- `1:start:2` opens frame `1` and closes frame `0`'s run from 0 to 2, so `0` holds two units.
- `1:end:5` closes frame `1`, which ran from the start of 2 to the end of 5, so `1` holds four units.
- `0:end:6` closes frame `0`, which ran from the start of 6 to the end of 6, one more unit, so `0` holds three.
- The answer is `3` for `0` and `4` for `1`.

The fancy string problem keeps a block of survivors and refuses a third equal letter in a row.

- `leeetcode`: the second `e` is appended, the third is refused, and the rest is appended, which gives `leetcode`.
- `aaabaaaa`: two `a`s are kept, the third is refused, then `b`, then two more `a`s, which gives `aabaa`.


![Diagram: five values, two drains](../diagrams/rs-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push 1, 2, 3 into the queue"]
 A --> B["A peek rotates twice and back"]
 B --> C["The drain answers 3, 2, 1"]
```

</details>
