# Solution: Reverse Substrings Between Each Pair of Parentheses (1190)

[Recursion](../README.md) | [Repository root](../../README.md)

![Diagram: Solution 1190](../diagrams/reverse-array-solution-1190.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A call reads letters into a buffer"] --> B
 B["An opening bracket starts a call"] --> C
 C["A closing bracket ends the call"] --> D
 D["Reverse the returned text"] --> E
 E["Append it and keep reading"]
```

</details>

## Problem and contract

[Problem 1190](https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/) gives a string `s` of lowercase letters and brackets. Reverse the text inside each pair of matching brackets, starting from the innermost, and return a result with no brackets. Official examples: `(abcd)` gives `dcba`, `(u(love)i)` gives `iloveu`, and `(ed(et(oc))el)` gives `leetcode`. Official constraints: `1 <= s.length <= 2000`, `s` has only lowercase letters and brackets, and all brackets are balanced.

## Approach

A call reads from a shared position and builds a buffer. A letter goes into the buffer. An opening bracket starts a call that reads up to the matching closing bracket and returns its text. The caller reverses that text and appends it, so the innermost pair is reversed first and each outer pair reverses the result again. A closing bracket makes the call return its buffer. The position is shared in a one-cell array so every call continues where the one below it stopped. The deepest chain is one call for each nested pair, at most 1000.

## Native code

```java
/** Standalone solution: a call reads letters until it meets a closing bracket, and each opening bracket starts a call whose result is reversed before it is appended, so the innermost pair is reversed first. */
public final class ReverseParentheses {
    public String reverseParentheses(String s) {
        return read(s, new int[] {0});
    }

    private String read(String s, int[] pos) {
        StringBuilder out = new StringBuilder();
        while (pos[0] < s.length()) {
            char c = s.charAt(pos[0]++);
            if (c == '(') out.append(new StringBuilder(read(s, pos)).reverse());
            else if (c == ')') return out.toString();
            else out.append(c);
        }
        return out.toString();
    }
}
```

## Complexity

Time O(n^2) at worst, because each level copies and reverses its text, which is roughly `2000 * 1000` character copies at most. Space O(n) for the buffers and up to 1000 calls waiting.

## What was tested

The official examples above, plain text, an empty pair, 3000 random balanced texts against a stack of strings, and a text of 1000 nested pairs, in the module tests, plus 30000 random cases from a separate harness (seed 1043).

## Mistakes to avoid

- Reversing the outer text first. The innermost pair is reversed first.
- Keeping a separate position in each call. A call would read the same letters again.
- Leaving brackets in the result. The reversed text of a call has none, because the brackets are consumed.
- Using a simple replace. Nested pairs need the order of calls.
