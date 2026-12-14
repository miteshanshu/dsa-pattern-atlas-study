# The distance array is the visited mark

## The rule

One array holds a distance per vertex, filled with minus one to mean unseen. The source is written as zero before the walk starts. A neighbour is pushed only when its entry is still minus one, and it is written as the current vertex's distance plus one at the same moment.

```java
        Arrays.fill(distance, -1);
        distance[source] = 0;
```

## Why no second array is needed

A separate visited array would record the same fact as "this entry is no longer minus one". Two arrays that always agree are one array waiting to disagree, so the row keeps the single one and reads the marker out of it.

The cost of that choice is a small one to state: minus one has to mean unseen rather than "distance unknown", because the source's own distance is zero.

## What minus one left over means

A vertex still holding minus one when the queue empties cannot be reached from the source at all. That is not an error in the walk; it is the answer to a different question, and it is why the row's tests check a graph in two pieces as well as a graph that is connected.
![Diagram: the distance array is the visited mark](../diagrams/spath-distance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A["Distance minus one means unseen"] --> B["Write it when first reached"]
    B --> C["Never write it twice"]
    C --> D["Minus one left over: unreachable"]
```

</details>
