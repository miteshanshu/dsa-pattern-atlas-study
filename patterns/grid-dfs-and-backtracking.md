# Grid DFS + Backtracking

[Backtracking](../13-backtracking/README.md) | [Repository root](../README.md)

## What it is

A depth first search over a grid that marks a cell when it enters and clears the mark when it leaves. The mark keeps the path being built honest, and the clear lets the same cell serve the next attempt. The pattern is the one behind every question that asks whether a word can be spelled on a board, how many ways a route runs, or which placements avoid a cell already used.

## When to use it

Use it when the answer is a path, or a count of paths, over a grid whose cells may not repeat. Do not use it when a cell may be visited twice, because then the mark would refuse the answer, and do not use it when a queue can answer the question without the recursion.

[Editable diagram](diagrams/grid-dfs-and-backtracking.mmd) | [SVG](diagrams/grid-dfs-and-backtracking.svg)

![Diagram: The pattern](diagrams/grid-dfs-and-backtracking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A cell holds the next letter"] --> B["Mark it"]
 B --> C["Try four neighbours"]
 C --> D["Recurse on a match"]
 D --> E["Clear the mark"]
 E --> F["Try the next neighbour"]
 F --> G["No neighbour left, return"]
```

</details>

## Template implementation

The template is a standalone class: it holds the moves in the order they are tried, a matrix of marks, and one path being built. The mark goes on before the call and comes off after it, which is the whole pattern.

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Grid depth first search with backtracking, standalone: from every cell that holds the first letter,
 * mark the cell, try the four neighbours that hold the next letter, and clear the mark on the way out.
 * The class counts the paths that spell the word and can list them.
 */
public final class WordGridTemplate {
    private static final char[] MOVES = {'D', 'R', 'U', 'L'};
    private static final int[][] STEPS = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

    public static int countPaths(char[][] board, String word) {
        List<String> out = new ArrayList<>();
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (board[row][column] != word.charAt(0)) continue;
                visited[row][column] = true;
                walk(board, word, row, column, 1, visited, "", out);
                visited[row][column] = false;
            }
        }
        return out.size();
    }

    private static void walk(char[][] board, String word, int row, int column, int index, boolean[][] visited,
            String path, List<String> out) {
        if (index == word.length()) {
            out.add(path);
            return;
        }
        for (int i = 0; i < MOVES.length; i++) {
            int nextRow = row + STEPS[i][0];
            int nextColumn = column + STEPS[i][1];
            if (nextRow < 0 || nextRow >= board.length || nextColumn < 0 || nextColumn >= board[0].length) continue;
            if (visited[nextRow][nextColumn] || board[nextRow][nextColumn] != word.charAt(index)) continue;
            visited[nextRow][nextColumn] = true;
            walk(board, word, nextRow, nextColumn, index + 1, visited, path + MOVES[i], out);
            visited[nextRow][nextColumn] = false;
        }
    }

    public static void main(String[] args) {
        char[][] board = {{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        System.out.println("ABCCED -> " + countPaths(board, "ABCCED"));
    }
}
```

## The three mistakes

- Marking a cell after the call instead of before it lets one path use the same cell twice.
- Forgetting the clear leaves the cells of a dead branch refused by every later attempt.
- Appending to the path without removing the last move leaves the answer longer than the walk, and the recorded paths carry moves that were never taken.

## Where it appears

The pattern is the row's own technique, so the Word Search lesson in [chapter 13](../13-backtracking/README.md) is the worked example. The [invariant](../13-backtracking/explanations/word-search-invariant.md) and [contract](../13-backtracking/explanations/word-search-contract.md) pages of that lesson argue the two properties this template depends on.
