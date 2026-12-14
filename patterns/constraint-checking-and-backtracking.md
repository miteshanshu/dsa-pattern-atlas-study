# Constraint Checking + Backtracking

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A search that decides one position at a time and tests a rule before it places a choice, where the rule reads only the part of the answer that is already fixed. The pattern is the one behind every question that asks which assignments obey a rule that a candidate can break on its own, such as colouring a graph, placing queens on a board, or filling a grid so that no line repeats a value.

## When to use it

Use it when a candidate can be judged against the neighbours of the position being decided, so a bad choice is refused before it is made. Do not use it when the rule can only be judged once the whole answer exists, because then the check cannot save any work, and do not use it when the answer is a count that a closed form or a table over the positions already answers.

[Editable diagram](diagrams/constraint-checking-and-backtracking.svg)

![Diagram: The pattern](diagrams/constraint-checking-and-backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One decision per step"] --> B["Test the rule before placing"]
 B --> C["A candidate that breaks it is skipped"]
 C --> D["The rule reads the neighbours only"]
 D --> E["Swap the rule, keep the shape"]
```

</details>

## Template implementation

The template is a standalone class. The graph is read once into a table of joins, the walk decides one vertex per call, and the rule is a single method that compares the candidate with the colours of the neighbours. A reader swaps that one method for another rule and keeps the walk, the counters and the copy at the leaf.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Constraint checking with backtracking, standalone: one decision per vertex, a candidate that a neighbour
 * already wears is refused before it is placed, and the assignment is recorded when every vertex holds a
 * colour. The rule here is the colouring rule; a reader swaps the safe method for another rule that reads
 * the neighbours of the vertex being decided.
 */
public final class GraphColourTemplate {
    private GraphColourTemplate() { }

    public static List<int[]> colourings(int vertices, int[][] edges, int colours) {
        boolean[][] joined = new boolean[vertices][vertices];
        for (int[] edge : edges) {
            joined[edge[0]][edge[1]] = true;
            joined[edge[1]][edge[0]] = true;
        }
        List<int[]> out = new ArrayList<>();
        step(joined, colours, new int[vertices], 0, out);
        return out;
    }

    private static void step(boolean[][] joined, int colours, int[] current, int vertex, List<int[]> out) {
        if (vertex == joined.length) {
            out.add(current.clone());
            return;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (!safe(joined, current, vertex, colour)) {
                continue;
            }
            current[vertex] = colour;
            step(joined, colours, current, vertex + 1, out);
            current[vertex] = 0;
        }
    }

    private static boolean safe(boolean[][] joined, int[] current, int vertex, int colour) {
        for (int other = 0; other < current.length; other++) {
            if (joined[vertex][other] && current[other] == colour) {
                return false;
            }
        }
        return true;
    }

    public static int count(int vertices, int[][] edges, int colours) {
        return colourings(vertices, edges, colours).size();
    }

    public static void main(String[] args) {
        System.out.println(count(4, new int[][] {{0, 1}, {1, 2}, {2, 3}, {3, 0}}, 3));
        System.out.println(count(4, new int[][] {{0, 1}, {1, 2}, {0, 2}}, 2));
    }
}
```

## The three mistakes

- Testing the rule after the recursive call instead of before it, which builds every illegal partial answer and only then rejects it.
- Comparing a candidate with every vertex instead of with its neighbours, which costs a pass over the graph at each call and finds nothing extra.
- Clearing the position before the answer is copied at the leaf, which records an answer with a hole in it.

## Where it appears

The pattern is the row's own technique, so the Graph Colouring lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/graph-colour-invariant.md) and [contract](../13-backtracking/explanations/graph-colour-contract.md) pages of that lesson argue the two properties this template depends on, and the [comparison](../13-backtracking/comparisons/graph-colour-forms.md) page shows the same graph read as a filter, as a degree list and as a set of components.
