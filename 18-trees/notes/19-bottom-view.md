[Trees](../README.md) | [Repository root](../../README.md)

# 19. Bottom View

## The problem in one line

The bottom view keeps the last node met at each horizontal distance, so it is a level walk that overwrites a distance every time it reaches one again.

## The same distance, the opposite rule

The [previous row](18-top-view.md) kept the first value at each distance, which is what you see looking down. This row keeps the last value instead, which is what you see looking up: the deepest node at each distance is the one that hides the ones above it.

Horizontal distance is the same number as before. The root sits at zero, a left child moves one left and a right child one right, and the distance travels with the node through the queue.

## Why the last value is the bottom one

A level walk visits every node of one depth before any node of the next, so a node met later at the same distance is always deeper than the one met earlier. Overwriting the entry on every visit leaves the deepest node at that distance, and that is the node seen from below.

The rule is one line different from the top view. There the map was written only when a distance was new, which kept the shallowest node. Here it is written every time, which keeps the deepest.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Its distances run from minus two to plus two. Four sits at minus two, two at minus one, one at zero, three at plus one and six at plus two. Five also sits at zero and is deeper than one, so it replaces one, and the bottom view is four, two, five, three, six from six visits and five distances.

## The code

The walk that lets the last value win:

```java
            seen.put(place, node.value);
```

The engine with both views, the array-form oracle and the two practice problems are in [BtmViews](../src/main/java/atlas/atbtm/BtmViews.java), [BtmOracle](../src/main/java/atlas/atbtm/BtmOracle.java), [Q993](../src/main/java/atlas/atbtm/Q993.java) and [Q1302](../src/main/java/atlas/atbtm/Q1302.java).

## What it costs

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the queue plus one entry per distance for the answer.

## Where it goes wrong

- Writing only the first value, which turns the bottom view into the top view.
- Reading the distances in the order the walk met them, which is not left to right.
- Recomputing a distance from the value instead of carrying it.
- Keeping every value per distance, when only the deepest one is wanted.

The [last value page](../explanations/btm-last.md) and the [level order page](../explanations/btm-levels.md) take the two halves apart, and the [comparison](../comparisons/btm-forms.md) sets the two views side by side.

![Diagram: the last value at each distance](../diagrams/19-bottom-view.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree by level] --> B[Carry the horizontal distance]
  B --> C[Record every value at each distance]
  C --> D[Let the last one win]
  D --> E[Read the distances left to right]
```

</details>
