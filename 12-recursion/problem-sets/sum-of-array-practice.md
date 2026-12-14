# Sum of Array Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [1945 Sum of Digits of String After Convert](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/) (Easy): turn letters into a number, then replace the number by the sum of its digits, `k` times in all.
- [2221 Find Triangular Sum of an Array](https://leetcode.com/problems/find-triangular-sum-of-an-array/) (Medium): replace the array by sums of neighbors modulo 10 until one item is left.
- [1639 Number of Ways to Form a Target String Given a Dictionary](https://leetcode.com/problems/number-of-ways-to-form-a-target-string-given-a-dictionary/) (Hard): count the ways to form a target from the columns of words, with a table over the target position and the column.

Honest edges. Problem 2221 is the clearest fit, because each call reduces an array to one that is one item shorter. Problem 1945 fits too, but its sums are over digits and a loop is as short. Problem 1639 fits weakly: it is a counting problem whose recursion has two parameters, a target position and a column, and a table, so it belongs more to the later recursion to DP row. I did not find an unused Hard problem that fits the technique more closely. The standalone solutions do not call the module class. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/sum-of-array-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1945: sum the digits again, k times"] --> B
 B["2221: shorten the array by one"] --> C
 C["1639: a table over position and column"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 1945 Sum of Digits of String After Convert (Easy)

<details>
<summary>Hint 1</summary>
The converted number can have 200 digits, which is too long for an integer. Do you need the number itself, or only the sum of its digits?
</details>

<details>
<summary>Hint 2</summary>
Each letter gives a number from 1 to 26 with one or two digits. Add those digits letter by letter. That is the first transform.
</details>

<details>
<summary>Hint 3</summary>
The sum is at most 900, so the later transforms are small. Write one call that replaces the number with its digit sum and counts k down, and stop at 0.
</details>

### 2221 Find Triangular Sum of an Array (Medium)

<details>
<summary>Hint 1</summary>
What is the array after one round, and how long is it compared with the array before?
</details>

<details>
<summary>Hint 2</summary>
The new array is one item shorter, and the problem on it is the same problem. When does the process stop?
</details>

<details>
<summary>Hint 3</summary>
Return the item itself when only one is left. Otherwise build the new array from sums of neighbors modulo 10 and call on it. Do not change the input array.
</details>

### 1639 Number of Ways to Form a Target String Given a Dictionary (Hard)

<details>
<summary>Hint 1</summary>
Only the letter counts in each column matter, not which word they come from. Why?
</details>

<details>
<summary>Hint 2</summary>
A state is a position in the target and a column. At a column you can skip it, or use one of its letters if it equals the target letter. How many ways does using it give?
</details>

<details>
<summary>Hint 3</summary>
The number of ways is the count of that letter in the column times the answer for the next position and the next column. Add the skip case, take the sum modulo 10^9 + 7, and keep every state in a table.
</details>

## Order

Do 1945 first to see a number reduced again and again. Then 2221 to see an array reduced by one item per call, and then 1639 to see a reduction with two parameters and a table. The [ledger](../worked-examples/sum-of-array-ledger.md) works small cases by hand, and the three solutions ([1945](../solutions/converted-digit-sum-1945.md), [2221](../solutions/triangular-sum-2221.md), [1639](../solutions/target-string-ways-1639.md)) embed the byte-for-byte sources the harness checks.
