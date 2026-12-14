# LCS prefix table and witness trace

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Fill actual prefix values

Take first=`abc` and second=`ac`. The columns represent empty, a and ac. The initial row is `[0,0,0]`. No common subsequence can exist when the first prefix is empty.

After a, the row is `[0,1,1]`. The a/a match uses diagonal 0+1. The a/c mismatch chooses the best of above 0 and left 1. After ab, the row stays `[0,1,1]`. The b/a and b/c mismatches cannot improve the answer. After abc, the row is `[0,1,2]`. The final c/c match uses the old diagonal 1 and adds one.

| First prefix | Column a | Column ac |
| --- | --- | --- |
| Empty | 0 | 0 |
| a | 1 | 1 |
| ab | 1 | 1 |
| abc | 1 | 2 |

Column zero is 0 in every row and omitted from this narrow table. Values count retained units, not a substring length ending at that cell. This is why a mismatch carries a best neighbor instead of resetting to zero.

## Walk backward through an optimum

![Diagram: LCS prefix table and witness trace](../05-strings/diagrams/lcs-prefix-table-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abc against ac; start at cell 3,2 = 2"] --> B["c equals c; write c at result index 1"]
 B --> C["Move to cell 2,1 = 1"]
 C --> D["b differs from a"]
 D --> E["Above 1 beats left 0; drop b"]
 E --> F["Cell 1,1; a equals a"]
 F --> G["Write a at result index 0"]
 G --> H["Empty prefix reached; result ac"]
```

</details>

[Editable source](../05-strings/diagrams/lcs-prefix-table-trace.mmd).

At i=3,j=2, the last units c and c agree. Put c into result slot 1 and move diagonally to i=2,j=1. Now b and a differ. The above value 1 is greater than left 0, so decrement i only. At i=1,j=1, write a into slot 0. Either prefix becoming empty ends the walk. Filling from the end keeps order without a reverse operation.

This exact method belongs to the [full Java implementation](../05-strings/src/main/java/atlas/strings/LongestCommonSubsequence.java).

```java
    public static String oneSequence(String first, String second) {
        int[][] dp = prefixTable(first, second);
        int i = first.length(), j = second.length(), remaining = dp[i][j];
        char[] sequence = new char[remaining];
        while (i > 0 && j > 0) {
            if (first.charAt(i - 1) == second.charAt(j - 1)) {
                sequence[--remaining] = first.charAt(i - 1);
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                i--; // On a tie, drop from the first prefix.
            } else {
                j--;
            }
        }
        return new String(sequence);
    }
```

## A tie does not mean equal witnesses

For first=`ba`, second=`ab`, the final units differ and both neighboring lengths equal 1. This implementation drops from the first prefix on a tie. It then matches b and returns `b`. The other route would return `a`, which is alphabetically smaller but no longer. The method promises only optimal length and a deterministic choice. Reversing input order can change the witness while preserving length.

Repeated units introduce even more embeddings. A witness string does not identify unique source positions. Counting all backtracking paths would count different embeddings and may count the same resulting string repeatedly. Do not present that as a count of distinct LCS values.

## Contract, cost and verification

`prefixTable` validates both inputs before the walk. Empty inputs produce an empty result. The char array is exactly L units long and each equal-unit step fills one slot. Mismatch steps move up or left while retaining the optimal value. Each iteration decreases i+j, so at most m+n iterations occur. The full table construction costs O((m+1)(n+1)); the witness walk adds O(m+n), with O(L) output storage. The returned String does not expose the working array.

The implementation writes raw code units into their final order. It does not promise whole Unicode code points or normalized text. Tests verify that every witness is a subsequence of both original inputs and has the independently computed optimal length, rather than comparing only one arbitrary expected witness.

Use the [row comparison](../comparisons/lcs-memo-table-row.md) when only length is needed. Use the [practice page](../problem-sets/longest-common-subsequence-practice.md) for deletion-only distance. During revision, explain why the chosen neighbor still represents an optimum and why every matching step fills a different result slot.
