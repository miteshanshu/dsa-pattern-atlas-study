[Binary Search Trees](../README.md) | [Repository root](../../README.md)

# The loop, the recursion and the stream

## Two forms of one insert

| Form | Space | Rewires |
| --- | --- | --- |
| Loop | one reference | the empty link it found |
| Recursion | the depth | each link on the way back |

Both compare once per level and both hang the new node on the same empty reference. The loop knows the parent because it stands on it; the recursion knows it because the call that made it receives the rewritten child back.

## One insert and a stream

| Question | Reads | Cost |
| --- | --- | --- |
| One value | one path | the depth |
| A stream of values | one path per value | the sum of the depths |
| A sorted stream | one path per value | one comparison more per value |

The stream cost is the interesting one, because it shows the shape growing under the insertions. Ten comparisons build the seven-value lesson tree, and twenty-one build the chain from the same seven values in sorted order.

## Choosing

- Use the loop for a single insert into a tree that may be deep, because it keeps no stack.
- Use the recursion when the same function has to return the rewritten subtree, as a delete does.
- Watch the arrival order whenever a stream fills a tree: a sorted stream is the worst case.
- Refuse duplicates rather than deciding a side for them, because the rule reserves both sides for values that differ.

![Diagram: the two forms](../diagrams/ins-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[A loop moves one reference] --> B[A recursion returns the subtree]
  B --> C[Both compare once per level]
  C --> D[Both cost the depth]
  D --> E[The recursion rewires on the way back]
```

</details>

## Where to read next

[The shape](../explanations/ins-shape.md) shows what the arrival order does, and [the ledger](../worked-examples/ins-ledger.md) records the counts of every form.
