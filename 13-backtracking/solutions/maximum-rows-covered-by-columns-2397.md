[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 2397. Maximum Rows Covered by Columns

Medium. A matrix of zeros and ones comes with a count of columns to choose. A row is covered when every one in it sits in a chosen column. The answer is the largest number of rows that can be covered by any choice of that many columns.

## The examples

- The matrix zero zero zero, one zero one, zero one one, zero zero one with two columns answers three.
- The matrix one, zero with one column answers two, because the column with a one covers both rows: the first row has its one there, and the second row has no one at all.

## The solution

Hold each row as a mask of the columns where it has a one. Then decide one column at a time, taken or skipped, and count the covered rows when the chosen count is reached. A row is covered by a choice exactly when its mask has no bit outside the chosen columns.

One cut is added. When the columns still available are fewer than the columns still to choose, the branch cannot reach a full choice, so it is dropped.

## What it costs

The matrix has at most twelve columns, so there are at most four thousand and ninety six column choices, and the walk is as deep as the column count, at most twelve. Counting the covered rows at a full choice costs one pass over the rows, at most twelve. A row with no ones is covered by every choice, which is why the second example answers two.

## How it relates to the row

The row teaches a cut on a branch that cannot beat the best answer. This problem has a weaker cut and the page says so: the cut here is about finishing the choice at all, not about the number of covered rows. No cheap number above the covered rows of a partial choice is available, because covering more rows never follows from choosing fewer columns in a simple way. The walk still benefits from deciding columns in index order, which is the row's choice ordering in its plainest form.

![Diagram: Best count](../diagrams/branch-and-bound-solution-2397.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Rows as masks of ones"] --> B["Decide one column"] --> C["Too few columns left: cut"] --> D["Count covered rows"] --> E["Best count"]
```

</details>

## Three hints

<details>
<summary>Hint 1</summary>

A row only cares about the columns where it has a one. Ask what a row looks like once you write it as a set of columns.

</details>

<details>
<summary>Hint 2</summary>

There are at most twelve columns, so every choice of columns can be walked. Ask what you can drop when the columns left are fewer than the ones still to pick.

</details>

<details>
<summary>Hint 3</summary>

A row with no ones is covered by every choice. Count it without looking at the chosen columns at all.

</details>

## The accepted source

The class is kept in the chapter at native/rows-covered-2397/RowsCovered.java, and the judge adapter is judge/maximum-rows-covered-by-columns/Solution.java.

```java
class Solution {
    private int[] masks;
    private int width;
    private int choose;
    private int best;

    public int maximumRows(int[][] matrix, int numSelect) {
        masks = new int[matrix.length];
        width = matrix[0].length;
        choose = numSelect;
        for (int r = 0; r < matrix.length; r++) {
            int mask = 0;
            for (int c = 0; c < width; c++) {
                if (matrix[r][c] == 1) {
                    mask |= 1 << c;
                }
            }
            masks[r] = mask;
        }
        best = 0;
        walk(0, 0, 0);
        return best;
    }

    private void walk(int column, int chosen, int picked) {
        if (picked == choose) {
            int covered = 0;
            for (int mask : masks) {
                if ((mask & ~chosen) == 0) {
                    covered++;
                }
            }
            best = Math.max(best, covered);
            return;
        }
        if (column == width || picked + (width - column) < choose) {
            return;
        }
        walk(column + 1, chosen | (1 << column), picked + 1);
        walk(column + 1, chosen, picked);
    }
}
```
