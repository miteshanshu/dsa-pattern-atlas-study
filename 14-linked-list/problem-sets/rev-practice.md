[Linked List](../README.md) | [Repository root](../../README.md)

# The practice route

## Three problems, one reversal

The three problems on this page all need the same loop: point a node back at the one before it, with the reference that would be lost saved first. Each one adds a different question around the loop, which is the point of the page.

![Diagram: The practice route](../diagrams/rev-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reverse a chain"]
 A --> B["2074: growing groups"]
 B --> C["2130: reverse the second half"]
 C --> D["2816: reverse, double, reverse back"]
 D --> E["Each checked against an array"]
```

</details>

## Medium: 2074, Reverse Nodes in Even Length Groups

The chain is cut into groups of growing size, one node, then two, then three, and the groups with an even length are reversed. The last group may be shorter than its size. The work is a measure of each group and the row's loop inside it, plus two joins per reversed group.

This fits the row well, and it is the row's segment reversal with the segment chosen by the group rule. The page states its method: the answer is checked against a reference that cuts the same groups and swaps the same pairs, on the three official examples and on four hundred random chains of values between zero and eight.

## Medium: 2130, Maximum Twin Sum of a Linked List

The chain has an even length, and the twin of a node is the node at the same distance from the other end. The answer is the largest sum of a node and its twin. One walk with a slow and a fast reference finds the middle, the row's loop reverses the second half, and one walk over both halves keeps the largest sum.

This fits the row well and it also uses the middle-finding technique of a later lesson, which the page says rather than hides. The second half is reversed back before the call returns, so the chain the caller passed in is the chain it still holds. The page states its method: the answer is checked against an array on the three official examples and on three hundred random even chains, and the chain is checked to be unchanged after every call.

## Medium: 2816, Double a Number Represented as a Linked List

The chain holds the digits of a number, most significant first, and the answer is the chain of digits of twice that number. Reversing the chain makes the carry travel the easy way, the digits are doubled with a carry, the chain is reversed back, and a carry left over becomes a new node at the front.

This fits the row well, and it is the clearest example of a reversal used to reach the other end rather than to answer the order. The page states its method: the answer is checked against an array that doubles from the last digit, on the two official examples, on the single digit zero, on a run of six nines that grows the chain by one node, and on three hundred random numbers.

## What the three do not do

None of them is solved by calling the lesson class. The first picks its own segments, the second finds the middle before it reverses anything, and the third reverses twice and carries between the two reversals. The solutions on the following pages are original and written for this row. No online verdict is claimed for any of them; they are checked against the official examples and against independent references, which each page describes.

## Why there is no Easy problem

Every free Easy problem about reversing a chain is already used by one of the two repositories. Problem 206 and problem 234 are in the Handbook, and problem 24 is in the Atlas. The Medium problems that go with them are taken as well: 92 and 25 are in the Handbook. The three picks above were checked against both repositories' practice records, and the page says plainly that the row starts at Medium rather than stretching a weak fit to claim an Easy.

## How to work through them

Start with 2074 and write the group rule down on paper before any code, because the last group is the case that breaks a first attempt. Then do 2816 and note that the carry is the only thing that has to cross from the last digit to the first. Leave 2130 last, and before reading the solution ask why the second half has to be reversed back.
