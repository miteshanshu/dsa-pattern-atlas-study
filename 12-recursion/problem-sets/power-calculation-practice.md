# Power Calculation Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [326 Power of Three](https://leetcode.com/problems/power-of-three/) (Easy): decide whether a number is 3 to some exponent.
- [2550 Count Collisions of Monkeys on a Polygon](https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/) (Medium): count the moves with a collision, which is 2 to the `n` minus 2 modulo a prime.
- [891 Sum of Subsequence Widths](https://leetcode.com/problems/sum-of-subsequence-widths/) (Hard): add the width of every non-empty subsequence modulo a prime.

Honest edges. Problem 2550 is the clearest fit, because the whole answer is one power with an exponent up to a billion. Problem 326 fits weakly: it does not compute a power, it counts the exponent down by dividing, so it is the opposite direction of this lesson. Problem 891 fits weakly too: the real work is sorting and a formula for how many subsequences each item ends, and the power is a helper, so a table of powers would also work. I did not find an unused Hard problem that fits the technique more closely, because the Handbook already uses the others I looked at. The standalone solutions do not call the module classes. The labels Easy, Medium and Hard are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/power-calculation-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["326: divide by 3 down to 1"] --> B
 B["2550: 2 to the n minus 2"] --> C
 C["891: sort, then weigh by powers"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 326 Power of Three (Easy)

<details>
<summary>Hint 1</summary>
What numbers are below 1, and can they be a power of three?
</details>

<details>
<summary>Hint 2</summary>
If a number is a power of three above 1, what is left when you divide it by 3?
</details>

<details>
<summary>Hint 3</summary>
Return true for 1. Return false when the number is not divisible by 3. Otherwise ask the same question about the number divided by 3.
</details>

### 2550 Count Collisions of Monkeys on a Polygon (Medium)

<details>
<summary>Hint 1</summary>
How many moves are there in all, if every monkey has two choices?
</details>

<details>
<summary>Hint 2</summary>
Which moves have no collision at all? Think about what happens where two neighbors turn different ways.
</details>

<details>
<summary>Hint 3</summary>
The answer is the number of all moves minus the two safe moves, modulo 10^9 + 7. The exponent can be a billion, so compute the power by asking for the half exponent once, squaring it, and adding one more factor when the exponent is odd. Add the modulus back before returning if the subtraction goes below 0.
</details>

### 891 Sum of Subsequence Widths (Hard)

<details>
<summary>Hint 1</summary>
Does the order of the items in the array change the set of widths? What happens if you sort it first?
</details>

<details>
<summary>Hint 2</summary>
In the sorted array, in how many subsequences is the item at index i the largest, and in how many is it the smallest?
</details>

<details>
<summary>Hint 3</summary>
The item at index i is the largest of 2^i subsequences and the smallest of 2^(n - 1 - i). Add each item times the difference of those two powers, reducing modulo 10^9 + 7, and keep the difference non-negative before multiplying.
</details>

## Order

Do 326 first to see an exponent counted down. Then 2550 to see one power of two computed from a huge exponent, and then 891 to see many powers in one sum. The [ledger](../worked-examples/power-calculation-ledger.md) works small cases by hand, and the three solutions ([326](../solutions/power-of-three-326.md), [2550](../solutions/monkey-collisions-2550.md), [891](../solutions/subsequence-widths-891.md)) embed the byte-for-byte sources the harness checks.
