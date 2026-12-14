# 1047. Remove All Adjacent Duplicates In String

## The statement

Repeatedly remove pairs of adjacent equal characters until no such pair is left, and return the result.

## Hints

1. A character that equals the top of the stack cancels it.
2. Anything else is pushed.
3. One pass is enough, because a cancellation can expose a new pair to the character that follows.

## The solution

```java
    /** The string after every adjacent pair is removed. */
    public static String removeDuplicates(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (stack.length() > 0 && stack.charAt(stack.length() - 1) == c) {
                stack.setLength(stack.length() - 1);
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
```

## What it costs

One pass and a buffer of the surviving characters, so the time is linear and the extra space is the result.

## On the official examples

- abbaca gives ca: the bb cancels, then the aa cancels, and the c stays.
- azxxzy gives ay: the xx cancels and exposes the z to the z before it.

## Why one pass is enough

Every cancellation happens at the top of the stack, so the character that follows sees the state after the cancellation without any rescanning. That is the same reason the digit stack in this row never needs to look back.

![Diagram: cancelling duplicates](../diagrams/rkd-solution-1047.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Read a character] --> B[Equal to the top of the stack]
    B --> C[Cancel the top]
    C --> D[Otherwise push it]
    D --> E[One pass is enough]
```

</details>
