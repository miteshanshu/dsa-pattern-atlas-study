[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# Why both ends are kept

## Two shapes of a broken order

An exchange moves two values, and where those values sit in the order decides how many descents appear.

| Shape | Descents | What names the pair |
| --- | --- | --- |
| Neighbours in the order | one | the descent itself |
| Far apart in the order | two | the first descent and the last |

The lesson tree is the far case: 20 and 60 are four places apart, so the order descends at 60 and 30 and again at 50 and 20.

## The two references

The pass keeps a reference for the larger value and a reference for the smaller value, and treats them differently.

| Reference | Written when | Kept from |
| --- | --- | --- |
| The larger value | a descent appears | the first descent |
| The smaller value | a descent appears | the last descent |

Writing the larger value only when it is still empty is what keeps the first descent. Overwriting the smaller value every time is what keeps the last. Swapping those two rules repairs the wrong pair, and the failure is quiet: the tree comes back with a different pair of values exchanged and the order still descending.

## The near case

A chain of 10, 20 and 30 with 20 and 30 exchanged reads 10, 30, 20. There is one descent, at 30 and 20, and it fills both references at once, so the first-descent rule and the last-descent rule agree. That is why the near case hides the bug: it is the far case that tells the two rules apart.

## Why the count of descents is not the count of exchanges

Two descents are still one exchange. The count says only whether the two values are neighbours in the order, which is a fact about the pair, not about how much work the repair takes.

![Diagram: why both ends are kept](../diagrams/sw-ends.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The two values sit apart in the order] --> B[The order descends twice]
  B --> C[The first descent names the larger value]
  B --> D[The last descent names the smaller value]
  C --> E[Keep the larger from the first]
  D --> F[Overwrite the smaller at each descent]
```

</details>

## Where to read next

- [The pass itself](sw-pass.md)
- [The ledger of this row](../worked-examples/sw-ledger.md)
- [The row that teaches the pass](../notes/15-recover-swapped-bst.md)
