# Tail Recursion Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [1290 Convert Binary Number in a Linked List to Integer](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/) (Easy): read the bits of a list into a number.
- [129 Sum Root to Leaf Numbers](https://leetcode.com/problems/sum-root-to-leaf-numbers/) (Medium): add the numbers that the paths of a tree make.
- [726 Number of Atoms](https://leetcode.com/problems/number-of-atoms/) (Hard): count the atoms of a chemical formula.

Honest edges. Problem 1290 is the clean case. The accumulator is the value of the bits so far, and the recursive call is the last action. Its oracle is the text of the bits read in base 2. Problem 129 fits in part. The accumulator is the number that the digits above a node make, and it is passed down, but a node with two children adds the answers of two calls, so the call is not a tail call. Its oracle is a stack of paths that reads each path as text. Problem 726 fits only in part, and I found no Hard problem that is a true tail recursion among the free ones that neither repository had used, since 233, 273 and 224 had been used before this row. The accumulator is a map that is passed down and filled, each call ends with a call for the next token, and a group in parentheses needs a call whose result is used, so only some calls are tail calls. Its oracle scans the formula from the right with a stack of multipliers, which is a different method, and the harness also expands the groups as text. The depth is small in 1290 and 129, at most 30 and at most 10 by the official limits. In 726 it is up to about the length of the formula, and the test runs 1000 characters on the ordinary stack. None of the three was submitted to an online judge.

![Diagram: the practice route](../diagrams/tail-recursion-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1290: bits, a true tail call, Easy"] --> B
 B["129: digits down, two children, Medium"] --> C
 C["726: a map down, groups, Hard"] --> D
 D["Depth is small in all three"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 1290 Convert Binary Number in a Linked List to Integer (Easy)

<details>
<summary>Hint 1</summary>
What is the value of the bits you have read so far, after the list 1 and after the list 1 0?
</details>

<details>
<summary>Hint 2</summary>
What happens to that value when one more bit is read? What does a call at the end of the list return?
</details>

<details>
<summary>Hint 3</summary>
A call is given a node and the value so far. It doubles the value, adds its bit and calls on the next node. At the end of the list it returns the value it was given. Start with 0.
</details>

### 129 Sum Root to Leaf Numbers (Medium)

<details>
<summary>Hint 1</summary>
What number does the path 4, 9, 5 make, and what number did it make one node earlier?
</details>

<details>
<summary>Hint 2</summary>
What should a call know about the nodes above it, and what does it do at a leaf?
</details>

<details>
<summary>Hint 3</summary>
A call is given a node and the number that the digits above it make. It makes that number ten times larger and adds its digit. At a leaf it returns the number. Otherwise it returns the sum of the answers for its two children, and a missing child gives 0.
</details>

### 726 Number of Atoms (Hard)

<details>
<summary>Hint 1</summary>
What is the answer for Mg(OH)2, and which part is multiplied by 2?
</details>

<details>
<summary>Hint 2</summary>
What does a call need to know to add an atom? What should it do at an opening parenthesis and at a closing one?
</details>

<details>
<summary>Hint 3</summary>
A call scans from a position and adds each atom and its count to the map it was given. At an opening parenthesis it makes a new map, scans the group into it, reads the number after the closing parenthesis and adds the multiplied counts to its own map. It stops at a closing parenthesis or at the end. Then print the names in sorted order, with a count only when it is more than 1.
</details>

## Order

Do 1290 first, since it is the lesson with a list. Then 129, where the accumulator goes down a tree. Then 726, where the accumulator is a map and a group needs its own. The [ledger](../worked-examples/tail-recursion-ledger.md) works small cases by hand, and the three solutions ([1290](../solutions/convert-binary-number-in-a-linked-list-to-integer-1290.md), [129](../solutions/sum-root-to-leaf-numbers-129.md), [726](../solutions/number-of-atoms-726.md)) embed the byte-for-byte sources that the harness checks.
