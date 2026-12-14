# 1812 Determine Color of a Chessboard Square

[Backtracking](../README.md) | [Repository root](../../README.md)

## The problem

The input is a square of a chessboard written as a file letter from a to h followed by a rank digit from 1 to 8. The answer is true when that square is white.

![Diagram: Add the file and the rank](../diagrams/n-queens-solution-1812.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the square"] --> B["Turn the letter into a number"]
 B --> C["Turn the digit into a number"]
 C --> D["Add them"]
 D --> E["Odd means white"]
```

</details>

## Approach

The colours alternate along every row and every column, so moving one file to the right or one rank up flips the colour. That makes the colour a matter of parity: a square is white exactly when its file number and its rank number add to an odd number. The method turns the letter into a number from zero to seven, turns the digit into a number from zero to seven, and returns whether the sum is odd.

The same parity appears in the lesson as the indexing of a diagonal. The down-right diagonal is the row plus the column and the down-left diagonal is the row minus the column, and both are constants along a line, which is exactly the alternation this problem asks about in one square.

```java
class Solution {
    public boolean squareIsWhite(String coordinates) {
        int file = coordinates.charAt(0) - 'a';
        int rank = coordinates.charAt(1) - '1';
        return (file + rank) % 2 == 1;
    }
}
```

## Cost

Two subtractions and one parity test, so the work and the memory are constant. The board is fixed at eight by eight, so there is nothing to grow.

## What the tests check

The official cases of a1 and h3, every square of the board against a colour grid written out by hand, and the letters and digits at the edges. A square outside the board is refused rather than answered, and the practice page says the parity is the whole idea.
