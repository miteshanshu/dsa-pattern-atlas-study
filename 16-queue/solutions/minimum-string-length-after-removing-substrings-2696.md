[Queue](../README.md) | [Repository root](../../README.md)

# 2696. Minimum String Length After Removing Substrings

## What the problem asks

A string of uppercase letters can have any occurrence of `AB` or `CD` removed, and the removals can create new occurrences at the join. The question is the smallest length the string can reach.

The official contract is at https://leetcode.com/problems/minimum-string-length-after-removing-substrings/ and its examples answer `2` for `ABFCACDB` and `5` for `ACBBD`.

## Three hints, in order

- Only the letters that survived matter, because a removal can only happen at the join.
- A stack holds the survivors, and the letter on top is the only one a new letter can pair with.
- A pair that is removed never has to be revisited, so each letter is pushed once and popped at most once.

## The solution

```java
    public int minLength(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char letter = s.charAt(i);
            if (!stack.isEmpty() && ((stack.peek() == 'A' && letter == 'B') || (stack.peek() == 'C' && letter == 'D'))) {
                stack.pop();
            } else {
                stack.push(letter);
            }
        }
        return stack.size();
    }
```

The loop asks one question per letter: does it pair with the letter on top? If it does, both disappear and the letter before them becomes the new top. If it does not, the letter is kept. The answer is the stack's size, which is the number of letters that could not be paired.

## What it costs

- One pass over the string.
- Each letter is pushed once and popped at most once, so the total work is linear.
- The stack holds at most the length of the string.

## What the tests check

- Both official examples.
- Three hundred random strings of up to ten letters, each compared against a slow loop that removes the first `AB` or `CD` until neither appears.


![Diagram: a stack that keeps survivors](../diagrams/tq-solution-2696.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Push letters that survive"]
 A --> B["Drop AB or CD at the top"]
 B --> C["The size is the answer"]
```

</details>
