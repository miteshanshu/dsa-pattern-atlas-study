[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of a mirror check

## The tree

The mirror tree is one at the root, two and two below it, three and four under the left two, and four and three under the right two.

```
        1
       / \
      2   2
     / \ / \
    3  4 4  3
```

## The pairs, in the order the walk compares them

| Pair | What happens |
| --- | --- |
| left two against right two | 2 and 2 match, go deeper |
| 3 against 3 | 3 and 3 match, go deeper |
| 4 against 4 | 4 and 4 match, go deeper |
| four empty pairs | nothing to compare, and they match |

Seven pairs in all, and every one of them matches, so the tree is its own mirror.

## The lesson tree

The lesson tree's first pair is two and three, whose values differ, so the walk stops after one pair and answers false.

## What the counters say

The mirror tree costs seven pairs and the lesson tree costs one, which is the difference between a walk that reaches the leaves and one that fails at the root.

## What the ledger proves

The pairing decides the answer, the values decide where the walk stops, and the counters say what it cost. The lesson's demo prints these numbers, which is why the row's tests can assert them exactly.

![Diagram: seven pairs, all matching](../diagrams/sym-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Seven pairs on the mirror tree] --> B[Two against two]
  B --> C[Three against three]
  C --> D[Four against four]
  D --> E[Every empty pair matches]
```

</details>
