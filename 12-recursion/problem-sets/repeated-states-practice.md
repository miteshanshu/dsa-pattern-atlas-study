# Recursion to DP Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. Several well known problems for this technique, such as 70 Climbing Stairs, 322 Coin Change and 139 Word Break, had been used before this row, so they are not here. The saved records carry no Java method templates, so the method names follow the official problem names, and no online verdict is claimed. This row has one problem of each difficulty.

- [1646 Get Maximum in Generated Array](https://leetcode.com/problems/get-maximum-in-generated-array/) (Easy): build an array by a rule that uses earlier values.
- [120 Triangle](https://leetcode.com/problems/triangle/) (Medium): the smallest sum of a path down a triangle.
- [312 Burst Balloons](https://leetcode.com/problems/burst-balloons/) (Hard): the most coins from bursting balloons in the best order.

Honest edges. Problem 1646 fits only weakly. Index i uses the indexes i / 2 and i / 2 + 1, and an index is asked for again, but the plain recursion over all indexes up to 100 makes only 2448 calls, so the table is cheap insurance and not a rescue. Its oracle builds the array in order with a loop, which is a different method. Problem 120 is the clean case: 2 to the power 199 paths share 20100 states. Its oracle tries every path for triangles of up to 12 rows, and the largest sizes are tested with values whose answer is known. The follow up of the official statement asks for O(n) extra space, and this solution uses a table of O(n squared), so the follow up is not solved here. Problem 312 is the case where the choice of the state is the difficulty: the state is an interval, and the balloon that is burst last in it is the one that splits it in two. Its oracle tries every order for up to 7 balloons. For 300 balloons the oracle in the module is a bottom-up table of the same recurrence, so it shares the idea of the solution and checks only the memo and its bookkeeping, while the separate harness uses the every-order oracle for up to 7 balloons. The depth is at most the number of rows in 120, at most the length of the array plus 2 in 312 and at most n in 1646, and all are tested at the official limits on the ordinary stack. None of the three was submitted to an online judge.

![Diagram: the practice route](../diagrams/repeated-states-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1646: an index, weak fit, Easy"] --> B
 B["120: a cell, clean fit, Medium"] --> C
 C["312: an interval, Hard"] --> D
 D["Depth is small in all three"] --> E
 E["Hints below, solutions at the end"]
```

</details>

## Hints

### 1646 Get Maximum in Generated Array (Easy)

<details>
<summary>Hint 1</summary>
Write the array for n = 7 by hand. Which earlier indexes does each new index use?
</details>

<details>
<summary>Hint 2</summary>
Which index is asked for more than once? What should a call do the second time?
</details>

<details>
<summary>Hint 3</summary>
A call for an index below 2 returns the index. For an even index it returns the value at half of it, and for an odd index the sum of the values at half and at half plus one. Keep each value in a table when it is computed, and take the maximum over the indexes 0 to n.
</details>

### 120 Triangle (Medium)

<details>
<summary>Hint 1</summary>
Which cell of the triangle 2 / 3 4 / 6 5 7 / 4 1 8 3 can be reached by two different paths from the top?
</details>

<details>
<summary>Hint 2</summary>
What does the answer for a cell depend on? Which two cells does it use?
</details>

<details>
<summary>Hint 3</summary>
The state is a row and a column. A call returns the value of its cell plus the smaller answer of the two cells below. In the last row it returns just the value. Keep the answer of each cell, and start at the top.
</details>

### 312 Burst Balloons (Hard)

<details>
<summary>Hint 1</summary>
After one balloon is burst, its neighbours change. Why is the first balloon to burst a hard choice?
</details>

<details>
<summary>Hint 2</summary>
Think of the last balloon that is burst in a range instead of the first. What are its neighbours at that moment?
</details>

<details>
<summary>Hint 3</summary>
Put a 1 at each end. The state is an open interval between two positions. For each balloon k inside, burst k last: it gives the left wall times k times the right wall, plus the best of the two smaller intervals. Return the best over k, and 0 for an interval with nothing inside. Keep the answer of each interval.
</details>

## Order

Do 1646 first, since it is the smallest state. Then 120, where the state is a cell. Then 312, where the state is an interval. The [ledger](../worked-examples/repeated-states-ledger.md) works small cases by hand, and the three solutions ([1646](../solutions/get-maximum-in-generated-array-1646.md), [120](../solutions/triangle-120.md), [312](../solutions/burst-balloons-312.md)) embed the byte-for-byte sources that the harness checks.
