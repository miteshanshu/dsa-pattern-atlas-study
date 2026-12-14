[Linked List](../README.md) | [Repository root](../../README.md)

# Practice: Carrying Digits

## What this set is for

The row's technique is one column at a time with a carry in hand. The two problems here practise the carry on digit lists that are not chains, so the arithmetic is the same and the walking is not. Neither problem walks a linked list, and this page says so plainly rather than pretending otherwise.

Both are free on LeetCode, and neither is used anywhere else in this repository or in the handbook.

![Diagram: Two problems, one carry](../diagrams/at-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["66 adds one to digits"]
 A --> B["67 adds two bit strings"]
 B --> C["Both carry to the left"]
 C --> D["Neither walks a chain"]
```

</details>

## Easy: 66 Plus One

The number is given as an array of digits, most significant first, and the task is to add one to it. The official examples are one two three answering one two four, four three two one answering four three two two, four nines answering one zero zero zero zero, and a single nine answering one zero.

The technique is the row's, turned around: the carry starts as one and walks left through the digits, and a digit under nine absorbs it and stops the walk. Every nine becomes a zero and passes the carry on. When the walk runs off the left end, the carry makes a new leading digit, which is the same "one more node" case as the row's last carry.

Read [the solution](../solutions/plus-one-66.md) after trying it. The problem is at https://leetcode.com/problems/plus-one/

## Medium: 67 Add Binary

Two strings hold two binary numbers, most significant digit first, and the task is their sum as a string. The official examples are one one plus one answering one zero zero, and one zero one zero plus one zero one one answering one zero one zero one.

The carry here is base two rather than base ten, so it is the sum divided by two and the digit written is the sum minus twice the carry. Everything else is the row: read from the right ends, write the digit, keep the carry. The answer is built backwards and reversed once at the end, because a string cannot be grown at the front cheaply.

Read [the solution](../solutions/add-binary-67.md) after trying it. The problem is at https://leetcode.com/problems/add-binary/

## What to notice in both

- The carry is the only state, and it is always small.
- The loop runs while either side has a digit left, or while a carry is in hand.
- The answer can be one digit longer than either input, and that digit is the last carry.
- The digit written is the remainder, and the carry is the quotient.

## Where the row's own problem lives

[Add Two Numbers](../solutions/add-two-numbers-2.md) is the row itself and this chapter already holds it, so no practice slot is spent on it. It is the same carry on two chains, solved there by recursion.
