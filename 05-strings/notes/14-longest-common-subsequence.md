# Longest Common Subsequence

[Strings](../README.md) | [Repository root](../../README.md)

## Choose the longest sequence that fits both strings

`ace` fits `abcde` without changing order. If both strings may discard units, I no longer have one fixed candidate to verify. I need to choose a candidate that is as long as possible. This is the longest common subsequence problem, or LCS. The answer for `abcde` and `ace` is 3. A longest common substring would be only one unit here because it cannot skip gaps.

The earlier [subsequence check](13-subsequence-checking.md) greedily matches a supplied candidate. That does not solve this optimization problem. At a mismatch I do not know which string should lose its current unit. For `ba` and `ab`, either drop can lead to an optimum, but the two resulting witnesses differ. For `ab` and `ca`, a forward rule that always skips the first string on a mismatch discards a and returns 0, although a is a common subsequence of length 1. I need to compare the remaining choices rather than commit without a proof.

## Prerequisites and contract

Read [string traversal](01-string-traversal.md), [subsequence checking](13-subsequence-checking.md), [nested iteration](../../patterns/nested-enumeration.md) and [complexity](../../02-time-and-space-complexity/README.md). The [prefix-pair DP guide](../../patterns/prefix-pair-dynamic-programming.md) defines the state and proves its transitions from scratch. Later general DP topics remain planned, not assumed prerequisites.

The reusable [LongestCommonSubsequence](../src/main/java/atlas/strings/LongestCommonSubsequence.java) accepts any non-null Java String, including empty strings. It compares UTF-16 code units. It does not fold case, normalize text or preserve whole grapheme clusters. A returned sequence may contain an isolated surrogate if that unit is the common choice. Official practice uses lowercase English, where this distinction does not arise. Nulls throw NullPointerException even when the other input is empty. Inputs are not changed.

`length` returns the optimal int length. `prefixTable` returns a fresh full table. `memoizedLength` is a recursive teaching version, not a stack-safe large-input API. `oneSequence` returns one deterministic optimum, not every optimum and not necessarily the alphabetically smallest. `minimumDeletions` returns long so adding both int lengths cannot overflow.

## Start by enumerating subsequences

For a first string of length m, enumerate its 2^m keep/delete masks. Build each retained sequence and check whether it fits the second string of length n. Every common subsequence is considered, so keeping the greatest length is correct. Straight materialization and checking cost O(2^m (m+n+1)) time and O(m) temporary storage, excluding retained results. Enumerating from the shorter string reduces that exponent. Tests use deletion sets only for small independent oracles, not as the implementation.

A more useful recursive description works on two prefixes. If either is empty, the answer is zero. Matching last units can be kept together. Otherwise, try dropping the last unit from the first prefix or the second prefix. This recursion repeats the same prefix pairs. Its binary branching has O(2^(m+n)) upper-bound time and O(m+n) call-stack space. The bound is deliberately loose, and matching inputs can follow a much smaller recursion tree.

## Store the prefix question once

Define dp[i][j] as the LCS length of `first[0,i)` and `second[0,j)`. Row zero and column zero are zero. If the last units agree, `dp[i][j] = 1 + dp[i-1][j-1]`. Otherwise, `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`. The [transition proof](../../patterns/prefix-pair-dynamic-programming.md) explains why a matching pair may be chosen and why a mismatch cannot use both final units.

