[Queue](../README.md) | [Repository root](../../README.md)

# 1003. Check If Word Is Valid After Substitutions

## What the problem asks

A string of `a`, `b` and `c` is valid when repeated removals of the substring `abc` can empty it. The question is whether a given string is valid.

The official contract is at https://leetcode.com/problems/check-if-word-is-valid-after-substitutions/ and its examples answer true for `aabcbc` and `abcabcababcc`, and false for `abccba`.

## Three hints, in order

- The removals always happen at the join of what has been read and what comes next, so the letters that survived are the only state.
- A stack holds those letters, and a new letter is pushed on top.
- When the top three read `abc`, they come off together, and the letter after that sees the stack as if they had never been read.

## The solution

```java
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            stack.push(s.charAt(i));
            if (stack.size() >= 3 && stack.peek() == 'c') {
                char third = stack.pop();
                char second = stack.pop();
                char first = stack.pop();
                if (first != 'a' || second != 'b' || third != 'c') {
                    stack.push(first);
                    stack.push(second);
                    stack.push(third);
                }
            }
        }
        return stack.isEmpty();
    }
```

Every letter is pushed once. When the top three form `abc` they are removed, and when they do not they are pushed back, so a letter can be popped and pushed at most once more. The check on `c` first means the three pops only happen when they have a chance of matching.

## What it costs

- One pass over the string, with one push per letter.
- Each letter is popped at most once, so the removals add up to at most the length.
- The stack holds at most the length of the string.

## What the tests check

- All three official examples.
- Three hundred random strings of up to twelve letters, each compared against a slow loop that removes `abc` until it cannot.


![Diagram: a stack that removes abc](../diagrams/tq-solution-1003.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push every letter"]
 A --> B["Remove abc when it forms"]
 B --> C["The stack ends empty"]
```

</details>
