# Divide and Conquer Recursion Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. Several well known problems for this technique, such as 912 Sort an Array, 169 Majority Element and 23 Merge k Sorted Lists, had been used before this row, so they are not here. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [617 Merge Two Binary Trees](https://leetcode.com/problems/merge-two-binary-trees/) (Easy): add two trees node by node.
- [241 Different Ways to Add Parentheses](https://leetcode.com/problems/different-ways-to-add-parentheses/) (Medium): every result of grouping an expression.
- [321 Create Maximum Number](https://leetcode.com/problems/create-maximum-number/) (Hard): the largest number of k digits from two arrays.

Honest edges. Problem 617 is a weak fit for the lesson. It splits into two pairs of children, and the combine is only a new node with a sum, so the three steps are all there but each is trivial. The result reuses the subtrees where only one input has a node, so it shares nodes with the inputs. Its oracle compares the value at every path of the tree, which is a different method. Problem 241 splits at every operator and combines every left answer with every right answer, so the number of answers grows as the Catalan number and the output size is the cost. The solution has no table, so a substring may be solved more than once, which is fine at 20 characters. Its oracle applies the operators in every possible order, which is a different method, for up to 6 operators, and the limit cases are checked by the Catalan count and by equal values. Problem 321 is the hardest fit of the three. The split is on how many digits come from each array, the solve takes the largest subsequence of a given length, and the combine is a merge that compares the whole rest of both sides when the front digits tie. The argument that the greedy merge is right is the known one, and the tests check it against a search over every pair of subsequences and every interleaving for up to 5 digits in each array. For up to 60 digits the oracle is a search over the same splits that picks digits by a plain window scan and merges by comparing the rest, so it shares the idea of the split with the solution and does not share the stack or the merge code. At 500 digits only structured cases with a known answer and the symmetry of swapping the arrays are checked. The worst case of the merge is a long run of equal digits, where each comparison can scan the rest, and that bound is an argument and not a measured time. The depth is at most 2000 in 617, at most 10 in 241, and 321 does not recurse. None of the three was submitted to an online judge.

![Diagram: the practice route](../diagrams/divide-and-conquer-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["617: two trees, Easy, weak fit"] --> B
 B["241: split at each operator, Medium"] --> C
 C["321: split k between two arrays, Hard"] --> D
 D["Depth is small in all three"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 617 Merge Two Binary Trees (Easy)

<details>
<summary>Hint 1</summary>
Write the merged tree for the trees 1 and 1 / 2 by hand. At which positions do both trees have a node?
</details>

<details>
<summary>Hint 2</summary>
Write a call that takes two nodes. What does it return when one of them is missing?
</details>

<details>
<summary>Hint 3</summary>
When one node is missing the other node is the answer. When both exist, make a new node with the sum. Its left child is the merge of the two left children, and its right child is the merge of the two right children.
</details>

### 241 Different Ways to Add Parentheses (Medium)

<details>
<summary>Hint 1</summary>
For 2-1-1 there are two groupings. Which operator is applied last in each?
</details>

<details>
<summary>Hint 2</summary>
If you pick the operator that is applied last, what are the two smaller problems?
</details>

<details>
<summary>Hint 3</summary>
Try every operator as the last one. Solve the text on its left and the text on its right by the same method, and apply the operator to every pair of one left answer and one right answer. A text with no operator is a number.
</details>

### 321 Create Maximum Number (Hard)

<details>
<summary>Hint 1</summary>
Suppose you knew how many digits come from the first array. What two smaller problems would you have?
</details>

<details>
<summary>Hint 2</summary>
For one array, how do you choose the largest subsequence of a given length? Think of removing a smaller digit when a larger one arrives.
</details>

<details>
<summary>Hint 3</summary>
Try every i from the first array and k minus i from the second. Take the largest subsequence of each, merge them, and keep the largest result. When the front digits of the merge tie, compare the whole rest of both sides to decide which array to take from.
</details>

## Order

Do 617 first, since the three steps are the smallest. Then 241, where the split has many choices and the combine takes pairs. Then 321, where the split is on a count and the combine needs a careful comparison. The [ledger](../worked-examples/divide-and-conquer-ledger.md) works small cases by hand, and the three solutions ([617](../solutions/merge-two-binary-trees-617.md), [241](../solutions/different-ways-to-add-parentheses-241.md), [321](../solutions/create-maximum-number-321.md)) embed the byte-for-byte sources that the harness checks.
