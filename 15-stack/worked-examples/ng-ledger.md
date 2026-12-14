[Stack](../README.md) | [Repository root](../../README.md)

# The lesson array, position by position

## The script

Eight values: three, one, four, one, five, nine, two, six. Each is read once, and the stack holds the positions still waiting.

## One position at a time

- Three, position zero. The stack is empty, so nothing is answered. Push zero. Stack from the bottom: zero.
- One, position one. One is smaller than three, so nothing is answered. Push one. Stack: zero, one.
- Four, position two. Four is greater than one, so one is answered with two and popped. Four is greater than three, so zero is answered with two and popped. Push two. Stack: two.
- One, position three. Smaller than four, so nothing is answered. Stack: two, three.
- Five, position four. Greater than one, so three is answered with four and popped. Greater than four, so two is answered with four and popped. Push four. Stack: four.
- Nine, position five. Greater than five, so four is answered with five and popped. Push five. Stack: five.
- Two, position six. Smaller than nine, so nothing is answered. Stack: five, six.
- Six, position seven. Greater than two, so six is answered with seven and popped. Six is smaller than nine, so five keeps waiting. Push seven. Stack: five, seven.

## What the ledger shows

- Eight pushes, one per position.
- Six pops, at positions two, four, five and seven.
- Two positions left waiting, five and seven, which are the two with no greater value to their right.
- The answers are two, two, four, four, five, none, seven and none.

The two pops at position two are the case worth noticing: one arrival answered two waiters, and it answered them from the top down, which is the order the stack was holding them in.

## Where the counts come from

The pushes are the length because every position is pushed. The pops are the positions that have a greater value later, which is six of the eight. The two left are the last value and the largest value, and neither can be answered by anything to its right.

The direct scan on the same array reads ten pairs: position zero reads two pairs, position one one pair, position three three pairs, position six one pair, and the answered positions read one each. The stack reads eight values, which is the length and no more.

![Diagram: Eight values, eight pushes](../diagrams/ng-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Eight values"]
 A --> B["Eight pushes"]
 B --> C["Six pops"]
 C --> D["Two left waiting"]
```

</details>

