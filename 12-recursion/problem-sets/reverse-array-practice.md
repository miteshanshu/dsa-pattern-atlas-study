# Reverse Array Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are our own, and no online verdict is claimed.

- [832 Flipping an Image](https://leetcode.com/problems/flipping-an-image/) (Easy): reverse each row and invert each cell, by swapping the two end cells of a row and calling on the cells between.
- [1190 Reverse Substrings Between Each Pair of Parentheses](https://leetcode.com/problems/reverse-substrings-between-each-pair-of-parentheses/) (Medium): each opening bracket starts a call whose text is reversed before it is added.
- [546 Remove Boxes](https://leetcode.com/problems/remove-boxes/) (Hard): a recursion on the range of boxes left, with a table and a count of equal boxes waiting.

Honest edges. Only 832 is a direct two-pointer reversal. Problem 1190 reverses text, but it has no left and right indices: the recursion follows the brackets, so it fits the idea of reversing with recursion and not the two-pointer shape. Problem 546 keeps a left and a right index as parameters and calls on a shorter range, so it uses two pointers, but its main idea is the table over three numbers, and it belongs with the later row on recursion and dynamic programming. I did not find an unused Hard problem that fits the technique more closely. The standalone solutions do not call the module classes. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/reverse-array-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["832: swap the two end cells of a row"] --> B
 B["1190: reverse the text of each bracket pair"] --> C
 C["546: a table over range and waiting boxes"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 832 Flipping an Image (Easy)

<details>
<summary>Hint 1</summary>
Reversing a row and inverting every cell can be done in one pass over the row. What does the cell at the left end become?
</details>

<details>
<summary>Hint 2</summary>
The new left cell is the inverse of the old right cell, and the new right cell is the inverse of the old left cell. Hold the left value before writing.
</details>

<details>
<summary>Hint 3</summary>
Call on the cells between the two ends and stop when the left index passes the right index. With one cell left, both writes land on the same cell, and the result is its inverse.
</details>

### 1190 Reverse Substrings Between Each Pair of Parentheses (Medium)

<details>
<summary>Hint 1</summary>
Which pair of brackets is reversed first, the innermost or the outermost?
</details>

<details>
<summary>Hint 2</summary>
A call reads letters into a buffer. What should it do when it meets an opening bracket, and what should it do when it meets a closing bracket?
</details>

<details>
<summary>Hint 3</summary>
An opening bracket starts a call that returns the text up to its closing bracket. Reverse that text and append it to the buffer. Share the reading position between the calls so each call continues where the last one stopped.
</details>

### 546 Remove Boxes (Hard)

<details>
<summary>Hint 1</summary>
Why is removing the largest run first not always the best order?
</details>

<details>
<summary>Hint 2</summary>
Look at the first box of the range. It can be removed now, or it can wait until a later box of the same color joins it after the boxes between are cleared. What must the state remember about boxes that are already waiting?
</details>

<details>
<summary>Hint 3</summary>
Use the range, and the number of boxes of the first color already waiting on its left. Join the equal neighbors at the start into one run first. Then either remove the run, or pick a later box of the same color, clear the boxes between, and continue from that box with one more waiting. Store each state.
</details>

## Order

Do 832 first to see the two-pointer swap in the simplest form. Then 1190 to see reversal by calls that follow the brackets, and then 546 to see two indices combined with a table. The [ledger](../worked-examples/reverse-array-ledger.md) works the three by hand, and the three solutions ([832](../solutions/flip-image-832.md), [1190](../solutions/reverse-parens-1190.md), [546](../solutions/remove-boxes-546.md)) embed the byte-for-byte sources each harness checks.
