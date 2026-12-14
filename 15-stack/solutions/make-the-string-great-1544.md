[Stack](../README.md) | [Repository root](../../README.md)

# 1544 Make The String Great

## What the problem asks

A string of lower and upper case letters. Two adjacent characters make the string bad when they are the same letter in different cases, and a bad pair is removed, which can bring two new neighbours together. The answer is the string left when nothing more can be removed, and it is promised to be unique. The official statement is at https://leetcode.com/problems/make-the-string-great/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only two neighbours can cancel, and after a cancellation the only new pair is the one the cancellation created, which is the character before the pair and the character after it.

</details>

<details>
<summary>Hint two</summary>

That new pair is the top of a stack of what has survived so far against the character arriving next, so the decision is one comparison with the top.

</details>

<details>
<summary>Hint three</summary>

If the arriving character and the top are the same letter in different cases, pop instead of pushing. Otherwise push, and the stack at the end is the answer.

</details>

## The solution

The builder is the stack. Each arriving character is compared with the last character kept, and the two cancel when their character codes differ by exactly thirty two, which is the distance between a lower case letter and its upper case.

```java
    public static String makeGood(String s) {
        StringBuilder kept = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (kept.length() > 0 && Math.abs(kept.charAt(kept.length() - 1) - c) == 32) {
                kept.deleteCharAt(kept.length() - 1);
            } else {
                kept.append(c);
            }
        }
        return kept.toString();
    }
```

The size check in the condition is the guard this row is about: the first character has nothing above it to compare with, so it is pushed, and every later character has a top unless a cancellation emptied the stack.

![Diagram: Compare with the top, then pop or push](../diagrams/ls-solution-1544.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk the string once"]
 A --> B["Compare with the top"]
 B --> C["Same letter, other case"]
 C --> D["Pop instead of push"]
 D --> E["Join what is left"]
```

</details>

## Complexity

One pass over the string, one comparison per character, and one push or one pop, so the time is the length of the string. The space is the characters still held, which is at most the length of the string.

## Where it goes wrong

- Comparing only with the character before in the original string, which misses the pairs a cancellation creates.
- Comparing letters for equality rather than for the same letter in different cases, which cancels pairs that are fine and keeps pairs that are not.
- Removing the pair and restarting the scan from the beginning, which is quadratic and answers the same string.
- Forgetting the size check before reading the top, which reads a character that was never kept.
- Reversing the builder at the end, which answers the string backwards.
