# The ledger of cases

![Diagram: how the ledger is read](../diagrams/ltf-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One small predicate"] --> B["Both readings from the run"]
 B --> C["They differ by one"]
 C --> D["The array boundary and its count"]
 D --> E["Both practice answers"]
```

</details>

## Why a ledger

The four readings are easy to mix up, so the row writes down the answers for one predicate and reads them out of the run rather than working them out by hand. The predicate is whether a candidate is at most three, over the range zero to seven.

| Reading | Answer |
| --- | --- |
| Last true | 3 |
| First false | 4 |
| Difference | 1 |

## The array case

The same boundary on one, two, two, two, five with the target two.

| Reading | Answer |
| --- | --- |
| Last at most two | 3 |
| Count at most two | 4 |

The count is the index plus one, because the entries at most the target start at the first index of the array rather than after a boundary inside it.

## The practice cases

Both practice problems answer their official examples on the same run.

| Problem | Answers |
| --- | --- |
| 1608 | 2, -1, 3 |
| 1898 | 2, 1, 0 |

## What the ledger is for

Every cell is a number the demo printed. A page that carries a value the program never prints can drift away from the code without anyone noticing, so a cell the demo does not print stays empty rather than guessed.

## Where to read next

- [Last true and first false](../notes/03-last-true-first-false.md)
- [The practice route](../problem-sets/ltf-practice.md)
- [Chapter 23](../README.md)
