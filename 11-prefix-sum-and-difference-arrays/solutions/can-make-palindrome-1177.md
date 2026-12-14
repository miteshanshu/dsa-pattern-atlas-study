# Solution: Can Make Palindrome from Substring (1177)

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1177](../diagrams/prefix-count-solution-1177.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One prefix row per letter"] --> B
 B["Range count per letter, two cells"] --> C
 C["Odd letters in the range"] --> D
 D["Half of them against k"]
```

</details>

## Problem and contract

[Problem 1177](https://leetcode.com/problems/can-make-palindrome-from-substring/) gives a string `s` and queries `[left, right, k]`. For each query the substring may be rearranged and then at most `k` of its letters replaced by any lowercase letter, and the answer is whether it can become a palindrome. Official examples: `s = "abcda"` with `[[3, 3, 0], [1, 2, 0], [0, 3, 1], [0, 3, 2], [0, 4, 1]]` gives `[true, false, false, true, true]`, and `s = "lyb"` with `[[0, 1, 0], [2, 2, 1]]` gives `[false, true]`. Official constraints: `1 <= s.length, queries.length <= 10^5`, `0 <= left <= right < s.length`, `0 <= k <= s.length`, `s` consists of lowercase English letters.

## Approach

Rearranging is free, so only letter counts matter, and a multiset is a palindrome exactly when at most one letter is odd. One replacement lowers the odd count by at most two, so `floor(odd / 2)` replacements are needed and enough. The table holds one prefix row per letter, each query asks every row for its range count, counts the odd ones, and compares half of that with `k`. The [proof](../explanations/prefix-count-proof.md) shows why the rule is exact.

## Native code

```java
import java.util.ArrayList;
import java.util.List;

/** Standalone solution: 26 prefix count rows, then odd letters in the range decide the replacements needed. */
public final class CanMakePalindrome {
    public List<Boolean> canMakePaliQueries(String s, int[][] queries) {
        int n = s.length();
        int[][] table = new int[26][n + 1];
        for (int i = 0; i < n; i++) {
            for (int c = 0; c < 26; c++) table[c][i + 1] = table[c][i];
            table[s.charAt(i) - 'a'][i + 1]++;
        }
        List<Boolean> answer = new ArrayList<>(queries.length);
        for (int[] q : queries) {
            int odd = 0;
            for (int c = 0; c < 26; c++) odd += (table[c][q[1] + 1] - table[c][q[0]]) & 1;
            answer.add(odd / 2 <= q[2]);
        }
        return answer;
    }
}
```

## Complexity

O(26 * (n + q)) time and O(26 * n) space, about ten megabytes of `int` at the limit. A rolling parity mask would use less memory, and this solution does not use it.

## What was tested

The official examples above, a full-limit input of `10^5` characters with `10^5` queries, and 1000 random strings of up to eight letters over `a` to `d` with six queries each against a search over every palindrome of the same length, which does not use the odd rule, in the module tests, plus 30000 random cases against the same kind of search from a separate harness.

## Mistakes to avoid

- Comparing the odd count with `k` directly: each replacement fixes two odd letters, so the test is half of the odd count.
- Rounding up: an odd count of `3` needs one replacement, since one odd letter can stay as the middle.
- Reading `table[c][q[1]]`: the range ends at `q[1] + 1` in a prefix with one leading cell.
