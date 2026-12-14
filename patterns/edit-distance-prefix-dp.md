# Edit distance with 2D prefix DP

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Prefix-table dependency order](../05-strings/diagrams/edit-distance-prefix-table.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Initialize dp i,0 = i and dp 0,j = j] --> B[Process rows top to bottom]
 B --> C[Process columns left to right]
 C --> D[Above and diagonal are from prior row]
 D --> E[Left is already in this row]
 E --> F[Write minimum legal final-operation cost]
 F --> G{Last cell?}
 G -->|no| C
 G -->|yes| H[Answer dp m,n]
```

</details>

## Recognise a pair of shrinking prefixes

Use this pattern when a prompt asks for minimum single-character insertions, deletions and replacements between two strings. The exact operation list comes first. The presence of two strings does not itself imply this recurrence. Subsequence, substring and deletion-only questions optimise different choices.

The state `dp[i][j]` covers exactly the first `i` source and `j` target characters. It forgets the path used to build those prefixes because later costs depend only on the unprocessed characters. Empty boundaries require deleting `i` or inserting `j` characters, so zero-initialising the table is not sufficient.

For a mismatch, inspect the final operation. Replacement consumes one character on each side, deletion consumes only source, and insertion consumes only target. The predecessors are diagonal, above and left in this orientation. Each costs one more. A matching pair is a free diagonal move.

## Template context

This exact helper is from the runnable library. Its callers validate lowercase ASCII and lengths at most 500 before calling it. Rows and columns include zero, even for empty strings.

## Template implementation

```java
    private static int[][] table(String a, String b) {
        int[][] dp = new int[a.length() + 1][b.length() + 1];
        for (int i = 0; i <= a.length(); i++) dp[i][0] = i;
        for (int j = 0; j <= b.length(); j++) dp[0][j] = j;
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) dp[i][j] = dp[i - 1][j - 1];
                else dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
        return dp;
    }
```

## Prove the fill order

Before writing `(i,j)`, all earlier rows are correct and all earlier columns in the current row are correct. Each candidate extends a legal optimal predecessor by one allowed final operation. Every optimal alignment has one of these endings, so the minimum includes an optimal choice and introduces no illegal cheaper path. Matching characters use the free diagonal under unit costs. The induction starts on the empty boundaries and ends at `(m,n)`.

For `a` to `b`, the three paid candidates are replacement from zero and insertion/deletion from one. The minimum is one. For `ab` to `ba`, a swap is not legal, so two is correct. These two small checks separate this recurrence from nearby but different problems.

The table has `(m+1)(n+1)` cells. Each interior cell uses constant character comparisons and integer operations. Time and space are both `O((m+1)(n+1))`. [The main lesson](../05-strings/notes/24-edit-distance.md) covers empty cases, bounded recursion, witness reconstruction and the complete contract. Do not call this an arbitrary weighted edit-distance template without replacing both the costs and the proof.
