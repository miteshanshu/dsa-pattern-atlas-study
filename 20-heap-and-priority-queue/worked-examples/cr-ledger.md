[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The ledger of the fifteenth row

## What this page records

Every number here comes from running the row's code. The runs are small on purpose, and the thousand-character run uses the same code on a string of twenty-six letters.

## The lesson runs

| Input | Heap | Slots |
| --- | --- | --- |
| aab | aba | aba |
| aaab | none | none |
| vvvlo | vlvov | vlvov |
| a | a | a |
| aaabbb | ababab | ababab |

| Input | Pops | Pushes | Holds |
| --- | --- | --- | --- |
| aab | 3 | 1 | 1 |
| vvvlo | 5 | 2 | 2 |
| aaabbb | 6 | 4 | 4 |
| a | 1 | 0 | 0 |

A pop is a character taken from the heap, a push is a held character released back into it, and a hold is a character kept out of the next round. The refused input makes no pop at all, because the ceiling of half is checked before any placement.

## The thousand characters

A thousand characters spread evenly over twenty-six letters came out with no two neighbours equal from both readings, with the same counts as the input, at a cost of 1000 pops, 974 pushes and 974 holds for the heap reading.

## The two problems

| Problem | Reading | Answer |
| --- | --- | --- |
| 767 | aab | aba |
| 767 | aaab | nothing, because the a count passes the ceiling |
| 767 | vvvlo | vlvov |
| 984 | one a and two bs | a valid three character string such as bab |
| 984 | four as and one b | aabaa |
| 984 | no as and two bs | bb |

The second problem has many valid answers, so its checks are on the length, the counts and the absence of three equal neighbours rather than on one exact string. Every pair of counts up to forty was checked that way.

![Diagram: the ledger of the arrangement](../diagrams/cr-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[aab arranges as aba in three pops] --> B[vvvlo arranges as vlvov in five]
  B --> C[aaab cannot be arranged at all]
  C --> D[A thousand characters cost 1000 pops and 974 holds]
  D --> E[Both readings give the same text]
```

</details>

## Where to read next

- [Why the frequent character is held](../explanations/cr-hold.md)
- [The reading without a heap](../explanations/cr-slots.md)
- [Practice route](../problem-sets/cr-practice.md)
