[Queue](../README.md) | [Repository root](../../README.md)

# Worked Example: Six Numbers from One Seed

## The script

The line starts empty with two cells and is asked for the first six binary numbers. The straight loop over the integers runs beside it and the two are compared at the end.

## Call by call

- Seed `1`. The line holds `1` and nothing has been written.
- Dequeue `1`, write it down, append `10` and `11`. The answers are `1` and the line holds `10 11`.
- Dequeue `10`, write it down, append `100` and `101`. The answers are `1 10` and the line holds `11 100 101`.
- Dequeue `11`, write it down, append `110` and `111`. The answers are `1 10 11` and the line holds `100 101 110 111`.
- Dequeue `100`, `101` and `110`, writing each and appending its children. The six answers are `1 10 11 100 101 110` and the line holds seven waiting values.

## What the counters say

- Six answers produced and six dequeues, one per answer.
- Thirteen enqueues: one seed plus two for each of the six values taken.
- A peak of seven, which is the widest the line ever got before the loop stopped.

## Reading the numbers

Every answer's parent is an earlier answer: `10` comes from `1`, `100` from `10`, `110` from `11`. That is the property the tests check on the whole run, and it is what makes the order numeric without any sorting.

## The two problems, traced

The lock problem starts at `0000` and turns one wheel one step at a time.

- With the five dead ends, the shortest route to `0202` is six turns, and the walk finds it level by level.
- With `8888` blocked and `0009` wanted, the answer is one turn, because the last wheel goes from `0` to `9` directly.
- With every neighbour of `8888` blocked, the target cannot be reached and the answer is `-1`.

The counting problem asks for the number of ones in each number up to `n`.

- For `n` of five, the answers are `0 1 1 2 1 2`: zero has none, one and two have one each, three has two, four has one and five has two.
- Each count comes from half the number plus its own last bit, so `5` is the count of `2` plus one, which is two.


![Diagram: six numbers, one seed](../diagrams/gb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Seed the line with 1"]
 A --> B["Six values come out"]
 B --> C["Thirteen enqueues and six dequeues"]
```

</details>
