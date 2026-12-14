# 1081. Smallest Subsequence of Distinct Characters

## The statement

Given a string, return the smallest subsequence that contains every distinct character of it exactly once.

## Hints

1. A character may only be dropped if another copy of it comes later.
2. A larger character before a smaller one is worth dropping, because the smaller one can take its place.
3. Keep each character at most once, so a used table is needed beside the stack.

## The solution

```java
    /** The smallest subsequence holding every distinct character once. */
    public static String smallestSubsequence(String s) {
        int[] last = new int[26];
        for (int i = 0; i < s.length(); i++) {
            last[s.charAt(i) - 'a'] = i;
        }
        boolean[] used = new boolean[26];
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (used[c - 'a']) {
                continue;
            }
            while (stack.length() > 0 && stack.charAt(stack.length() - 1) > c
                    && last[stack.charAt(stack.length() - 1) - 'a'] > i) {
                used[stack.charAt(stack.length() - 1) - 'a'] = false;
                stack.setLength(stack.length() - 1);
            }
            stack.append(c);
            used[c - 'a'] = true;
        }
        return stack.toString();
    }
```

## What it costs

Two passes over the string and two tables of twenty-six entries, so the time is linear and the extra space is constant.

## On the official examples

- bcabc gives abc: the first b and c are dropped because both come again.
- cbacdcbc gives acdb, which holds a, b, c and d once each.

## Why the last occurrence is the condition

Without it the stack would drop a character that never comes back, and the answer would be missing it. The last-occurrence table from the previous row is exactly the test for that, which is why the two rows share a guide.

![Diagram: smallest subsequence](../diagrams/rkd-solution-1081.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Record last occurrences] --> B[Keep a stack and a used table]
    B --> C[Pop while larger and coming again]
    C --> D[Push the character]
    D --> E[The stack is the answer]
```

</details>
