# Generate Permutations Practice

[Recursion](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records. All three were free to read when I checked, and none was used in either repository before this row. The saved records carry no Java method templates, so the method names are my own, and no online verdict is claimed.

- [1079 Letter Tile Possibilities](https://leetcode.com/problems/letter-tile-possibilities/) (Medium): count the distinct non-empty sequences that can be made from the tiles.
- [996 Number of Squareful Arrays](https://leetcode.com/problems/number-of-squareful-arrays/) (Hard): count the distinct permutations of the numbers in which every adjacent sum is a perfect square.
- [2231 Largest Number After Digit Swaps by Parity](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/) (Easy): swap digits of the same parity as often as you like and return the largest number.

Honest edges. Problem 1079 is the clearest fit for the used array on repeated values. Problem 996 fits both the used array and the refusal test, and I solve it with the used array. Problem 2231 is a weak fit. Sorting the odd digits and the even digits apart is simpler and faster, and I use that as the oracle. It is here because it names swapping, and its search over same-parity swaps is a small example of the swapping form with a refusal test. I did not find a free, unused Easy problem that fits better among the ones I checked. I did not use the swapping form for 1079 or 996, so the swapping form is practiced only by 2231. The oracle for 996 in the module tests tests every distinct permutation, which shares the permutation idea with the solution, and the table over masks in the harness is a different method. The labels are the official ones. None of the three was submitted to an online judge.

![Diagram: the practice set](../diagrams/generate-permutations-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1079: the used array on repeated values"] --> B
 B["996: used array with a refusal test"] --> C
 C["2231: weak fit, a sort is simpler"] --> D
 D["Hints below, solutions at the end"]
```

</details>

## Hints

### 1079 Letter Tile Possibilities (Medium)

<details>
<summary>Hint 1</summary>
Which sequences count? Is a sequence of one tile a sequence?
</details>

<details>
<summary>Hint 2</summary>
If two tiles have the same letter, why would taking either one first give the same sequences?
</details>

<details>
<summary>Hint 3</summary>
Sort the tiles and keep a used flag for each. A call tries each tile that is not used, and skips a tile that equals the one before it when that one is not used. Each tile that is taken makes one new sequence, plus all the sequences that extend it, so the call returns the sum of one plus the count of the call below.
</details>

### 996 Number of Squareful Arrays (Hard)

<details>
<summary>Hint 1</summary>
When can two numbers be neighbors? Check that before you place one.
</details>

<details>
<summary>Hint 2</summary>
Two permutations are different when some index differs. What does that say about equal numbers?
</details>

<details>
<summary>Hint 3</summary>
Sort the numbers and keep a used flag for each. A call is given the last number placed and how many are placed. It tries each unused number, skips a copy whose earlier copy is not used, and refuses a number whose sum with the last one is not a perfect square, using a long for the sum. When all are placed, the call returns 1, otherwise the sum of the counts of the calls below.
</details>

### 2231 Largest Number After Digit Swaps by Parity (Easy)

<details>
<summary>Hint 1</summary>
Which digits may end in a given position? Look at the parity of the digit now there.
</details>

<details>
<summary>Hint 2</summary>
What does the swapping form need to refuse here?
</details>

<details>
<summary>Hint 3</summary>
Turn the number into its digits. A call is given an index. It swaps into the index each digit from the index on that has the same parity as the digit now at the index, calls for the next index, and swaps back. At the end it reads the digits as a number, and the call returns the largest. A sort of each parity class gives the same answer much faster.
</details>

## Order

Do 1079 first, since it is the used array on repeated values. Then 996, where a refusal test cuts the search. Then 2231, which is a small exercise in the swapping form. The [ledger](../worked-examples/generate-permutations-ledger.md) works small cases by hand, and the three solutions ([1079](../solutions/letter-tiles-1079.md), [996](../solutions/squareful-arrays-996.md), [2231](../solutions/parity-swaps-2231.md)) embed the byte-for-byte sources the harness checks.
