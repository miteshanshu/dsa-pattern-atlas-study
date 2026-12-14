[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The ancestor

## What is kept on the way down

The descent keeps one reference: the last node it went left from. That node is the smallest ancestor larger than the value seen so far, because every later step down the left side is larger still and every step right is smaller.

- Going left records the node, because the value is below it on its left.
- Going right keeps the record, because the node is smaller than the value and cannot be the answer.
- Finding the value stops the descent, and the record is the answer when the value has no right subtree.

## The trace of forty

| Node | Compared with 40 | Record | Next |
| --- | --- | --- | --- |
| 50 | larger | 50 | left |
| 30 | smaller | 50 | right |
| 40 | equal | 50 | the node has no right subtree |

The record is the fifty, which is the successor. The same trace on twenty records fifty and then thirty, and the answer is thirty, which is the parent.

## The trace of fifty

| Node | Compared with 50 | Record | Next |
| --- | --- | --- | --- |
| 50 | equal | none | right, to 70 |
| 70 | larger | not needed | left, to 60 |
| 60 | none below | not needed | the answer is 60 |

The record was never used, because the node had a right subtree and the answer came from below it.

## What the walk would cost

A walk in order would find the successor of one value after reading every value below it, which on the lesson tree costs up to seven visits where the descent costs three. The descent wins because the rule tells it where to look at every step.

![Diagram: the record on the way down](../diagrams/sc-ancestor.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Keep the last node the descent went left from] --> B[It is the smallest larger ancestor]
  B --> C[Going right keeps the record]
  C --> D[Finding the value ends the descent]
  D --> E[The record answers the ancestor case]
```

</details>

## Where to read next

[The two cases](sc-cases.md) puts the two answers side by side, and [the forms](../comparisons/sc-forms.md) compares the descent with a walk.
