[Linked List](../README.md) | [Repository root](../../README.md)

# 66 Plus One

## What the problem asks

A large integer is given as an array of digits, most significant first, with no leading zeros. The task is to add one to it and return the resulting digits. The array holds between one and a hundred digits, and every entry is a digit. The official statement is at https://leetcode.com/problems/plus-one/ and the method name plusOne is the official template's.

## Three hints, in order

<details>
<summary>Hint one</summary>

Only the digits at the right end can change. The left part of the number is untouched unless every digit is a nine.

</details>

<details>
<summary>Hint two</summary>

A digit under nine takes the one and stops the walk. A nine cannot take it: the nine becomes a zero and the one moves one place left.

</details>

<details>
<summary>Hint three</summary>

If the walk runs off the left end, every digit was a nine, and the answer is one followed by that many zeros. That is one more digit than the input had.

</details>

## The solution

The walk starts at the last digit and moves left. A digit under nine is increased and returned at once, because nothing to its left changes. A nine becomes a zero and the walk continues. If the walk finishes without returning, the number was all nines, so a new array one longer is made with a one in front and zeros after it.

The method changes the input array in place when it can, which the statement allows, and only allocates when the answer is longer.

![Diagram: The carry walking left through the nines](../diagrams/at-solution-66.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Walk from the last digit"]
 A --> B["Under nine? add one"]
 B --> C["Nine becomes zero"]
 C --> D["All nines: a new lead one"]
```

</details>

## Cost

The walk is one pass over the digits, and it stops at the first digit under nine, so the usual case touches one digit. The worst case is all nines, which touches every digit and then makes a new array. Time is linear in the number of digits and the extra space is one array only when the answer grows.

## What it teaches the row

This is the row's last carry in its smallest form. The answer growing by one digit is the same event as the carry that survives the final column of two chains, and the same rule handles it: while there is a carry, there is another digit to write.
