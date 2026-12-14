[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The descent, the recursion and the walk

## Three routes to the predecessor

| Form | Steps on the lesson tree | Space | Answers for an absent value |
| --- | --- | --- | --- |
| Descent with a record | the depth plus one edge | one reference | nothing |
| Recursion with a record | the same | the height | nothing |
| Walk of the order | the position in the order | one stack | the nearest value below |

The first two read the same nodes and report the same steps. The third reads the values from the top of the order and stops at the first one below the target, which makes it the floor question rather than the predecessor question.

## Against the successor row

| Question | Record kept | Case below | Case above |
| --- | --- | --- | --- |
| Successor | the last node it went left from | the leftmost of the right subtree | the lowest larger ancestor |
| Predecessor | the last node it went right from | the rightmost of the left subtree | the last smaller ancestor |

The two rows are the same algorithm with the sides exchanged, and a single descent that keeps both records answers both questions.

## Choosing

- Use the descent when the value is known to be in the tree.
- Use the walk when the nearest value below an absent target is wanted, or when the answer must be found without a record.
- Use the recursion only when the shape is shallow, because it holds the same stack as the loop plus the calls.
- Never report the walk's answer as the predecessor of a value that is not in the tree.

![Diagram: three routes, two questions](../diagrams/pd-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The descent keeps one record] --> B[The recursion keeps it down the calls]
  B --> C[The walk stops at the first value below]
  C --> D[Only the walk answers for an absent value]
```

</details>

## Where to read next

[The walk](../explanations/pd-walk.md) shows where the routes differ, and the [note](../notes/11-inorder-predecessor.md) holds the counters.
