[Stack](../README.md) | [Repository root](../../README.md)

# Practice for balanced parentheses

## What the row already holds

The row's own problem is the matching pass, so no practice slot goes to a plain balance check. Both picks below need the same stack with a different question asked of it: one scores what the pairs contain, and one has to decide what a wildcard is.

## Pick one: 856 Score of Parentheses, Medium

A balanced string of round brackets, and a score defined by three rules: an empty pair scores one, two strings side by side add, and a pair around a string doubles it. The official examples are an empty pair scoring one, a nested pair scoring two, and two pairs side by side scoring two.

The lesson is that the stack can hold the score of every group that is still open. An opener pushes a zero, and a closer takes the top: if it is zero the group was empty and scores one, and if it is not, the group scores twice what it held. The score is then added to the group underneath, which is the top after the pop.

That is the matching pass with a number attached to each opener, and it is why the row keeps indices or values rather than characters.

The official statement is at https://leetcode.com/problems/score-of-parentheses/ and the method name scoreOfParentheses follows the official template.

## Pick two: 678 Valid Parenthesis String, Medium

A string of round brackets and stars, where a star may be an opener, a closer or nothing at all, and the question is whether some choice makes the string balanced. The official examples are a plain pair, a star in the middle of a pair, a star that has to be a closer, and a single opener that cannot be closed.

The lesson is two stacks: one holds the indices of the openers and one holds the indices of the stars. A closer takes the most recent opener if there is one and only then a star. At the end every opener left has to be closable by a star that comes after it, which is why the indices are needed and not just the counts.

That is the matching rule with a second kind of opener that can appear anywhere, and it is the first place in the chapter where one stack is not enough.

The official statement is at https://leetcode.com/problems/valid-parenthesis-string/ and the method name checkValidString follows the official template.

![Diagram: Two problems that match openers with closers](../diagrams/sm-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["856 scores the groups"]
 A --> B["678 spends stars on openers"]
 B --> C["Both match openers with closers"]
```

</details>

## How the two fit the row

Neither asks whether a string balances, and both are decided by which opener a closer is matched with. 856 attaches a score to each open group and combines them when the group closes. 678 decides whether a star is spent on a closer or kept for an opener later.

That is the chapter's shape again: the stack does not change, the rule about when to pop does.

## What to do

1. Write 856 with a stack of group scores and check the four official examples by hand before running anything.
2. Write 678 with two stacks of indices and check the four official examples, then explain why the star indices have to be compared with the opener indices at the end.
3. Change 856 to use a single counter and say why the score needs the stack and the balance does not.
4. Change 678 to count only the stars and the openers, and find an input where the counts are right and the answer is wrong.
