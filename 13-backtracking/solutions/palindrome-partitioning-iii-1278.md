[Backtracking](../README.md) | [Repository root](../../README.md)

# LeetCode 1278. Palindrome Partitioning III

Hard. The fewest characters to change so that the text can be split into k pieces and every piece is a palindrome.

## The solution

Two tables answer it. The first holds, for every piece, how many characters have to change to make that piece read both ways, which is the number of mismatched pairs read from the outside. The second holds, for every prefix and every number of pieces, the fewest changes over every place the last piece can start.

The piece table is filled from short pieces to long ones, because the changes of a piece are the changes of the piece inside it plus one if its own two ends differ. The split table is filled from one piece upward, so each entry reads only entries of the row before it.

For the published examples the answers are one for abc with two pieces, zero for aabbc with three pieces, and zero for leetcode with eight pieces.

## What it costs

The piece table is n squared entries and the split table is k times n entries with a loop over the starts, so the work is k times n squared and the memory is n squared plus k times n. The limit is one hundred letters, so the tables are at most ten thousand and ten thousand entries.

## How it relates to the row

This is the row's cut positions with a price on each piece. The row asks which cuts are made of palindromes and lists them; this asks what the cheapest cut of a fixed number of pieces costs, and it never builds a cut. The row's own fewest cuts counter answers the question with no price at all, which is LeetCode 132, and the two questions share the piece table.

![Diagram: Change cost](../diagrams/palindrome-partition-solution-1278.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Price every piece"] --> B["One piece, every prefix"]
 B --> C["Two pieces, every prefix"]
 C --> D["Up to k pieces"]
 D --> E["Answer for the whole text"]
```

</details>

## The accepted source

```java
class Solution {
    public int palindromePartition(String s, int k) {
        int n = s.length();
        int[][] cost = new int[n][n];
        for (int start = n - 1; start >= 0; start--) {
            for (int end = start; end < n; end++) {
                if (start == end) {
                    cost[start][end] = 0;
                } else {
                    cost[start][end] = cost[start + 1][end - 1] + (s.charAt(start) == s.charAt(end) ? 0 : 1);
                }
            }
        }
        int[][] best = new int[k + 1][n + 1];
        for (int[] row : best) {
            java.util.Arrays.fill(row, Integer.MAX_VALUE / 2);
        }
        best[0][0] = 0;
        for (int pieces = 1; pieces <= k; pieces++) {
            for (int end = 1; end <= n; end++) {
                for (int start = 0; start < end; start++) {
                    best[pieces][end] = Math.min(best[pieces][end], best[pieces - 1][start] + cost[start][end - 1]);
                }
            }
        }
        return best[k][n];
    }
}
```
