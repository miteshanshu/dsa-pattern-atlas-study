# Graph Backtracking

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A search over the vertices of a graph that decides one vertex at a time, refuses a colour that a neighbour already holds before placing it, and takes a placement back when every colour of that vertex has failed. The pattern answers the M-colouring question, whether a graph can be coloured with a given number of colours, and it is the shape behind any question that asks whether a partial assignment can be finished while a rule reads only the neighbours of the position being decided.

## When to use it

Use it when the rule for a position can be read from the positions already fixed that are adjacent to it, so a candidate can be refused before it is placed. Do not use it when the answer is a count that a table over the positions already gives, and do not use it when the graph has a structure that a greedy order or a scan answers outright, because the search is exponential in the worst case and a no is the expensive answer.

[Editable diagram](diagrams/graph-backtracking.svg)

![Diagram: The pattern](diagrams/graph-backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One vertex per call"] --> B["Test the colour on its neighbours"]
 B --> C["Refuse what a neighbour holds"]
 C --> D["Place the rest and recurse"]
 D --> E["Dead end: undo the colour"]
```

</details>

## Template implementation

The template is a standalone class. The graph is read once into a table of joins, the walk decides one vertex per call, the rule is one method that compares the candidate with the colours of the neighbours, and the search stops at the first complete colouring because the question is a yes or a no. A reader swaps that one method for another rule and keeps the walk, the undo and the copy at the leaf.

```java
import java.util.Arrays;

/**
 * Graph colouring by backtracking, standalone: one vertex is decided per call, a colour a neighbour already
 * wears is refused before it is placed, and the search stops at the first complete colouring. A reader
 * swaps the safe method for another rule that reads the neighbours of the vertex being decided.
 */
public final class MColourTemplate {
    private MColourTemplate() { }

    public static int[] firstColouring(int vertices, int[][] edges, int colours) {
        boolean[][] joined = new boolean[vertices][vertices];
        for (int[] edge : edges) {
            joined[edge[0]][edge[1]] = true;
            joined[edge[1]][edge[0]] = true;
        }
        int[] assignment = new int[vertices];
        return step(joined, colours, assignment, 0) ? assignment : null;
    }

    private static boolean step(boolean[][] joined, int colours, int[] assignment, int vertex) {
        if (vertex == assignment.length) {
            return true;
        }
        for (int colour = 1; colour <= colours; colour++) {
            if (safe(joined, assignment, vertex, colour)) {
                assignment[vertex] = colour;
                if (step(joined, colours, assignment, vertex + 1)) {
                    return true;
                }
                assignment[vertex] = 0;
            }
        }
        return false;
    }

    private static boolean safe(boolean[][] joined, int[] assignment, int vertex, int colour) {
        for (int other = 0; other < assignment.length; other++) {
            if (joined[vertex][other] && assignment[other] == colour) {
                return false;
            }
        }
        return true;
    }

    public static boolean proper(int[] assignment, int[][] edges) {
        if (assignment == null) {
            return false;
        }
        for (int[] edge : edges) {
            if (assignment[edge[0]] == assignment[edge[1]]) {
                return false;
            }
        }
        return true;
    }

    public static String show(int[] assignment) {
        return assignment == null ? "none" : Arrays.toString(assignment);
    }
}
```

## The three mistakes

- Testing the rule after the recursive call instead of before it, which builds every illegal partial colouring and only then rejects it.
- Comparing a candidate with every vertex instead of with its neighbours, which costs a pass over the graph at each call and finds nothing extra.
- Forgetting the undo on the way out of a failed branch, which leaves the vertex holding a colour for its next candidate and makes the search read a state that never existed.

## Where it appears

The pattern is the row's own technique, so the [M-Colouring lesson](../13-backtracking/notes/17-m-colouring-problem.md) in chapter 13 is the worked example. The [invariant](../13-backtracking/explanations/graph-backtracking-invariant.md) and [contract](../13-backtracking/explanations/graph-backtracking-contract.md) pages of that lesson argue the two properties this template depends on, the [comparison](../13-backtracking/comparisons/graph-backtracking-forms.md) page puts the walk beside the filter, the scan and the greedy bound, and the [ledger](../13-backtracking/worked-examples/graph-backtracking-ledger.md) walks a ring of four vertices one call at a time.
