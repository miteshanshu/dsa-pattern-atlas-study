[Stack](../README.md) | [Repository root](../../README.md)

# 3174. Clear Digits

## What the problem asks

A string of lowercase letters and digits has to lose every digit. The operation removes the first digit and the closest non-digit character to its left, and it is repeated until no digit is left. A digit with no letter to its left cannot be removed, and the input is generated so that every digit can be.

The official contract is at https://leetcode.com/problems/clear-digits/ and the examples are `abc`, which answers `abc` because there is no digit, and `cb34`, which answers the empty string.

## Three hints, in order

- The closest letter to the left of a digit is the most recent letter that survived, which is the top of a stack.
- A letter is pushed when it is read, and a digit pops the top if there is one.
- What is left in the stack, read from the bottom, is the answer.

## The solution

```java
    public static String clearDigits(String s) {
        Deque<Character> kept = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                if (!kept.isEmpty()) {
                    kept.pop();
                }
            } else {
                kept.push(c);
            }
        }
        StringBuilder out = new StringBuilder();
        while (!kept.isEmpty()) {
            out.append(kept.removeLast());
        }
        return out.toString();
    }
```

`push` puts a letter on the top and `pop` removes the most recent one, which is exactly the operation the problem describes. The answer is read with `removeLast` because a stack read from the top gives the letters backwards.

## Complexity

One pass over the string, with a push or a pop per character, so the time is linear. The stack holds at most one character per letter, so the space is linear.

## Where it goes wrong

- Reading the stack from the top when building the answer, which reverses the letters.
- Popping without checking, which throws on a digit that arrives with nothing kept.
- Skipping the digit after popping, which leaves it in the answer.
- Treating a digit as a character to keep, which never removes anything.

![Diagram: a digit pops the top of the stack](../diagrams/rs-solution-3174.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the string left to right"]
 A --> B["A letter goes on the stack"]
 B --> C["A digit pops the top"]
 C --> D["What is left is the answer"]
```

</details>
