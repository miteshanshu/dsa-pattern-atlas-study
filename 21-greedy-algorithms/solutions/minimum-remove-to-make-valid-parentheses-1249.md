# 1249. Minimum Remove to Make Valid Parentheses

## The statement

Given a string of brackets and lowercase letters, remove the fewest brackets so that the brackets left balance, and return any valid result.

## Hints

1. A closing bracket with nothing open in front of it can never be kept.
2. An opening bracket that nothing closes can never be kept either.
3. Mark those two kinds in two passes, then keep everything unmarked.

## The solution

```java
    /** Any valid string with the fewest brackets removed. */
    public static String minRemoveToMakeValid(String s) {
        boolean[] drop = new boolean[s.length()];
        int open = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open++;
            } else if (c == ')') {
                if (open == 0) {
                    drop[i] = true;
                } else {
                    open--;
                }
            }
        }
        int close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (drop[i]) {
                continue;
            }
            char c = s.charAt(i);
            if (c == ')') {
                close++;
            } else if (c == '(') {
                if (close == 0) {
                    drop[i] = true;
                } else {
                    close--;
                }
            }
        }
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (!drop[i]) {
                kept.append(s.charAt(i));
            }
        }
        return kept.toString();
    }
```

## What it costs

Two passes over the string and one array of flags, so the time is linear and the extra space is the length of the string. The letters are never inspected for balance, only copied.

## On the official examples

- `lee(t(c)o)de)` gives `lee(t(c)o)de`: the last closing bracket is the one marked in the first pass.
- `a)b(c)d` gives `ab(c)d`: the closing bracket after the first letter arrives with nothing open, so it goes.
- `))((` gives the empty string: both closing brackets go in the first pass and both opening brackets go in the second.

The demo prints these three as `q1249 first lee(t(c)o)de removals 1`, `q1249 second ab(c)d removals 1` and `q1249 third  removals 4`.

## Why the count is the minimum

A closing bracket marked in the first pass had no opening bracket to its left that was still free, so it cannot be paired in any answer that keeps every bracket the first pass kept. An opening bracket marked in the second pass had no closing bracket to its right that was still free, for the same reason. Each mark is therefore forced, and the number of marks is the fewest removals.

The statement accepts any valid result, so the checks compare the number of brackets removed with a search over every set of brackets, rather than comparing strings. The search finds three different answers with one removal for the first example, which is why comparing strings would be wrong.

## Where to read next

- [Practice](../problem-sets/vpw-practice.md)
- [The ledger](../worked-examples/vpw-ledger.md)
- [Greedy min-max balance](../../patterns/greedy-min-max-balance.md)
- [Chapter 21](../README.md)

![Diagram: minimum remove to make valid](../diagrams/vpw-solution-1249.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read left to right] --> B[Drop a close with nothing open]
    B --> C[Read right to left]
    C --> D[Drop an open never closed]
    D --> E[Keep every other character]
```

</details>
