[Trees](../README.md) | [Repository root](../../README.md)

# Three ways to compare two trees

## The forms

The same question has three written forms, and they differ in what they walk and when they stop.

| Form | Walk and when it stops |
| --- | --- |
| Paired walk | Both trees at once, stops at the first difference |
| Shape string | Each tree alone, never stops early |
| Queue by level | Both rows at once, stops at the first difference |

## The paired walk

Two references move together, one per tree, and the answer comes from the pair that differs. It stops as soon as a difference is found, so a mismatch near the root costs almost nothing, and the extra space is the height.

## The shape string

Each tree is written out as one string with its values and its empty places, and the two strings are compared. It is the shortest code to write and the easiest to check by hand, but it reads both trees completely even when they differ at the root, and it builds a string proportional to the size of each tree.

## The queue by level

Two queues hold one row of each tree, and the rows are compared level by level. It is the paired walk written without recursion, so it stops at the same pair and costs the same time, but it holds a whole level of both trees instead of one path, which is the widest row rather than the height.

## Which to choose

The paired walk is the default, because it stops early and its space is the height. The shape string is worth writing when a quick check is all that is needed or when the comparison has to be stored. The queue is worth writing when the recursion would go too deep for the language's stack.

![Diagram: three forms](../diagrams/sim-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[One tree alone] --> B[Two trees together]
  B --> C[Or compare written shapes]
  C --> D[The walk stops earlier]
```

</details>
