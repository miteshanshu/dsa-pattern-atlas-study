# Solution: Number of Ways to Form a Target String Given a Dictionary (1639)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1639](../diagrams/sum-of-array-solution-1639.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Count each letter in each column"] --> B
 B["State: a target position and a column"] --> C
 C["Option 1: skip the column"] --> D
 D["Option 2: use a letter of the column"] --> E
 E["Store the sum modulo 10^9 + 7"]
```

</details>

## Problem and contract

[Problem 1639](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/) gives a list of words of the same length and a target. Form the target from left to right by choosing for each target letter one letter from some word, from a column to the right of every column already used. Return the number of ways, modulo `10^9 + 7`. Official examples: `["acca","bbbb","caca"]` with target `aba` gives 6, and `["abba","baab"]` with target `bab` gives 4. Official constraints: `1 <= words.length <= 1000`, `1 <= words[i].length <= 1000`, `1 <= target.length <= 1000`, all words have the same length, and all letters are lowercase.

## Approach

Only the count of each letter in each column matters, so the class counts them first. A call for a target position and a column answers the number of ways to form the rest of the target from this column on. If the whole target is formed, there is 1 way. If the columns run out, or too few are left for the rest of the target, there are 0. Otherwise the call adds two cases: skip the column, or use one of its letters for the target letter, which gives the count of that letter times the answer for the next position and the next column. A table keeps every pair of position and column, so each is solved once. The column grows by one in every call, so at most 1000 calls wait.

## Native code

```java
/** Standalone solution: count how often each letter appears in each column of the words, then a call for a target position and a column either skips the column or uses one of its letters for that position, and a table keeps each pair of position and column. */
public final class TargetStringWays {
    private static final long MOD = 1_000_000_007L;

    public int numWays(String[] words, String target) {
        int columns = words[0].length();
        int[][] count = new int[columns][26];
        for (String w : words) for (int c = 0; c < columns; c++) count[c][w.charAt(c) - 'a']++;
        long[][] memo = new long[target.length()][columns];
        for (long[] row : memo) java.util.Arrays.fill(row, -1);
        return (int) ways(count, target, 0, 0, memo);
    }

    private long ways(int[][] count, String target, int at, int column, long[][] memo) {
        if (at == target.length()) return 1;
        if (column == count.length || count.length - column < target.length() - at) return 0;
        if (memo[at][column] >= 0) return memo[at][column];
        long result = ways(count, target, at, column + 1, memo);
        result += (long) count[column][target.charAt(at) - 'a'] * ways(count, target, at + 1, column + 1, memo) % MOD;
        memo[at][column] = result % MOD;
        return memo[at][column];
    }
}
```

## Complexity

Time O(L + T * M) for `L` letters in all the words, a target of `T` letters and `M` columns, which is about 2 million steps at the limits. Space O(T * M) for the table, about 8 MB of longs at the limits, with at most 1000 calls waiting. The recursion has two parameters and a table, so this is a weak fit for the technique and a dynamic programming problem at heart.

## What was tested

The official examples above, 1500 tiny random inputs against an exhaustive search and a table filled by columns, 200 larger random inputs against the table, and the largest input of 1000 words of 1000 letters a, in the module tests, plus 30000 random cases from a separate harness (seed 1045). The table by columns in that harness shares the idea of counting letters in each column with the solution, so it is not independent of that idea, and one case in fifty is also checked by an exhaustive search.

## Mistakes to avoid

- Counting words instead of letters per column. Two words with the same letter in a column give two ways.
- Letting the next letter use the same column. The next column is always one further.
- Forgetting the modulo after the product.
- Using an `int` for the product. The count times the answer overflows an `int`.
