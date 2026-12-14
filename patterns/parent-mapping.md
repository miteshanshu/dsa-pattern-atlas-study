[Patterns](../README.md) | [Repository root](../README.md)

# Parent Mapping

## Central idea and why it works

A tree points only downward, so any question that needs to go up has to be given a way up. Parent mapping records every node's parent in one walk, and after that the ancestors of any node are reachable by following the map, without walking the tree again.

The map is also how two ancestor chains are compared. Mark every ancestor of one value, then climb from the other until a marked value appears; the first shared value is the lowest shared ancestor. The same map answers every query on that tree, which is what makes it worth building.

The rules:

- Record the parent of every node once, and give the root a marker that ends the climb.
- Follow the map to build or mark one ancestor chain before climbing the other.
- Stop at the first shared value, because anything above it is shared too but not the lowest.
- Reuse the map for every query on the same tree, and rebuild it only when the tree changes.

## Complexity and when to choose it

Recording the map costs one visit per node and a map of the same size, so it is linear in the nodes and needs linear extra space. Each query then costs only the two depths. Choose it when several queries share one tree, or when the nodes themselves carry parent references so no map is needed at all. Prefer the recursive form for a single query on a tree that has no parent references.

## Template implementation

The row's engine: the map recorded once, then the two climbs.

```java
    public int byParentMap(LcaNode root, int first, int second) {
        reset();
        if (root == null) {
            return -1;
        }
        Map<Integer, Integer> parent = new HashMap<>();
        record(root, -1, parent);
        if (!parent.containsKey(first) || !parent.containsKey(second)) {
            return -1;
        }
        Set<Integer> above = new HashSet<>();
        Integer at = first;
        while (at != null && at != -1) {
            above.add(at);
            steps++;
            at = parent.get(at);
        }
        Integer other = second;
        while (other != null && other != -1) {
            steps++;
            if (above.contains(other)) {
                return other;
            }
            other = parent.get(other);
        }
        return -1;
    }
```

## Where it goes wrong

- Leaving the root's parent unmapped or unmarked, so the climb never ends.
- Marking the wrong chain first and reporting the top of the shared part.
- Rebuilding the map for each query, which discards the only advantage it has.
- Returning a value that is not in the tree, because the map's default entry was read as a parent.
- Treating the map as ordered, when the answer depends on the first shared value rather than the smallest.

The two forms are taken apart on the [recursion page](../18-trees/explanations/lca-recursion.md) and the [parent page](../18-trees/explanations/lca-parents.md), and the [first lesson](../18-trees/notes/15-lowest-common-ancestor.md) walks one tree through both.

![Diagram: the parent map](diagrams/parent-mapping.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Map each value to its parent] --> B[Mark every ancestor of one value]
  B --> C[Walk up from the other]
  C --> D[The first marked value is shared]
```

</details>
