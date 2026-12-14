[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The array, the list and the insertion

## Three ways to build the same tree

| Build | Given | What it does per value |
| --- | --- | --- |
| The array | a sorted array | one read, no search |
| The list | a sorted linked list | one pass, filled in order |
| The insertion | any order | a path from the root |

The first two produce a balanced tree. The third produces whatever the order describes, which is a chain when the order is sorted.

## The list form in detail

A linked list cannot be indexed into the middle, so the list form turns the problem around: the count gives the shape, and the recursion fills the values in the order it visits the nodes, which is the order the list is in.

| Question | The array | The list |
| --- | --- | --- |
| How is the middle found | by index | not at all |
| How are values read | by index | one cursor, in order |
| What is remembered | two indexes | the count and a cursor |

## The cost that separates them

Both cost one step per value and the height in recursion space. The list form adds one cursor and no extra storage, which is why it is the better answer when the input is a list: reading a list into an array first would cost the whole list in space for no gain in time.

## Where each one is the wrong tool

- The insertion build is the wrong tool when the input is sorted, since it builds a chain.
- The array build is the wrong tool when the input is a list that must not be copied.
- The list build is the wrong tool when the values are already in an array, because the cursor walk hides the indexes that were free.

![Diagram: the array, the list and the insertion](../diagrams/bal-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An array is indexed into the middle] --> B[A list is walked with a cursor]
  B --> C[The count gives the shape]
  C --> D[The values are filled in order]
  D --> E[Insertion instead builds whatever the order says]
```

</details>

## Where to read next

- [Why the middle balances the tree](../explanations/bal-middle.md)
- [The ledger of this row](../worked-examples/bal-ledger.md)
- [The row that teaches the build](../notes/17-sorted-array-to-bst.md)
