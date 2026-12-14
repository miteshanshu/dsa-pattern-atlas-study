# LCS memoization, table and one row

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Same recurrence, different retained information

Memoization, full tabulation and one-row tabulation solve the same two-prefix length problem. They differ in when a state is computed and how long it stays available. I choose storage from the requested output rather than treating the shortest implementation as automatically best.

![Diagram: LCS memoization, table and one row](../05-strings/diagrams/lcs-memo-table-row.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the needed result"] --> B["Need a sequence: keep full table"]
 B --> C["Backtrack through best neighbors"]
 C --> D["Only length: keep shorter row"]
 D --> E["Save old above before writing"]
 E --> F["Carry it as the next diagonal"]
 F --> G["Learning recursion: memoize pairs"]
 G --> H["Include table and stack costs"]
```

</details>

[Editable source](../05-strings/diagrams/lcs-memo-table-row.mmd).

## Recursive memoization

Top-down calls mirror the proof. A negative sentinel separates unseen states from valid zero answers. The shipped implementation initializes a full table, then recurses only into needed states. This can make the sequence of visited states small, but it does not make the allocated table or its fill small. On nonempty inputs overall initialization remains O((m+1)(n+1)). Stack depth can reach O(m+n). Matching strings often need only one recursive branch per step, but the table is still there.

## Full table

Tabulation processes every prefix pair in row-major order. It avoids call-stack risk and makes dependencies and reconstruction easy to inspect. For `ab` and `ba`, the final neighbors both have value 1. Both are valid length choices. Keeping the table lets the witness method follow a declared tie rule rather than pretending there is only one answer.

A full table uses O((m+1)(n+1)) time and space including zero rows, allocation and initialization. Do not allocate it just to return a length when a shorter-row variant is sufficient. Returning a table is also an ownership contract. Each call returns fresh arrays, so changing one result cannot corrupt another call.

## One row

For each cell, dp[j] still stores the old row's above value, while dp[j-1] already stores the new row's left value. A scalar diagonal stores old row, previous column. Save above before writing. After the write, assign diagonal=above for the next column. Reset diagonal to zero at the start of every row. Updating from right to left with this exact recurrence would no longer give the new left value.

This exact Java method belongs to [LongestCommonSubsequence](../05-strings/src/main/java/atlas/strings/LongestCommonSubsequence.java).

```java
    public static int length(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        String rows = first, columns = second;
        if (columns.length() > rows.length()) {
            rows = second;
            columns = first;
        }
        if (columns.isEmpty()) return 0;
        int[] dp = new int[columns.length() + 1];
        for (int i = 1; i <= rows.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= columns.length(); j++) {
                int above = dp[j];
                if (rows.charAt(i - 1) == columns.charAt(j - 1)) dp[j] = diagonal + 1;
                else dp[j] = Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[columns.length()];
    }
```

For one row against columns `ac`, after processing a the row is `[0,1,1]`. Processing b leaves `[0,1,1]`. On c, column a stays 1. Before the c/c match, diagonal is the saved old 1 from column a. The match becomes 2, not the overwritten current cell plus one.

With `a` against `aa`, a careless left-to-right match using dp[j-1]+1 would return 2 and reuse the same first-string position. Storing the shorter input as columns makes that exact pair use one column, but does not fix the faulty recurrence. The implementation preserves the diagonal in both argument orders and tests repeated units.

## Comparison and limits

For nonempty strings, all bottom-up lengths cost O(mn) time. One row allocates min(m,n)+1 ints and O(1) extra scalars. Empty shorter input returns before allocation, in O(1). Full table keeps all prefix answers and supports the shipped reconstruction; one row does not retain enough history for that same backtracking code. Recomputing rows can recover a witness at extra cost, and divide-and-conquer reconstruction can save memory, but neither is implemented or claimed here.

Memoization is useful for understanding overlapping questions. Full table is useful for debugging and a witness. One row is useful for a large length-only request. None makes quadratic time suitable for arbitrary huge strings. Reconsider constraints and any special structure before allocating.

## Practice and checks

Use [1143](../problem-sets/longest-common-subsequence-practice.md) for the row method and 583 for the deletion reduction. The [prefix-pair guide](../patterns/prefix-pair-dynamic-programming.md) supplies the proof. Check diagonal reset, old-value capture, shorter dimension, empty inputs, fresh returned tables and recursive stack limits. Explain exactly which information each storage choice discards.
