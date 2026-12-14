# Disjoint set union

[Lesson](../24-graphs/notes/06-connected-components.md) · [Repository](../README.md)

![Diagram: disjoint set union](diagrams/disjoint-set-union.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
A["Clue: pairs arrive and groups merge"] --> B["One parent per item"]
B --> C["Find follows to the root"]
C --> D["Union joins two roots"]
D --> E["Smaller tree points at larger"]
E --> F["Path shortened on the way back"]
F --> G["Group count and sizes"]
```

</details>

## Recognition and preconditions

Use this when items are joined in pairs and the questions are whether two of them are in the same group, how many groups there are, or how big a group is. The precondition is that items can be numbered from zero to n minus one, because the structure is arrays indexed by number, and that groups only ever merge.

The tell in a problem statement is a list of pairs to be joined, or a question asked after every pair, and an answer that is a count of groups rather than a path between two of them.

## Template implementation

The compiled [DisjointSet](../24-graphs/src/main/java/atlas/graphs/DisjointSet.java) is the template. A find follows the parents to the root and shortens the path on the way back, and a union points the smaller root at the larger one.

```java
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        if (size[rootA] < size[rootB]) {
```

The count starts at the number of items and falls by one on every union that actually joins two groups, so a repeated pair changes nothing and the answer stays right.

## Costs and variants

A find is near constant after the two tricks, and a union is two finds, so a sequence of pairs costs the number of pairs times a number under five. The space is two arrays over the items, the parent and the size.

Dropping the path shortening leaves a logarithmic find, and dropping the union by size can leave a chain and a linear find. Keeping a list per root makes the members readable at the cost of a merge per union.

## Failure conditions and alternatives

A disjoint set cannot split a group again, so a question that removes an edge needs another structure. It cannot name a path between two items, only whether one exists, so a shortest path question wants the queue instead.

A graph whose edges are all known in advance and whose groups are only counted can be answered by the walk, which needs no second array and lists the members with the answer.

## Practice and related patterns

Run the [row's practice pair](../24-graphs/problem-sets/cc-practice.md). Read [the disjoint set read closely](../24-graphs/explanations/cc-union-find.md) for the two tricks, then [walking against joining](../24-graphs/comparisons/cc-walk-versus-join.md) for when each route is the right one. The [connected components guide](connected-components.md) is the same answer from the other side.
