[Stack](../README.md) | [Repository root](../../README.md)

# The lesson array, position by position

## The script

Eight values: five, two, seven, four, three, eight, one, six. Each is read once, and the stack holds the positions still waiting.

## One position at a time

- Five, position zero. The stack is empty, so nothing is answered. Push zero. Stack from the bottom: zero.
- Two, position one. Two is smaller than five, so zero is answered with one and popped. Push one. Stack: one.
- Seven, position two. Seven is larger than two, so nothing is answered. Stack: one, two.
- Four, position three. Four is smaller than seven, so two is answered with three and popped. Four is larger than two, so one keeps waiting. Stack: one, three.
- Three, position four. Three is smaller than four, so three is answered with four and popped. Three is larger than two, so one keeps waiting. Stack: one, four.
- Eight, position five. Eight is larger than three, so nothing is answered. Stack: one, four, five.
- One, position six. One is smaller than eight, three and two, so five, four and one are answered with six and popped in that order. Push six. Stack: six.
- Six, position seven. Six is larger than one, so nothing is answered. Stack: six, seven.

## What the ledger shows

- Eight pushes, one per position.
- Six pops, at positions one, three, four and six.
- Two positions left waiting, six and seven, which are the last value and a value with nothing smaller after it.
- The answers are one, six, three, four, six, six, none and none.

The three pops at position six are the case worth noticing: one arrival answered three waiters, and it answered them from the top down, which is the order the stack was holding them in.

## Where the counts come from

The pushes are the length because every position is pushed. The pops are the positions that have a smaller value later, which is six of the eight. The two left are the one at position six, which nothing beats, and the six at the end.

The direct scan reads twelve pairs: position zero one, position one five, position two one, position three one, position four two, position five one, position six one, and the last reads none. The stack reads eight values, which is the length and no more.

![Diagram: Eight values, eight pushes](../diagrams/ns-ledger.png)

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

