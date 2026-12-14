package atlas.wordgrid;

import java.util.Arrays;
import java.util.List;

/** Prints the lesson board walked for three words and the official examples of the three problems. */
public final class WordDemo {
    private WordDemo() { }

    static char[][] board() {
        return new char[][] {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
    }

    public static void main(String[] args) {
        for (String word : new String[] {"ABCCED", "SEE", "ABCB"}) {
            WordSearch.Result r = WordSearch.walk(board(), word);
            System.out.println(word + " found=" + r.found() + " paths=" + r.paths() + " calls=" + r.calls()
                    + " depth=" + r.depth() + " work=" + r.work());
        }
        System.out.println("oracle same=" + (WordSearch.countMatches(board(), "ABCCED")
                == WordSearchOracle.countMatches(board(), "ABCCED")));
        for (String line : WordSearch.draw(board())) {
            System.out.println("  " + line);
        }
        System.out.println("661 -> " + Arrays.deepToString(ImageSmoother.imageSmoother(
                new int[][] {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}})));
        System.out.println("417 -> " + PacificAtlantic.pacificAtlantic(
                new int[][] {{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}}));
        System.out.println("1293 -> " + ObstacleElimination.shortestPath(
                new int[][] {{0, 0, 0}, {1, 1, 0}, {0, 0, 0}, {0, 1, 1}, {0, 0, 0}}, 1));
        System.out.println("1293 blocked -> " + ObstacleElimination.shortestPath(
                new int[][] {{0, 1, 1}, {1, 1, 1}, {1, 0, 0}}, 1));
    }
}
