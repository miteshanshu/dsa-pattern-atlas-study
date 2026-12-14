# LCS practice and original Java solutions

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Verified practice

Official statements, difficulties, constraints, examples and Java signatures were checked on 24 November 2026. The retained native responses are research evidence. Explanations and implementations here are original. Local Java 17 tests are not an online acceptance claim and not a claim about personal solve history.

Both selected problems are Medium. There is no Easy or Hard filler in this row.

## Medium 1143, Longest Common Subsequence

[Official problem](https://leetcode.com/problems/longest-common-subsequence/). Inputs are lowercase English strings with lengths 1 through 1000. Return the longest common-subsequence length. The library also supports empty and arbitrary UTF-16 inputs, but those are named extensions rather than official requirements.

<details><summary>Hint 1, choose the question</summary>

Ask about two prefix lengths. One index is insufficient because either input may skip units.

</details>
<details><summary>Hint 2, split the final pair</summary>

Equal final units can be retained together. Unequal final units require dropping at least one final position.

</details>
<details><summary>Hint 3, preserve the dependency</summary>

Tabulate the maximum of above and left on a mismatch. A match needs the previous row's previous-column value. A one-row implementation must save that diagonal before overwriting.

</details>

### Separate solution

The [prefix-pair proof](../patterns/prefix-pair-dynamic-programming.md) establishes the recurrence. The [row method](../comparisons/lcs-memo-table-row.md) keeps its exact dependencies in one shorter row. The ordinary [1143 Solution.java](../05-strings/judge/longest-common-subsequence/Solution.java) is self-contained and uses the required public method. It needs no atlas package, helper file or test framework. For positive official lengths, time is O(mn) and auxiliary space is O(min(m,n)).

Official examples are `abcde`,`ace` giving 3, `abc`,`abc` giving 3, and `abc`,`def` giving 0. The disjoint case shows why a valid zero result cannot mean an unseen memo state. The matching case does not justify greedy choices for arbitrary mismatches.

```java
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        if (text2.length() > text1.length()) {
            String swap = text1; text1 = text2; text2 = swap;
        }
        int[] dp = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= text2.length(); j++) {
                int above = dp[j];
                dp[j] = text1.charAt(i - 1) == text2.charAt(j - 1)
                    ? diagonal + 1 : Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[text2.length()];
    }
}
```

## Medium 583, Delete Operation for Two Strings

[Official problem](https://leetcode.com/problems/delete-operation-for-two-strings/). Both inputs contain lowercase English letters and have lengths 1 through 500. One step deletes one character from either word. No replacement or insertion is allowed. Return the minimum steps needed to make both equal.

<details><summary>Hint 1, inspect what remains</summary>

Deleting positions preserves order. Whatever remains must be a common subsequence.

</details>
<details><summary>Hint 2, express the bill</summary>

If the shared retained length is L, the first word loses m-L units and the second loses n-L.

</details>
<details><summary>Hint 3, choose L</summary>

The total m+n-2 L is minimized by maximizing L. Use the LCS length, not a frequency intersection or a longest common substring.

</details>

### Separate solution and proof

Any valid deletion sequence ends with one common subsequence of length L, so its cost is m+n-2 L. Since L cannot exceed the LCS length, no cheaper cost than m+n-2 LCS is possible. Keeping an actual LCS and deleting everything else reaches exactly that bound. The lower bound and construction agree.

![Diagram: LCS practice and original Java solutions](../05-strings/diagrams/lcs-practice-deletions.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Make sea and eat equal using deletion only"] --> B["Final retained result is common to both"]
 B --> C["Keep longest possible common sequence ea"]
 C --> D["Keep 2 from each input"]
 D --> E["Delete s from sea and t from eat"]
 E --> F["3 plus 3 minus twice 2 equals 2 deletions"]
```

</details>

[Editable source](../05-strings/diagrams/lcs-practice-deletions.mmd).

For `sea`,`eat`, keep ea and delete s and t, giving 2. For `leetcode`,`etco`, keep etco, delete four units from the first word and none from the second, giving 4. For `a`,`b`, deletion-only cost is 2. A replacement would cost 1 in a different edit-distance problem, so that other recurrence must not be substituted here.

The self-contained [583 Solution.java](../05-strings/judge/delete-operation-for-two-strings/Solution.java) uses a private LCS helper and exposes only minDistance as required. Under official bounds m+n is at most 1000, so its int arithmetic is safe. The reusable library widens before adding lengths and returns long. Both use O(mn) time and O(min(m,n)) auxiliary row memory for nonempty inputs.

```java
class Solution {
    public int minDistance(String word1, String word2) {
        return word1.length() + word2.length() - 2 * longestCommonSubsequence(word1, word2);
    }

    private int longestCommonSubsequence(String text1, String text2) {
        if (text2.length() > text1.length()) {
            String swap = text1; text1 = text2; text2 = swap;
        }
        int[] dp = new int[text2.length() + 1];
        for (int i = 1; i <= text1.length(); i++) {
            int diagonal = 0;
            for (int j = 1; j <= text2.length(); j++) {
                int above = dp[j];
                dp[j] = text1.charAt(i - 1) == text2.charAt(j - 1)
                    ? diagonal + 1 : Math.max(above, dp[j - 1]);
                diagonal = above;
            }
        }
        return dp[text2.length()];
    }
}
```

## Local validation and exercises

Run `mvn -pl 05-strings -am test` from the root. [LongestCommonSubsequenceTest](../05-strings/src/test/java/atlas/strings/LongestCommonSubsequenceTest.java) compares all binary pairs through length 6 with independent deletion-mask sets, checks randomized UTF-16 pairs, verifies every witness, tests stale-diagonal bugs, nulls and fresh tables, and runs official-bound iterative cases. Memoized teaching calls remain limited to small inputs because recursion depth is not guaranteed safe.

Run LcsDemo for outputs 3, ace, a and 2 on separate lines. Each ordinary judge source is compiled separately because both intentionally use the class name Solution.

Try explaining why common-character counts fail for `ab`,`ba`, why a table witness can differ after argument reversal, and which memory claim changes when a full sequence is requested. Return to the [main note](../05-strings/notes/14-longest-common-subsequence.md) for the complete contract and [trace](../worked-examples/lcs-prefix-table-trace.md) for reconstruction.
