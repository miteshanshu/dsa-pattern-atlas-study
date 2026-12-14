# DFS + Visited Matrix + Undo

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A depth first search over a grid that marks a cell when it enters and clears the mark when it leaves. The mark makes a cell appear at most once in the path being built, and the clear restores the state so the next branch can use the same cell. The pattern is the one behind every question that asks for the paths of a maze, the routes through a board, or the placements that must not repeat a cell.

## When to use it

Use it when the answer is a set of paths, or a number of paths, over a grid whose cells may not repeat. Do not use it when the answer is one path and a queue will do, and do not use it when the cells may repeat, because then the mark would refuse the answer.

[Editable diagram](diagrams/dfs-visited-matrix-and-undo.mmd) | [SVG](diagrams/dfs-visited-matrix-and-undo.svg)

![Diagram: The pattern](diagrams/dfs-visited-matrix-and-undo.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Enter a cell"] --> B["Mark it visited"]
 B --> C["Try each move"]
 C --> D["A legal move recurses"]
 D --> E["Return and clear the mark"]
 E --> F["Try the next move"]
 F --> G["No move left, return"]
```

</details>

## Template implementation

The template is a standalone class: it holds the moves in the order they are tried, a matrix of marks and one path being built. The mark goes on before the call and comes off after it, which is the whole pattern.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Depth first search over a grid with a visited matrix and an undo, standalone: mark a cell when the
 * walk enters it, clear the mark when the walk leaves, and record a path when it reaches the goal.
 */
public final class VisitedMatrixTemplate {
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public static List<String> allPaths(int[][] maze) {
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        visited[0][0] = true;
        walk(maze, 0, 0, new StringBuilder(), visited, out);
        return out;
    }

    private static void walk(int[][] maze, int row, int column, StringBuilder path, boolean[][] visited,
            List<String> out) {
        if (row == maze.length - 1 && column == maze[0].length - 1) {
            out.add(path.toString());
            return;
        }
        for (int index = 0; index < MOVES.length; index++) {
            int nextRow = row + STEPS[index][0];
            int nextColumn = column + STEPS[index][1];
            if (nextRow < 0 || nextRow >= maze.length || nextColumn < 0 || nextColumn >= maze[0].length) continue;
            if (maze[nextRow][nextColumn] != 0 || visited[nextRow][nextColumn]) continue;
            visited[nextRow][nextColumn] = true;
            path.append(MOVES[index]);
            walk(maze, nextRow, nextColumn, path, visited, out);
            path.setLength(path.length() - 1);
            visited[nextRow][nextColumn] = false;
        }
    }

    public static void main(String[] args) {
        int[][] maze = {{0, 0, 0, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}};
        System.out.println("paths -> " + allPaths(maze).size());
    }
}
```

## The three mistakes

- Marking after the call instead of before it lets a cell be entered twice in one path.
- Forgetting the clear leaves every cell of a dead branch marked, so later paths that need those cells are lost.
- Appending to the path without removing the last move leaves the path longer than the walk, and the recorded answers carry moves that were never taken.

## Where it appears

The pattern is the row's own technique, so the Rat in a Maze lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/rat-in-a-maze-invariant.md) and [contract](../13-backtracking/explanations/rat-in-a-maze-contract.md) pages of that lesson argue the two properties this template depends on.
