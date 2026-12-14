[Trees](../README.md) | [Repository root](../../README.md)

# 18. Top View

## The problem in one line

The top view keeps the first node met at each horizontal distance, so it is a level walk that records a value only the first time it reaches a distance.

## Why distance, not depth

The [previous row](17-vertical-order-traversal.md) grouped every value by column. This row keeps only one value per column, the one nearest the root, which is what you would see looking down at the tree.

Horizontal distance is the same number the previous row called a column: the root sits at zero, a left child moves one left and a right child one right. The difference is what the walk does with it. The top view keeps the first value recorded at each distance and ignores every later one.

## Why the first value is the top one

A level walk reaches nodes in order of depth, so the first node recorded at a distance is the shallowest one there. Any later node at the same distance is lower down and hidden behind it, which is exactly what the top view leaves out.

## On the lesson tree

The lesson tree has one at the root, two and three below it, four and five under two, and six under three's right.

Its distances run from minus two to plus two: four at minus two, two at minus one, one at zero, three at plus one and six at plus two. Five also sits at zero but is hidden behind one, so the top view is four, two, one, three, six from six visits.

## The code

The walk that keeps only the first value at each distance:

```java
            seen.putIfAbsent(place, node.value);
```

The engine with both views, the array-form oracle and the two practice problems are in [Views](../src/main/java/atlas/attop/Views.java), [TopOracle](../src/main/java/atlas/attop/TopOracle.java), [Q863](../src/main/java/atlas/attop/Q863.java) and [Q1161](../src/main/java/atlas/attop/Q1161.java).

## What it costs

One visit per node, so the cost is linear in the nodes, and the extra space is the widest level for the queue plus one entry per distance for the answer.

## Where it goes wrong

- Letting a later value replace the first, which turns the top view into the bottom view.
- Recording only at leaves, which loses every node on the way down.
- Reading the distances in the order the walk met them, which is not left to right.
- Recomputing a distance from the value instead of carrying it.

The [distance page](../explanations/top-distance.md) and the [first value page](../explanations/top-first.md) take the two halves apart, and the [comparison](../comparisons/top-forms.md) sets the two views side by side.

![Diagram: the first value at each distance](../diagrams/18-top-view.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Walk the tree by level] --> B[Carry the horizontal distance]
  B --> C[Record the first value at each distance]
  C --> D[Read the distances left to right]
  D --> E[That is the view from above]
```

</details>
