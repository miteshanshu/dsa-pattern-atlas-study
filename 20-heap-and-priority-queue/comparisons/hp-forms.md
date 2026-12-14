[Heap & Priority Queue](../README.md) | [Repository root](../../README.md)

# The array rule or sorted order

## The two readings

| Reading | What it promises | Cost to keep |
| --- | --- | --- |
| A heap | the smallest value is at the front | one comparison per edge |
| A sorted array | every pair is in order | a move per insert, or a sort |

A heap is weaker on purpose. It answers one question, which is what the smallest value is, and it answers it without ordering anything it does not have to.

## Where each one is the right reading

A sorted array is the right reading when the whole order is needed: a binary search, a range query, an answer that names the values in order. A heap is the right reading when only the front matters and values keep arriving: the smallest of a stream, the k largest of a list, the next pile to halve.

| Question | Reading |
| --- | --- |
| What is the smallest value of a fixed list | a heap, or one scan |
| What are the values in order | sorting |
| What is the smallest value after each change | a heap |
| What are the k largest values so far | a heap of k values |

## The same rule under another name

The ordering rule of a search tree and the heap rule look alike and are not the same. A search tree orders every pair through the shape of the tree; a heap orders only the edges, and its shape is fixed by the count rather than by the values.

| Structure | Rule | Shape |
| --- | --- | --- |
| A search tree | left below, right above, at every node | decided by the values |
| A heap | parent no larger than its children | decided by the count |

![Diagram: the two readings](../diagrams/hp-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[An array can hold any values] --> B[The invariant says where the smallest stands]
  B --> C[A repair fixes one path down]
  C --> D[The bottom-up build repairs every node]
  D --> E[Both keep the values and change only their places]
```

</details>

## Where to read next

- [The rule the array keeps](../explanations/hp-invariant.md)
- [One repair down a path](../explanations/hp-repair.md)
- [The row that states the rule](../notes/01-min-heap.md)
