# Print Order Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are our own, and no online verdict is claimed.

- [168 Excel Sheet Column Title](https://leetcode.com/problems/excel-sheet-column-title/) (Easy): the title of the leading part is built first and one letter is added after it.
- [24 Swap Nodes in Pairs](https://leetcode.com/problems/swap-nodes-in-pairs/) (Medium): the rest of the list is swapped first and the first pair is linked after it.
- [273 Integer to English Words](https://leetcode.com/problems/integer-to-english-words/) (Hard): the words of the largest group are written first, then the call on the remainder.

Honest edges. None of these prints numbers, because the methods return values. The fit is the order of the work, not a print statement. Problem 168 has a simple loop that builds the letters from the right and reverses them, and the page shows the recursion because it is the technique of this row. It is labeled Easy and the fit is weak. Problem 24 has a loop solution that uses constant memory, and the recursion uses up to `51` calls waiting for `100` nodes. Problem 273 is labeled Hard, but its difficulty is the many small cases, such as `0`, the teens, and groups that are zero, and not the recursion, which is short. The labels Easy, Medium and Hard are the official ones. The standalone solutions do not call the module classes, and none of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/print-order-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["168: call on the leading part, then a letter"] --> B
 B["24: link the pair after the rest is swapped"] --> C
 C["273: leading group words, then the rest"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 168 Excel Sheet Column Title (Easy)

<details>
<summary>Hint 1</summary>
Column 27 is AA and column 26 is Z. Why is it awkward to treat the title as an ordinary base 26 number?
</details>

<details>
<summary>Hint 2</summary>
Subtract 1 from the number first. Then the last letter is the remainder after dividing by 26, and the rest of the title is the title of the quotient.
</details>

<details>
<summary>Hint 3</summary>
Call on the quotient first so the leading letters are written first, and add the last letter after the call returns. The call on 0 returns an empty string.
</details>

### 24 Swap Nodes in Pairs (Medium)

<details>
<summary>Hint 1</summary>
What should happen to a list with no node or one node?
</details>

<details>
<summary>Hint 2</summary>
Name the second node. If the rest of the list after the pair were already swapped, where should the first node point, and where should the second one point?
</details>

<details>
<summary>Hint 3</summary>
Call on the list after the second node first, and use what it returns as the next of the first node. Then point the second node at the first and return the second node. Change links only, never values.
</details>

### 273 Integer to English Words (Hard)

<details>
<summary>Hint 1</summary>
Which number needs a special answer on its own, and why does the general rule not give it?
</details>

<details>
<summary>Hint 2</summary>
Numbers below 20 have their own words. Between 20 and 99 combine a tens word with the words of the last digit, and a hundreds number combines a digit word, the word Hundred and the words of the rest.
</details>

<details>
<summary>Hint 3</summary>
For a number from a thousand up, find the largest unit that fits: Billion, Million or Thousand. Write the words of the leading part, then the unit, then call on the remainder. Join pieces with a single space and skip an empty piece, so a zero group adds no space.
</details>

## Order

Do 168 first to see the leading part built before the last letter. Then 24 to see a link made after the call returns, and then 273 to see a leading part written before the call on the remainder. The [ledger](../worked-examples/print-order-ledger.md) works the three by hand, and the three solutions ([168](../solutions/excel-title-168.md), [24](../solutions/swap-pairs-24.md), [273](../solutions/int-words-273.md)) embed the byte-for-byte sources each harness checks.
