[Trees](../README.md) | [Repository root](../../README.md)

# 2096. Step-By-Step Directions From a Binary Tree Node to Another

## The statement

Given the root of a binary tree with distinct values, a start value and a destination value, return the shortest route from the start node to the destination node as a string of `L`, `R` and `U` steps.

## Hints

1. The shortest route goes up to the node where the two root routes part and then down, so record both routes from the root.
2. A route from the root is a string of left and right steps, recorded while descending.
3. Drop the shared prefix, write one `U` per remaining start step, then append the remaining destination steps.

## The solution

```java
public final class Q2096 {

    private Q2096() {
    }

    public static String getDirections(PathsNode root, int startValue, int destValue) {
        String fromRootToStart = route(root, startValue, new StringBuilder());
        String fromRootToDest = route(root, destValue, new StringBuilder());
        int shared = 0;
        while (shared < fromRootToStart.length() && shared < fromRootToDest.length()
                && fromRootToStart.charAt(shared) == fromRootToDest.charAt(shared)) {
            shared++;
        }
        StringBuilder answer = new StringBuilder();
        for (int step = shared; step < fromRootToStart.length(); step++) {
            answer.append('U');
        }
        answer.append(fromRootToDest, shared, fromRootToDest.length());
        return answer.toString();
    }

    private static String route(PathsNode node, int value, StringBuilder steps) {
        if (node == null) {
            return null;
        }
        if (node.value == value) {
            return steps.toString();
        }
        if (node.left != null) {
            steps.append('L');
            String found = route(node.left, value, steps);
            if (found != null) {
                return found;
            }
            steps.setLength(steps.length() - 1);
        }
        if (node.right != null) {
            steps.append('R');
            String found = route(node.right, value, steps);
            if (found != null) {
                return found;
            }
            steps.setLength(steps.length() - 1);
        }
        return null;
    }
}
```

## Why it is right

The route from the root to a node is unique in a tree, and the two routes share exactly the steps down to their deepest common ancestor. Everything below that point is different, so the shortest route is to undo the start's remaining steps with `U` and then take the destination's remaining steps.

The search records a step before descending and removes it when that branch fails, so the string it returns is the path to the value and nothing else.

## Cost

Each search visits at most every node once, so the cost is linear in the nodes, and the extra space is the depth of the tree for the recursion and the two recorded routes.

## Edges

- `[5, 1, 2, 3, null, 6, 4]` with start `3` and destination `6` answers `UURL`.
- `[2, 1]` with start `2` and destination `1` answers `L`.
- When the start is the root the answer holds no `U`, and when the destination is the root it is all `U`.

![Diagram: two routes and a shared prefix](../diagrams/walk-solution-2096.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Record the steps to the start] --> B[Record the steps to the destination]
  B --> C[Drop the shared prefix]
  C --> D[Go up then down]
```

</details>
