# Base Case + Recursive Call Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in this repository before this row. The saved records carry no Java method templates, so the method names are our own, and no online verdict is claimed.

- [1837 Sum of Digits in Base K](https://leetcode.com/problems/sum-of-digits-in-base-k/) (Easy): peel the last base-k digit and recurse on the rest.
- [38 Count and Say](https://leetcode.com/problems/count-and-say/) (Medium): row n is the run-length encoding of row n - 1.
- [1545 Find Kth Bit in Nth Binary String](https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/) (Medium): the bit at position k comes from the same question on the previous string, mirrored and flipped.

Honest edges. No Hard problem is selected, so the set goes from Easy to Medium. Recursion problems that are rated Hard usually need branching or memoization, which later rows of this chapter cover, so I left them for those rows. Problem 1837 is also a base-conversion problem, and a loop is just as short. Problem 38 has an official follow-up that asks for an iterative solution, and the recursive version here is the direct form of the definition. The standalone solutions do not call the module class, so the class methods are exercised by the module tests rather than by the natives.

![Diagram: the practice set](../diagrams/basic-recursion-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1837: one digit, then the rest"] --> B
 B["38: one row from the row before"] --> C
 C["1545: same question, smaller string"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 1837 Sum of Digits in Base K (Easy)

<details>
<summary>Hint 1</summary>
What is the last digit of n in base k, and what is left when you remove it?
</details>

<details>
<summary>Hint 2</summary>
The last digit is n % k and the rest is n / k. What is the sum of the digits of 0?
</details>

<details>
<summary>Hint 3</summary>
Return n % k plus the answer for n / k, with 0 for n equal to 0.
</details>

### 38 Count and Say (Medium)

<details>
<summary>Hint 1</summary>
The definition is already recursive. What is the answer for n equal to 1?
</details>

<details>
<summary>Hint 2</summary>
Get the previous row from a recursive call, then walk it and group equal neighbours.
</details>

<details>
<summary>Hint 3</summary>
For each group, append the length and then the character.
</details>

### 1545 Find Kth Bit in Nth Binary String (Medium)

<details>
<summary>Hint 1</summary>
The length of the string is 2^n - 1. Where is the middle bit, and what is it?
</details>

<details>
<summary>Hint 2</summary>
If k is before the middle, the answer is in S(n - 1) at the same position.
</details>

<details>
<summary>Hint 3</summary>
If k is after the middle, mirror it to length - k + 1 in S(n - 1) and flip the bit.
</details>

## Order

Do 1837 first to see a base case and a smaller input with a plain return value. Then 38 to see a recursive call whose result is then processed, and then 1545 to see a call that picks one of three cases and flips its result. The [ledger](../worked-examples/basic-recursion-ledger.md) works the three by hand, and the three solutions ([1837](../solutions/sum-digits-base-k-1837.md), [38](../solutions/count-and-say-38.md), [1545](../solutions/kth-bit-1545.md)) embed the byte-for-byte sources each harness checks.
