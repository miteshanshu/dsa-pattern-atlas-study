# Prefix Count Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution. The statements, examples and constraints come from the saved official records; every problem is free, and no online verdict is claimed. The saved records carry no Java method templates, so the method names are our own.

- [2055 Plates Between Candles](https://leetcode.com/problems/plates-between-candles/) (Medium): two categories on one line, a plate prefix for counting and nearest candles for the true ends of each query.
- [1177 Can Make Palindrome from Substring](https://leetcode.com/problems/can-make-palindrome-from-substring/) (Medium): twenty-six categories, and the count of odd letters in a range decides the answer.
- [1170 Compare Strings by Frequency of the Smallest Character](https://leetcode.com/problems/compare-strings-by-frequency-of-the-smallest-character/) (Medium): counting by category and a running sum over frequency values, not over string positions.

Honest edges. The difficulty labels are the official ones, and all three are Medium, so the set does not climb from an easy case to a hard one. Problem 2559 is the one-category case over a list of words, and it is already practiced in the [Range Sum Practice](range-sum-practice.md); it is not repeated here. Problem 1170 has small limits, so comparing every pair would also pass, and it is not a range question on a string: it uses the same count-then-sum idea on frequency values and is included for the Category Counting side of the technique. The standalone solutions do not call the module class, so the class methods are exercised by the module tests rather than by the natives.

![Diagram: the practice set](../diagrams/prefix-count-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["2055: plates prefix and nearest candles"] --> B
 B["1177: 26 rows and odd letters"] --> C
 C["1170: buckets and a running sum"] --> D
 D["Hints below, solutions at the end"]
```

</details>


## Hints

### 2055 Plates Between Candles (Medium)

<details>
<summary>Hint 1</summary>
A plate counts only when a candle is at its left and another at its right inside the query. Where do the first and last such candle sit?
</details>

<details>
<summary>Hint 2</summary>
Record, for every position, the nearest candle at or before it and the nearest at or after it. Move the query ends to those candles.
</details>

<details>
<summary>Hint 3</summary>
Count plates with one prefix array. If the moved start is not before the moved end, or a candle is missing, the answer is zero.
</details>

### 1177 Can Make Palindrome from Substring (Medium)

<details>
<summary>Hint 1</summary>
Rearranging is free, so only the letter counts of the substring matter. Which counts keep a multiset from being a palindrome?
</details>

<details>
<summary>Hint 2</summary>
Letters with an odd count are the trouble. One replacement fixes two of them, and one odd letter may stay as the middle.
</details>

<details>
<summary>Hint 3</summary>
Build a prefix count per letter. For each query count the letters whose range count is odd, and compare half of that, rounded down, with k.
</details>

### 1170 Compare Strings by Frequency of the Smallest Character (Medium)

<details>
<summary>Hint 1</summary>
First compute f for each word. A word has at most ten characters, so f is between 1 and 10.
</details>

<details>
<summary>Hint 2</summary>
Count how many words have each value of f, so a bucket per value.
</details>

<details>
<summary>Hint 3</summary>
A query needs the words with a strictly larger f. Run a sum from the top bucket down, and read the answer at the query's own f.
</details>

## Order

Do 2055 first to see one category answer a range question, then 1177 to see a whole alphabet in one table, then 1170 to see counting by category without a string range. The [ledger](../worked-examples/prefix-count-ledger.md) traces the arrays by hand, and the three solutions ([2055](../solutions/plates-between-candles-2055.md), [1177](../solutions/can-make-palindrome-1177.md), [1170](../solutions/compare-frequencies-1170.md)) embed the byte-for-byte sources each harness checks.
