# Palindrome Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [1332 Remove Palindromic Subsequences](https://leetcode.com/problems/remove-palindromic-subsequences/) (Easy): a text of only a and b is removed in one step if it is a palindrome and in two otherwise.
- [1328 Break a Palindrome](https://leetcode.com/problems/break-a-palindrome/) (Medium): change one letter of a palindrome so that the result is the smallest text that is not a palindrome.
- [564 Find the Closest Palindrome](https://leetcode.com/problems/find-the-closest-palindrome/) (Hard): the closest palindrome to a number given as a text, other than the number.

Honest edges. Only 1332 uses the comparison of the two ends as its test, and a loop would be as short. Problem 1328 uses the idea that the second half mirrors the first, and its recursion is a plain scan of the first half with one index, so it fits weakly. Problem 564 fits weakly too: the recursion only writes the mirror of the left half onto the right half, and the hard part is choosing among five candidates. I did not find an unused Hard problem that fits the technique more closely. The standalone solutions do not call the module class. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/palindrome-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1332: is the whole text a palindrome"] --> B
 B["1328: read the first half only"] --> C
 C["564: mirror the left half to the right"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 1332 Remove Palindromic Subsequences (Easy)

<details>
<summary>Hint 1</summary>
A subsequence does not have to be contiguous. What subsequence of a text with only a and b is always a palindrome?
</details>

<details>
<summary>Hint 2</summary>
All the a letters form a palindrome, and so do all the b letters. How many removals does that always allow?
</details>

<details>
<summary>Hint 3</summary>
The answer is never more than 2. It is 1 exactly when the whole text is a palindrome, so compare the two ends and call on the middle.
</details>

### 1328 Break a Palindrome (Medium)

<details>
<summary>Hint 1</summary>
To get the smallest text, which position should change, an early one or a late one?
</details>

<details>
<summary>Hint 2</summary>
Change the first item that is not a to an a. Why must that item be in the first half?
</details>

<details>
<summary>Hint 3</summary>
If every item of the first half is a, no change to a smaller letter is possible there. Change the last item to b. What happens for a text of one item?
</details>

### 564 Find the Closest Palindrome (Hard)

<details>
<summary>Hint 1</summary>
A palindrome is decided by its left half. How many palindromes of the same length are close to the number?
</details>

<details>
<summary>Hint 2</summary>
Try the left half as it is, one less and one more, and write each onto the right half as a mirror. Which two shorter and longer numbers can still be the closest?
</details>

<details>
<summary>Hint 3</summary>
Add the all-nines number one digit shorter and the number one followed by zeros and a one that is one digit longer. Drop the number itself, and on a tie take the smaller.
</details>

## Order

Do 1332 first to see the comparison of the two ends as a test. Then 1328 to see why the first half is enough, and then 564 to see a mirror written from a half. The [ledger](../worked-examples/palindrome-ledger.md) works small cases by hand, and the three solutions ([1332](../solutions/remove-palindromic-subsequences-1332.md), [1328](../solutions/break-palindrome-1328.md), [564](../solutions/closest-palindrome-564.md)) embed the byte-for-byte sources the harness checks.
