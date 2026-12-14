[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The recursion, the loop and the two replacements

## Two forms of one removal

| Form | Space | Returns |
| --- | --- | --- |
| Recursion | the depth | the rewritten subtree |
| Loop | one reference | the root it was given |

The recursion is the natural form here, because a removal changes the child link of the parent, and returning the rewritten subtree is exactly that change. A loop has to remember the parent to rewire it, which is one more variable for the same work.

## Successor against predecessor

| Replacement | Comes from | Effect |
| --- | --- | --- |
| Successor | the leftmost of the right subtree | raises a larger value |
| Predecessor | the rightmost of the left subtree | lowers a smaller value |

Both keep the order and both cost one extra descent. Neither is more correct; the difference is which side of the tree the new value comes from, and therefore which shape results.

## Choosing

- Use the recursion, because the removal rewrites a link and returns the subtree that owns it.
- Use the successor when a stable convention matters, as most libraries do.
- Use the predecessor when the left side is shallower, if the cost of the extra descent matters.
- Remember that a removal of two children is two removals: the replacement and then the successor's own.

![Diagram: the two forms](../diagrams/del-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A recursion returns the new subtree] --> B[A loop keeps the parent]
  B --> C[Both cost the depth]
  C --> D[The replacement adds one descent]
  D --> E[The extra space is the height]
```

</details>

## Where to read next

[The successor](../explanations/del-successor.md) explains why the replacement keeps the order, and [the ledger](../worked-examples/del-ledger.md) records the counts of every case.