![Diagram: Longest Common Subsequence](../diagrams/14-longest-common-subsequence.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abc against ac"] --> B["c matches c; keep it"]
 B --> C["Solve ab against a"]
 C --> D["b differs from a"]
 D --> E["Drop b gives 1; drop a gives 0"]
 E --> F["Take 1 and add kept c"]
 F --> G["LCS ac has length 2"]
```

</details>

[Editable source](../diagrams/14-longest-common-subsequence.mmd).

A prefix length is not a string index. Access unit i-1 only when i is positive. Filling rows and columns from 1 upward computes every dependency before use. The recurrence never adds mismatching units and never reuses a position.

## Full Java table

This exact method is part of the owning class, not a standalone submission.

```java
    public static int[][] prefixTable(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        int[][] dp = new int[first.length() + 1][second.length() + 1];
        for (int i = 1; i <= first.length(); i++) {
            for (int j = 1; j <= second.length(); j++) {
                if (first.charAt(i - 1) == second.charAt(j - 1)) dp[i][j] = 1 + dp[i - 1][j - 1];
                else dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
        return dp;
    }
```

For first `abc` and second `ac`, the complete rows are `[0,0,0]`, `[0,1,1]`, `[0,1,1]`, `[0,1,2]`. At row b, column c, both neighbors have value 1, so the cell stays 1. At the final c/c match, diagonal 1 becomes 2. The [worked trace](../../worked-examples/lcs-prefix-table-trace.md) follows both the table and the reconstructed witness.

## Reduce memory when only length matters

Each cell needs the old value above, the new value to its left and the old diagonal. Store the shorter string along the columns. Save dp[j] before overwriting it and carry it as the next diagonal. The complete [one-row method](../../comparisons/lcs-memo-table-row.md) runs in O(mn) recurrence time and O(min(m,n)) auxiliary memory for nonempty inputs. The wrapper returns immediately for an empty shorter string. No full table is hidden inside length.

Reconstructing a witness needs more information. The shipped witness method deliberately keeps the full table. It fills a char array from the end instead of reversing a Java StringBuilder, which could alter surrogate-pair order. When a mismatch has equal neighbor lengths, it drops from the first prefix. That is a deterministic tie policy, not a lexical guarantee.

## Costs and practical choice

For two nonempty strings, table and one-row variants evaluate mn cells. Full table allocates (m+1)(n+1) ints plus Java row-array overhead, even if few values differ. Its exact initialization cost matters when either dimension is zero. Full table takes O((m+1)(n+1)) time and storage in that general contract. Memoization also initializes the full table, so its allocation and fill are O((m+1)(n+1)); recursion adds O(m+n) stack depth in the worst case. Empty memo inputs return before that allocation. Iteration avoids recursion limits.

The one-row method has O(1) empty-input time after null checks. For nonempty input its O(mn) time includes row initialization. Reconstruction adds at most m+n moves and a char array of optimal length L, after building the table. Its full cost is O((m+1)(n+1)+m+n) time and O((m+1)(n+1)+L) space. Large full tables can run out of memory even though the mathematical recurrence is valid. A linear-space reconstruction algorithm would be a separate implementation, not a property of this one.

## Recognition, boundaries and common errors

Two sequences, order preserved, gaps permitted and a best shared length suggest a prefix-pair DP. A fixed candidate only needs the earlier two-pointer check. A contiguous shared block needs a different mismatch transition. Frequency intersection loses order. Sorting changes the problem. Replacing max with addition counts paths rather than optimizing length and can overcount the same sequence. Never use the overwritten current value as the old diagonal.

Check empty inputs, one equal or unequal unit, all repeated units, reverse order, disjoint alphabets, multiple optima, highly unequal lengths and code-unit boundaries. Length is at most min(m,n), so int is sufficient for LCS itself. Sum-of-length reductions need a wider intermediate outside official small bounds.

## Practice and related concepts

[Practice with separate solutions](../../problem-sets/longest-common-subsequence-practice.md) contains verified Medium 1143 and Medium 583. Easy and Hard are not filled with unrelated questions. The deletion-only reduction practices why retained characters must form a common subsequence. It is not the later edit-distance problem, which allows other operations.

## Revision and interview checks

State means two prefix lengths, not the next units. Empty prefixes give zero. A match takes the diagonal plus one. A mismatch chooses one drop. A row-saving implementation preserves the old diagonal. One full-table witness follows an optimal path and needs a tie rule.

Why is it safe to take matching final units? Why can mismatching final units not both survive? Which old value must be saved before overwriting dp[j]? Can two different witnesses have the same length? Why does sorting invalidate the problem? Explain each answer from the state rather than memorizing the recurrence.
