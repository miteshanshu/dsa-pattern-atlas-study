# Prefix-pair dynamic programming for LCS

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Recognition and scope

Use this pattern when a best result over two sequence prefixes can be expressed through smaller prefix pairs. For LCS, order stays fixed, units may be skipped and every kept pair adds one. Both prefixes are necessary state. Keeping only one index loses which part of the other string is still available.

This guide proves LCS. It is not a universal recurrence for every string problem. Weighted matching, edit costs, contiguity and counting distinct results change what a state stores and how transitions combine. The source row 05.14 maps Dynamic Programming here without silently changing older pattern dependencies.

## Derive the transition

Let D(i,j) mean the optimal common-subsequence length for first[0,i) and second[0,j). If either prefix is empty, no pair can be retained. D is zero there.

When final units differ, a common subsequence cannot retain both final positions. If it used both, they would both be the final retained unit and would have to agree. Every solution therefore drops at least one. Solutions dropping the first final position are bounded by D(i-1,j). Solutions dropping the second are bounded by D(i,j-1). Both smaller solutions are themselves feasible for the larger prefixes, so the maximum is exactly the optimum, not merely an upper bound.

When both final units equal c, appending c to an optimum of the shortened prefixes gives D(i-1,j-1)+1. To see this is optimal, consider an optimal common subsequence. If its last unit is not c, neither final position is used and appending c improves it, a contradiction. If its last unit is c, that last match can move to both final positions without affecting earlier matches. Removing the last match then leaves a solution bounded by D(i-1,j-1). The construction and bound agree. This is why the equal branch needs no max against the two drop branches for this unweighted length objective.

![Diagram: Prefix-pair dynamic programming for LCS](../05-strings/diagrams/lcs-prefix-pair-dp.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["D i,j asks about two prefixes"] --> B["Empty prefix gives zero"]
 B --> C["Otherwise inspect last units"]
 C --> D["Equal: diagonal plus one"]
 D --> E["Unequal: best of above and left"]
 E --> F["Store this prefix answer"]
```

</details>

[Editable source](../05-strings/diagrams/lcs-prefix-pair-dp.mmd).

## Implement the state graph

Plain recursion shrinks i or j on every call, so it terminates. A mismatch can branch twice. Prefix pairs overlap, such as the same D(i-1,j-1) reached through different drop orders. Memoization caches by both i and j. The shipped code allocates an (m+1) by (n+1) int table and fills it with -1. Zero is a real computed result, so it is not a suitable uncomputed marker. Base states return zero before indexing the memo.

The complete [Java source](../05-strings/src/main/java/atlas/strings/LongestCommonSubsequence.java) contains memoizedLength and its private solve helper. Bottom-up prefixTable is the same recurrence in dependency order, not a different objective. The [note](../05-strings/notes/14-longest-common-subsequence.md) embeds its exact compiled method.

These exact methods belong to the owning LongestCommonSubsequence class with its Arrays and Objects imports.

## Template implementation

```java
    public static int memoizedLength(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        if (first.isEmpty() || second.isEmpty()) return 0;
        int[][] memo = new int[first.length() + 1][second.length() + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(first, second, first.length(), second.length(), memo);
    }

    private static int solve(String first, String second, int i, int j, int[][] memo) {
        if (i == 0 || j == 0) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        if (first.charAt(i - 1) == second.charAt(j - 1)) {
            memo[i][j] = 1 + solve(first, second, i - 1, j - 1, memo);
        } else {
            memo[i][j] = Math.max(solve(first, second, i - 1, j, memo),
                                  solve(first, second, i, j - 1, memo));
        }
        return memo[i][j];
    }
```

## Worked state

D(3,2) for `abc` and `ac` sees c/c, so it becomes 1+D(2,1). The b/a mismatch compares D(1,1)=1 with D(2,0)=0. The result is 2. Storing D(1,1) means another path to that pair can reuse its answer. A path that drops both final positions on every mismatch is wrong. For `ab` and `acb`, b matches b, but the earlier a/c mismatch must drop c alone to keep a.

## Costs and failure conditions

There are (m+1)(n+1) possible prefix pairs. A non-base memo state does O(1) local work and at most two child calls. Table initialization already costs O((m+1)(n+1)) time and memory, even when matching strings visit only one diagonal path. Nonempty recursion may need O(m+n) stack space. Java does not promise that this depth fits. Prefer the iterative row method for large length-only inputs.

A single-prefix greedy choice lacks enough information to compare the two futures. A sliding window assumes a contiguous range that LCS does not require. A frequency map ignores order. Different alphabet sizes do not change this recurrence, but code-unit matching is not automatically whole-character matching.

## Variants, practice and revision

The [table-versus-row comparison](../comparisons/lcs-memo-table-row.md) keeps the same states while changing storage. The [witness trace](../worked-examples/lcs-prefix-table-trace.md) retains predecessor information through the table. The [practice page](../problem-sets/longest-common-subsequence-practice.md) reduces deletion-only distance to LCS. A counting variant needs separate treatment for duplicate paths and duplicate sequences.

Before coding, say what i and j mean, which prefixes are empty, why each transition covers all optima and why its smaller states come first. Those four checks catch most incorrect recurrences.
