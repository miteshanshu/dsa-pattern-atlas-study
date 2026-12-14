# Edit distance practice

[Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

![Diagram: Derive and test before compressing](../05-strings/diagrams/edit-distance-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Read exact allowed operations] --> B[Check empty-prefix examples]
 B --> C[Define dp i,j in one sentence]
 C --> D[Derive delete insert replace predecessors]
 D --> E[Implement full table first]
 E --> F[Test a to b and ab to ba]
 F --> G[Compress only after proving old/new row invariant]
 G --> H[Submit standalone problem 72 solution]
```

</details>

## Verified problem and scope

[72. Edit Distance](https://leetcode.com/problems/edit-distance/) is Medium. The current official statement permits inserting, deleting or replacing one character. Each input length is `0..500`, with lowercase English letters. `horse` to `ros` is three; `intention` to `execution` is five. Empty strings are valid.

There is no invented Easy or Hard item attached to this exact source row. Start with the small local tests below, then solve this verified Medium problem. The earlier [String Transformation practice](string-transformation-practice.md) includes deletion-only work as a comparison; it does not replace the current source mapping.

## Hints in increasing order

First define the answer for two empty prefixes, then for one empty prefix. A table that starts entirely at zero cannot represent the required insertions and deletions.

Next inspect the final alignment column. A replacement consumes one source and one target character. Deletion consumes only source. Insertion consumes only target. Write these changes in prefix lengths before writing array indices.

Finally consider storage. Once the full table works, identify old above, new left and old diagonal for one cell. Save old above before overwriting it. Do not compress first and then debug an unproven recurrence.

## Original standalone solution

The code below is byte-matched to the separately compiled [judge file](../05-strings/judge/edit-distance/Solution.java). It follows the official valid-input contract and has no library dependency.

```java
class Solution {
    public int minDistance(String word1, String word2) {
        int[] row = new int[word2.length() + 1];
        for (int j = 0; j < row.length; j++) row[j] = j;
        for (int i = 1; i <= word1.length(); i++) {
            int diagonal = row[0];
            row[0] = i;
            for (int j = 1; j <= word2.length(); j++) {
                int above = row[j];
                row[j] = word1.charAt(i - 1) == word2.charAt(j - 1) ? diagonal
                        : 1 + Math.min(diagonal, Math.min(above, row[j - 1]));
                diagonal = above;
            }
        }
        return row[word2.length()];
    }
}
```

## Why it works and what it costs

The array starts as the empty-source answers. Each new source row updates its empty-target boundary, then computes left to right. A saved diagonal and saved above preserve prior-row information, while `row[j-1]` supplies the current row's left cell. This is the same recurrence as the proven full table, so induction over rows and columns gives the final minimum.

This standalone version allocates by target length and does not swap axes. Its space is `O(n+1)`, not `O(min(m,n)+1)`. Time is `O((m+1)(n+1))`. The library version also exploits symmetry to choose the shorter row. Neither method treats a swap as one edit.

## Tests worth doing before submission

Try empty/empty, empty/`abc`, identical strings, `a`/`b`, `ab`/`ba`, `at`/`cat`, and the two official examples. At the maximum size, 500 copies of `a` versus 500 copies of `b` requires 500 replacements. A prefix-only test will not catch every rolling-diagonal bug.

Local validation compares all 961 pairs of binary strings up to length four against shortest paths through actual edited strings. The standalone judge is checked independently on all 3969 pairs up to length five. Those oracles enumerate legal edits, not the same DP recurrence. Seeded random cases compare full table, rolling row and replayed alignment. These checks support the implementation; the recurrence proof explains why it works beyond the enumerated cases.

## Revision questions

Why does `dp[i][0]` equal `i`? Why does insertion use the current row's previous column? Which array values are old and new during a rolling update? Why can the library swap inputs but a weighted directed variant might not? Why is concatenating witness columns safer than reusing original mutable-string indices?
