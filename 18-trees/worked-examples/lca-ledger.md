[Trees](../README.md) | [Repository root](../../README.md)

# The ledger of one ancestor question

## The tree

```
        1
       / \
      2   3
     / \   \
    4   5   6
```

## Asked by recursion

For four and five the walk reaches four, which reports itself, and five, which reports itself. Two receives one report from each side, so two is the answer. Six visits in all.

For four and six the left side reports four and the right side reports six, so one is the answer, again in six visits.

For two and four the walk reaches two, which is one of the values, so it reports itself and never looks below. Two is the answer, because a node is a descendant of itself.

## Asked by the parent map

The map records that two and three have parent one, that four and five have parent two, and that six has parent three, so six nodes are mapped.

Marking the ancestors of four gives four, two and one. Climbing from six gives six, then three, then one, which is marked, so one is the answer after six steps. The same map answers four and five at two.

## The same answers from the array form

The tree as slots is `[1, 2, 3, 4, 5, gap, 6]`. Walking the two indices up to their meeting slot gives two for four and five, and one for four and six.

## What the ledger proves

Both forms and the array form agree, and the counters say what each cost: six visits for a query, or six visits once and six steps per query afterwards. The lesson's demo prints the same numbers, which is why the row's tests can assert them exactly.

![Diagram: the ledger](../diagrams/lca-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Four and five meet at two] --> B[Four and six meet at one]
  B --> C[Two is a descendant of itself]
  C --> D[So two is the answer for two and four]
```

</details>
