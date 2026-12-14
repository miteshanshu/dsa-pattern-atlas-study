# Keep each matrix judge contract separate

[Lesson](../06-searching-algorithms/notes/13-search-in-2d-matrix.md) | [Practice](../problem-sets/searching-matrix-contract-practice.md) | [Repository](../README.md)

![Diagram: Keep each matrix judge contract separate](diagrams/searching-matrix-74-240-1351.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1351: 4 1 -1 / 2 -1 -3\nBegin bottom left; count 0"] --> B["1,0 is 2\nNonnegative: move right"]
 B --> C["1,1 is -1\nAdd suffix length 2; move up"]
 C --> D["0,1 is 1\nNonnegative: move right"]
 D --> E["0,2 is -1\nAdd suffix length 1; move up"]
 E --> F["No rows remain\nReturn count 3"]
```

</details>

Compile these three files separately. Each has the exact current Java class/method signature from its own official problem. They trust the nonempty rectangular shape and order supplied by that statement. They do not call our generic library or silently add a full preparation scan. No online submission or acceptance is claimed.

## 74 One sorted virtual sequence

Use a half-open interval over all cells. If the midpoint is too small, sorted reading order proves all earlier offsets too small; if too large, all later offsets too large. Equality returns true. Every mismatch shortens the interval. Empty interval means no matching cell. Casting before multiplication avoids int product overflow, even though official dimensions are small.

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int columns = matrix[0].length;
        long low = 0, high = (long) matrix.length * columns;
        while (low < high) {
            long middle = low + (high - low) / 2;
            int value = matrix[(int) (middle / columns)][(int) (middle % columns)];
            if (value == target) return true;
            if (value < target) low = middle + 1;
            else high = middle;
        }
        return false;
    }
}
```

On the official three-by-four matrix, target 3 is found and target 13 is absent. The query uses O(log(mn+1)) time and O(1) auxiliary space. It makes no copy and no mutation. Do not apply it to 240's weaker row/column promise.

## 240 One shrinking corner rectangle

Top right has opposite order directions. Too large removes its active column, too small removes its active row. Equality returns before either move. Each eliminated side contains no possible match under both monotone axes. At most m+n-1 cell comparisons are needed for nonempty input.

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0, column = matrix[0].length - 1;
        while (row < matrix.length && column >= 0) {
            int value = matrix[row][column];
            if (value == target) return true;
            if (value > target) column--;
            else row++;
        }
        return false;
    }
}
```

The official five-by-five examples find 5 and reject 20. This is O(m+n) time and O(1) extra space. A particular duplicate coordinate is not part of the boolean output contract. A very skinny rectangle may favor row/column binary alternatives; that does not invalidate this bound.

## 1351 A decreasing-order boundary with counted row suffixes

At bottom left, a negative value certifies every value to its right is negative. Add that suffix length and move up. A nonnegative value certifies every value above in its column is nonnegative, so move right. The counted row suffixes are disjoint. At exit no candidate cells remain unclassified.

```java
class Solution {
    public int countNegatives(int[][] grid) {
        int row = grid.length - 1, column = 0, count = 0;
        while (row >= 0 && column < grid[0].length) {
            if (grid[row][column] < 0) {
                count += grid[0].length - column;
                row--;
            } else column++;
        }
        return count;
    }
}
```

The official four-by-four grid contributes 8 negative cells;`[[3,2],[1,0]]`contributes 0. Zero is not negative. Every step moves up or right, so time is O(m+n), extra space O(1). The largest possible official count is 10000 and fits int. Our generic count uses long for synthetic dimensions, but the exact judge output is int.

## What was actually checked

Each standalone file was compiled independently with Java 17 and checked against a full-scan oracle. Each passed 60010 cases, including two official examples, 12000 random matrices with five query/count executions each, and boundary sizes/values. Random 74 matrices satisfy strict row boundaries; random 240 matrices satisfy both nondecreasing axes; random 1351 matrices satisfy both non-increasing axes. Cell arrays remain unchanged.

The [generic library](../06-searching-algorithms/src/main/java/atlas/searching/MatrixOrderSearch.java) separately supports borrowed views, checked owned snapshots, empty dimensions, coordinate results and retained traces. Two clean whole-repository builds passed 1199 tests in 128 suites. Those generic tests include maximum int dimensions through a synthetic Matrix and a negative count larger than int, without pretending those are official judge inputs or allocated giant arrays.
