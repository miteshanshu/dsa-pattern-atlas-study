[Queue](../README.md) | [Repository root](../../README.md)

# Three Ways to Measure a Walk

## A plain line, when every road costs the same

- The frontier is a line, and a node's distance is the number of roads it took to reach it.
- Marking a node when it is queued is safe here, because a node queued later can never be nearer.
- One pass over the roads answers the question, and the answer is the layer a node comes out in.
- This is the sixteenth row's walk, and it is wrong the moment one road costs less than another.

## A deque, when the costs are zero and one

- The frontier is a deque, and a free road pushes at the front while a paid road pushes at the back.
- A node is marked when it is taken rather than when it is pushed, because a cheaper road can still find it.
- The deque holds two costs at a time, so the order rises by at most one per pop and the first pop of a node is final.
- This is the form this row's guide writes, and it costs one pass over the roads.

## A heap, when the costs are anything

- The frontier is a priority queue keyed by distance, and the smallest distance always comes out first.
- Any non-negative weight works, including weights that are not whole numbers.
- Each push and each pop costs the logarithm of the frontier's size, so the walk is slower than the deque by that factor.
- This is the form to reach for when the two costs stop being two, and it is what the deque saves you from.

## Which is which

- The line answers a walk with one weight, and it is the only one of the three that can mark a node as it is queued.
- The deque answers a walk with two weights, and it is the one that keeps the layer order without a comparison.
- The heap answers a walk with any weights, and it is the one that pays for the generality on every step.

## What all three keep

All three keep one distance per node, never lower a settled node, and settle each node once. On the lesson the deque settles six nodes in the order `0 1 2 4 3 5` with costs `0 0 0 1 1 2`, and a plain sweep over the same roads gives the same six costs, which is the check the tests run on two hundred random graphs.

![Diagram: a line, a deque, a heap](../diagrams/zob-forms.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["BFS when all cost one"]
 A --> B["A deque for two costs"]
 B --> C["A heap for any cost"]
```

</details>
