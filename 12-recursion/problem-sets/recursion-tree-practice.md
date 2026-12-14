# Recursion Tree Analysis Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. Several well known tree problems, such as 104 Maximum Depth of Binary Tree and 100 Same Tree, had been used before this row, so they are not here. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [101 Symmetric Tree](https://leetcode.com/problems/symmetric-tree/) (Easy): is a tree a mirror of itself.
- [222 Count Complete Tree Nodes](https://leetcode.com/problems/count-complete-tree-nodes/) (Medium): count the nodes of a complete tree in less than linear time.
- [761 Special Binary String](https://leetcode.com/problems/special-binary-string/) (Hard): the largest string made by swapping special parts.

Honest edges. Problem 101 is the plain case: the tree of calls has one call for each pair of mirror nodes and each call does a constant amount of work, so the cost is linear in the nodes. Its follow up asks for an iterative solution as well as the recursive one, and only the recursive one is solved here. Its oracle reads the tree by levels with a queue, so it is a different method. Problem 222 is where the tree of calls gives the answer: the method does not visit the nodes, and the claim is that it makes at most 2h + 1 calls that each walk at most 2h nodes, where h is the number of levels, so it is O(log squared n). The tests check the count against the queue count for every size up to 400, and check the steps against 2h times 2h + 1 for 50000, 32767, 32768, 49999, 1, 2 and 3 nodes. Problem 761 fits the lesson least well. The calls follow the nesting of the string and the depth is at most n / 2, and each level sorts parts whose total length is at most n, so the cost is O(n squared log n) at worst. That is a bound from the argument and not a measured time. The module oracle for 761 is a search over every string that can be reached by swaps, so it works only for lengths up to 14, and the limit of 50 is checked by properties: the result is special, has the same length, is not smaller than the input, and does not change when it is solved again. None of the three was submitted to an online judge.

![Diagram: the practice route](../diagrams/recursion-tree-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["101: pairs of nodes, Easy"] --> B
 B["222: spines on each level, Medium"] --> C
 C["761: sorted parts, Hard"] --> D
 D["Depth is small in all three"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 101 Symmetric Tree (Easy)

<details>
<summary>Hint 1</summary>
Which two nodes of the tree 1 / 2 2 / 3 4 4 3 must have the same value? Which two are their children that must match?
</details>

<details>
<summary>Hint 2</summary>
Write a call that takes two nodes and says whether they mirror each other. What do two missing nodes give? What does one missing node give?
</details>

<details>
<summary>Hint 3</summary>
Two missing nodes mirror, and one missing node does not. Otherwise the values must be equal, the left of the first must mirror the right of the second, and the right of the first must mirror the left of the second. Start with the left and the right child of the root.
</details>

### 222 Count Complete Tree Nodes (Medium)

<details>
<summary>Hint 1</summary>
Counting every node is linear, and the statement asks for better. What does the shape of a complete tree tell you?
</details>

<details>
<summary>Hint 2</summary>
How many nodes does a perfect tree of h levels have? How can you tell from the root alone that a tree is perfect?
</details>

<details>
<summary>Hint 3</summary>
Walk down the left edge and down the right edge and count the nodes. If the two counts are equal the tree is perfect, and the count is 2 to the power of that number, minus 1. Otherwise count the root and ask the same question of both children. Only one of the children is not perfect.
</details>

### 761 Special Binary String (Hard)

<details>
<summary>Hint 1</summary>
Read 1 as an opening bracket and 0 as a closing bracket. What does a special string look like?
</details>

<details>
<summary>Hint 2</summary>
Cut the string where the balance returns to 0. What can you say about the inside of each part?
</details>

<details>
<summary>Hint 3</summary>
Each part is a 1, a special string and a 0. Make the inside of each part as large as possible by the same method, put the 1 and the 0 back, sort the parts from the largest to the smallest, and join them.
</details>

## Order

Do 101 first, since the tree of calls is a plain count. Then 222, where the tree of calls is the proof of the cost. Then 761, where the levels are the nesting. The [ledger](../worked-examples/recursion-tree-ledger.md) works small cases by hand, and the three solutions ([101](../solutions/symmetric-tree-101.md), [222](../solutions/count-complete-tree-nodes-222.md), [761](../solutions/special-binary-string-761.md)) embed the byte-for-byte sources that the harness checks.
