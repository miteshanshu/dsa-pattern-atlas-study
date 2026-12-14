[Trees](../README.md) | [Repository root](../../README.md)

# The height the walk returns

## One number up, one candidate kept

At every node the walk does two things with the same pair of numbers. It keeps the two heights added as a candidate for the diameter, because a path that turns here is that long. And it returns one plus the larger of the two, because a path that goes on upward can only use one side.

The first is the answer, the second is what the node above needs. Keeping them apart is the whole discipline of the form.

## Why the returned number is the larger side

If a path arrives from above and continues through this node, it can go down only one side. So the most it can gain here is the value of this node plus the taller side. Returning both sides added would let the node above build a path that goes down two branches of the same subtree, which is not a path.

## What the counters say

On the lesson tree the walk reports six visits, because every node is visited once, and a best of four edges. The calls nest three deep, which is the height.

## Where it goes wrong

- Returning the diameter instead of the height.
- Returning the smaller side.
- Forgetting that a leaf returns one, not zero.
- Letting the best be overwritten by a smaller candidate.

![Diagram: both sides in, one side out](../diagrams/diam-height.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Ask the left subtree for its height] --> B[Ask the right subtree for its height]
  B --> C[The path through this node is both heights added]
  C --> D[Keep it if it beats the best so far]
  D --> E[Return one plus the larger height]
```

</details>
