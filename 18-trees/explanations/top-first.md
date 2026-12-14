[Trees](../README.md) | [Repository root](../../README.md)

# The first value at a distance

## Why the first one wins

A level walk visits every node of one depth before any node of the next, so the first node it meets at a distance is the shallowest there. Looking down at the tree, that is the node you see; anything lower at the same distance is behind it.

So the rule is to record a value only when the distance has not been recorded yet, and to ignore every later one. A single map lookup decides it.

## Why the bottom view is the opposite

The same walk with the opposite rule keeps the last value at each distance, which is the deepest node there, and that is the bottom view. The two views differ by one line, which is why they are taught together.

## What the counters say

On the lesson tree both views cost six visits, and the top view hides exactly one node, five, behind one at distance zero.

## Where it goes wrong

- Replacing a recorded value, which turns the top view into the bottom view.
- Recording at every node in a depth-first walk, where the first node met at a distance may be deep.
- Reading the map in insertion order, which follows the walk rather than the page.
- Skipping the root, which leaves distance zero empty.

![Diagram: the first value](../diagrams/top-first.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[The level walk reaches shallow nodes first] --> B[So the first value at a distance is highest]
  B --> C[Keep it and ignore later ones]
  C --> D[That is the top view]
```

</details>
