# Solution: Count and Say (38)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 38](../diagrams/basic-recursion-solution-38.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Base case: row 1 is the string 1"] --> B
 B["Get the previous row by recursion"] --> C
 C["Walk it, group equal neighbours"] --> D
 D["Write the length, then the digit"]
```

</details>

## Problem and contract

[Problem 38](https://leetcode.com/problems/count-and-say/) defines `countAndSay(1) = "1"` and `countAndSay(n)` as the run-length encoding of `countAndSay(n - 1)`, where run-length encoding replaces each maximal group of equal characters by its length followed by the character. It asks for the n-th element. Official examples: `n = 4` gives `"1211"` and `n = 1` gives `"1"`. Official constraint: `1 <= n <= 30`. The statement has a follow-up that asks for an iterative solution, which this recursive solution does not answer.

## Approach

The recursion is the definition. The base case is `n == 1`, which returns `"1"`. Otherwise get the previous row from `countAndSay(n - 1)`, then walk it with two indexes: `i` marks the start of a group and `j` moves to the end of it. For each group, append `j - i` and the character at `i`, and continue from `j`. The depth is `n`, which is at most 30.

## Native code

```java
/** Standalone solution: the answer for n is the run-length encoding of the answer for n - 1, with "1" as the base case. */
public final class CountAndSay {
    public String countAndSay(int n) {
        if (n == 1) return "1";
        String previous = countAndSay(n - 1);
        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < previous.length()) {
            int j = i;
            while (j < previous.length() && previous.charAt(j) == previous.charAt(i)) j++;
            out.append(j - i).append(previous.charAt(i));
            i = j;
        }
        return out.toString();
    }
}
```

## Complexity

Time is the sum of the lengths of rows 1 to `n - 1`, one pass over each. For `n = 30` that is 14527 characters read, and row 30 itself has 4462 characters. Stack depth is `n`. Space is the longest row plus the stack.

## What was tested

The official examples above, every `n` from 1 to 30 against an iterative version, and the length of row 30, in the module tests, plus 30000 random cases from a separate harness (seed 1039).

## Mistakes to avoid

- Counting a group one too long or too short: `j` ends on the first character that differs, so the length is `j - i`.
- Appending the character before the count: the count comes first.
- Forgetting the last group: the inner loop must stop at the end of the string, and the outer loop continues until `i` reaches the length.
- Calling the recursion inside the loop: the previous row is fetched once, before the walk.
