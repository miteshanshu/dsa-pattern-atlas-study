# 32. Longest Valid Parentheses

## The statement

Given a string of opening and closing brackets, return the length of the longest substring whose brackets balance.

## Hints

1. One pass left to right counts openings and closings, and equal counts mark a balanced run.
2. When closings outnumber openings the run cannot be repaired, so both counters restart.
3. That pass misses a run that ends with openings left over, so repeat it from the right with the roles swapped.

## The solution

```java
    /** The length of the longest balanced bracket substring. */
    public static int longestValidParentheses(String s) {
        int best = 0;
        int open = 0;
        int close = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }
            if (open == close) {
                best = Math.max(best, 2 * close);
            } else if (close > open) {
                open = 0;
                close = 0;
            }
        }
        open = 0;
        close = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                open++;
            } else {
                close++;
            }
            if (open == close) {
                best = Math.max(best, 2 * open);
            } else if (open > close) {
                open = 0;
                close = 0;
            }
        }
        return best;
    }
```

## What it costs

Two passes over the string and four counters, so the time is linear and the extra space is constant. A stack reading reaches the same answer with linear space, and a table reading reaches it in quadratic time.

## On the official examples

- `(()` gives 2: the run at the end closes one opening bracket and the first one stays open.
- `)()())` gives 4: the middle four characters balance, and the closing bracket after them ends the run.
- The empty string gives 0.

The demo prints `q32 first 2 brute 2`, `q32 second 4 brute 4` and `q32 third 0 brute 0`.

## Why two passes

The left pass takes a length whenever the two counters are equal, which means the run since the last restart is balanced. It cannot see a run that ends with openings left over, because the counters are never equal there. Reading from the right asks the mirror question, so a run of that kind is measured by the second pass.

The restart is what makes the counting sound. Once closings outnumber openings, no balanced substring can include that point, so any run that starts before it must start after it.

## Where to read next

- [Practice](../problem-sets/vpw-practice.md)
- [The two-pass reading](../explanations/vpw-reachable.md)
- [Greedy min-max balance](../../patterns/greedy-min-max-balance.md)
- [Chapter 21](../README.md)

![Diagram: longest valid parentheses](../diagrams/vpw-solution-32.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read left to right] --> B[Count opens and closes]
    B --> C[Equal counts give a candidate]
    C --> D[Too many closes restarts]
    D --> E[Read again from the right]
    E --> F[The larger answer wins]
```

</details>
