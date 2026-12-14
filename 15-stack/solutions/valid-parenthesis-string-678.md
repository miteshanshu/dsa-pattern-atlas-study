[Stack](../README.md) | [Repository root](../../README.md)

# 678 Valid Parenthesis String

## What the problem asks

A string of round brackets and stars. A star may be an opener, a closer or nothing, and the question is whether some choice of the stars makes the string balanced. The official statement is at https://leetcode.com/problems/valid-parenthesis-string/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

A closer takes the most recent opener that is still open, and a star can stand in for a closer, so a closer has two kinds of partner to choose from.

</details>

<details>
<summary>Hint two</summary>

The choice has to prefer a real opener over a star, because a star kept for later can still close an opener that arrives after this closer, and an opener cannot.

</details>

<details>
<summary>Hint three</summary>

So keep the indices of the openers and the indices of the stars in two stacks, and at the end every opener left needs a star that comes after it.

</details>

## The solution

One stack holds the openers and one holds the stars, both by index. A closer spends the most recent opener if there is one, otherwise the most recent star, and otherwise the string is already impossible. At the end, each opener still on the stack has to be matched with a star that comes after it.

```java
    public static boolean checkValidString(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        Deque<Integer> stars = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                open.push(i);
            } else if (c == '*') {
                stars.push(i);
            } else {
                if (!open.isEmpty()) {
                    open.pop();
                } else if (!stars.isEmpty()) {
                    stars.pop();
                } else {
                    return false;
                }
            }
        }
        while (!open.isEmpty()) {
            if (stars.isEmpty() || stars.pop() < open.pop()) {
                return false;
            }
        }
        return true;
    }
```

The comparison at the end is why the indices matter. An opener can only be closed by a star that comes after it, so a star with a smaller index is no use and is popped away with the opener that it cannot save.

![Diagram: Openers and stars both wait](../diagrams/sm-solution-678.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Openers and stars wait"]
 A --> B["A closer spends an opener"]
 B --> C["Then a star"]
 C --> D["Left open must be closable"]
```

</details>

## Complexity

One pass over the string and one pass over what is left, so the time is the length of the string. Each character is pushed at most once and popped at most once, so the space is the length of the string in the worst case.

## Where it goes wrong

- Spending a star as a closer when an opener was available, which leaves that opener with nothing to close it.
- Comparing the counts of openers and stars at the end without comparing their positions, which accepts a star that comes before the opener it is meant to close.
- Treating a star as always a closer, which fails a string whose stars have to be openers.
- Treating a star as always nothing, which fails a string whose stars have to be closers.
- Forgetting that a closer may arrive with both stacks empty, which is the case that has to fail immediately.
