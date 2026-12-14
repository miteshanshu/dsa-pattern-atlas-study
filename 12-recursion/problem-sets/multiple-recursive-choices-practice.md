# Multiple Recursive Choices Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [257 Binary Tree Paths](https://leetcode.com/problems/binary-tree-paths/) (Easy): list every root-to-leaf path of a tree.
- [17 Letter Combinations of a Phone Number](https://leetcode.com/problems/letter-combinations-of-a-phone-number/) (Medium): list the letter combinations of a string of digits.
- [282 Expression Add Operators](https://leetcode.com/problems/expression-add-operators/) (Hard): put plus, minus or times between digits so that the value is a target.

Honest edges. Problem 257 fits the lesson only weakly. Each call has at most two choices, the two children, and it is the same idea as the carried path of the earlier tree lesson, so it is here because it was the free and unused Easy problem I found that fits a decision tree at all. Its oracle is a stack of nodes with their path texts. Problem 17 fits well: each call loops over the letters of one key. Its oracle is a queue that adds one digit at a time. Problem 282 fits well and is the hard case: each call chooses the length of the next number and then one of three signs, and it must carry the value so far and the last term, since times binds tighter than plus and minus. The only pruning is the leading zero, so a string of 10 digits makes about 350 thousand calls. Its oracle tries every one of the `4^(n-1)` ways to put nothing, plus, minus or times in each gap and evaluates each expression with a separate method, but it uses the same rule about leading zeros. Depth is small in all three: at most 101 calls waiting for 257, at most 5 for 17 and at most 11 for 282, so no test needs a larger stack. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/multiple-recursive-choices-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["257: two children, Easy"] --> B
 B["17: letters of one key, Medium"] --> C
 C["282: length and sign, Hard"] --> D
 D["Depth is small in all three"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 257 Binary Tree Paths (Easy)

<details>
<summary>Hint 1</summary>
A path ends at a leaf, which is a node with no child. What does a call know about the path above its node?
</details>

<details>
<summary>Hint 2</summary>
What text should a call pass to the call for a child? What should a call for a missing child do?
</details>

<details>
<summary>Hint 3</summary>
A call adds the value of its node to the text it was given. At a leaf it records the text. Otherwise it passes the text with an arrow added to the call for the left child and to the call for the right child. Strings are values, so nothing needs to be taken back.
</details>

### 17 Letter Combinations of a Phone Number (Medium)

<details>
<summary>Hint 1</summary>
How many words are there for the digits 2 and 3? What is the state of a call?
</details>

<details>
<summary>Hint 2</summary>
A call fills the place of one digit. Which choices does it try, and what does it do before the next choice?
</details>

<details>
<summary>Hint 3</summary>
A call for the place of a digit loops over the letters on that key. It adds a letter, calls for the next digit and takes the letter off. A call past the last digit records a copy. An empty string gives an empty list.
</details>

### 282 Expression Add Operators (Hard)

<details>
<summary>Hint 1</summary>
At a position in the digits, what are the choices? Think of the length of the next number and of the sign before it.
</details>

<details>
<summary>Hint 2</summary>
Why is the value so far not enough when the next sign is times? What else must a call know?
</details>

<details>
<summary>Hint 3</summary>
Carry the value so far and the last term. Plus adds the operand and the new last term is the operand. Minus subtracts it and the new last term is its negative. Times takes the last term out of the value and puts in the last term times the operand. Skip a number with a leading zero, and use long.
</details>

## Order

Do 257 first, since it is the walk with a text carried down. Then 17, which is the lesson with the letters of a key. Then 282, where the choices have two parts and a value is carried. The [ledger](../worked-examples/multiple-recursive-choices-ledger.md) works small cases by hand, and the three solutions ([257](../solutions/binary-tree-paths-257.md), [17](../solutions/letter-combinations-of-a-phone-number-17.md), [282](../solutions/expression-add-operators-282.md)) embed the byte-for-byte sources the harness checks.
