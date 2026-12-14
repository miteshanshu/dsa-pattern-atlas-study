[Stack](../README.md) | [Repository root](../../README.md)

# 856 Score of Parentheses

## What the problem asks

A balanced string of round brackets and a score with three rules: an empty pair scores one, two balanced strings side by side add their scores, and a pair around a balanced string doubles its score. The official statement is at https://leetcode.com/problems/score-of-parentheses/ and the method name is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

The score of a group depends only on what is inside it, and the inside of a group is finished before the group closes.

</details>

<details>
<summary>Hint two</summary>

So the stack can hold the score of every group that is still open, with a zero pushed for a group that has nothing inside it yet.

</details>

<details>
<summary>Hint three</summary>

When a group closes, its score is one if it was empty and twice what it held otherwise, and it is added to the group underneath, which is the top after the pop.

</details>

## The solution

The stack starts with a zero, which is the score of the string outside every group. An opener pushes a zero for the group it opens. A closer pops the group's score, works out what the group is worth, and adds it to the group below.

```java
    public static int scoreOfParentheses(String s) {
        Deque<Integer> open = new ArrayDeque<>();
        open.push(0);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                open.push(0);
            } else {
                int closed = open.pop();
                int score = closed == 0 ? 1 : 2 * closed;
                open.push(open.pop() + score);
            }
        }
        return open.pop();
    }
```

The bottom entry is never popped by a bracket, so the answer is what is left in it when the pass ends. Nothing is ever scanned twice, and the nesting depth is the only thing that decides how much the stack holds.

![Diagram: A stack of group scores](../diagrams/sm-solution-856.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["A stack of group scores"]
 A --> B["An empty pair scores one"]
 B --> C["A closed group doubles"]
 C --> D["The total stays on the bottom"]
```

</details>

## Complexity

One pass over the string, one push and at most one pop per character, so the time is the length of the string. The stack holds one entry per open group, so the space is the deepest nesting.

## Where it goes wrong

- Doubling an empty group, which scores two for a pair that should score one.
- Forgetting to push a zero for a new group, which adds a score to the wrong level.
- Adding the group's score to the bottom instead of to the group underneath, which flattens nested scores.
- Reading the answer from the top after popping the bottom, which throws away the total.
- Treating the string as a sum of pairs, which answers three for a nested pair that scores two.
