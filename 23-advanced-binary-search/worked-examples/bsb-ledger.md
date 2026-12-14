# The ledger of cases

![Diagram: how the ledger is checked](../diagrams/bsb-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose a small predicate"] --> B["Write down both readings"]
 B --> C["Check they differ by one"]
 C --> D["Run the array cases"]
 D --> E["Compare every cell with the demo"]
```

</details>

## Why a ledger

The two readings are easy to confuse, so the row writes them down for the same predicate and reads the answers out of the run rather than working them out by hand. The predicate is whether a candidate is at least three, over the range zero to seven.

| Reading | Answer |
| --- | --- |
| First true | 3 |
| Last false | 2 |
| Difference | 1 |

## The array cases

The same boundary on the array one, two, two, two, five, with the target two.

| Reading | Answer |
| --- | --- |
| First at least two | 1 |
| Last below two | 0 |
| Count equal to two | 3 |

The count is the distance between the two boundaries, which is why the third row is three rather than one: the run of equal entries sits between them.

## The practice cases

The two practice problems answer their official examples on the same run.

| Problem | Answers |
| --- | --- |
| 2529 | 3, 3, 4 |
| 275 | 3, 2 |

## What the ledger is for

Each row is a number the demo printed, not a number worked out on paper. A page that carries a value the program never prints is a page that can drift away from the code without anyone noticing, so the cells the demo does not print stay empty rather than guessed.

## Where to read next

- [First true and last false](../notes/02-first-true-last-false.md)
- [The practice route](../problem-sets/bsb-practice.md)
- [Chapter 23](../README.md)
