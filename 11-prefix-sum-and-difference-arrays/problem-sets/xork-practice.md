# Prefix XOR Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution and by the class of this row. The statements, examples and constraints are read from the saved official records; every problem is free, and no online verdict is claimed. The saved responses carry no Java method templates, so the method names are our own.

- [1915 Number of Wonderful Substrings](https://leetcode.com/problems/number-of-wonderful-substrings/) (Medium): the count form, with a ten-bit parity mask as the XOR state and eleven targets per step.
- [1371 Find the Longest Substring Containing Vowels in Even Counts](https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/) (Medium): the longest form, with a five-bit mask and a first-position map.
- [1829 Maximum XOR for Each Query](https://leetcode.com/problems/maximum-xor-for-each-query/) (Medium): the per-query form, answered from the end by folding removed values out of the running XOR.

Honest edges. The exact count form over integers is problem 2588, and it is implemented with Decode XORed Array (1720) and Find Longest Awesome Substring (1542) in the [hashing chapter](../../08-hashing/notes/09-subarray-xor-equals-k.md), so none of the three is repeated here; 1486, 1310 and 1442 belong to the [previous lesson](../notes/10-prefix-xor.md). Problem 2871 asks the same shape with AND, and AND does not cancel, so it is not this idea. No Easy problem was selected, because the count form of this idea is already Medium, and no Hard problem was selected, because the Hard parity-mask form, 1542, already appears in the hashing chapter; this note says so in place of a route.

![Diagram: Prefix XOR practice route](../diagrams/xork-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Equal masks close an even run"] --> B
 B["1915: count with ten one-bit targets"] --> C
 C["1371: longest, keep the first mask"] --> D
 D["1829: per-query answers from the end"]
```

</details>


## Hints

### 1915 Number of Wonderful Substrings (Medium)

<details><summary>Hint 1</summary>A substring is wonderful when at most one letter has an odd count. Oddness is parity, and parity flips with every occurrence.</details>

<details><summary>Hint 2</summary>Keep a ten-bit mask where bit b is the parity of letter b. Folding a letter is mask ^= 1 &lt;&lt; bit.</details>

<details><summary>Hint 3</summary>Two boundaries with equal masks close a run with every count even. Two boundaries whose masks differ in one bit close a run with exactly one odd count. Count the same mask and the ten one-bit neighbours, then record the mask.</details>

### 1371 Find the Longest Substring Containing Vowels in Even Counts (Medium)

<details><summary>Hint 1</summary>Only the five vowels matter; consonants flip nothing. Track vowel parity in a five-bit mask.</details>

<details><summary>Hint 2</summary>Every vowel even between two boundaries means the two boundaries carry the same mask.</details>

<details><summary>Hint 3</summary>The longest run needs the earliest boundary with the same mask. Store the first position of each mask, seed mask 0 at position -1, and never overwrite a stored position.</details>

### 1829 Maximum XOR for Each Query (Medium)

<details><summary>Hint 1</summary>Every value, and every allowed k, is below 2^maximumBit, so the XOR of the array is too. The best possible result of total ^ k is the full mask 2^maximumBit - 1.</details>

<details><summary>Hint 2</summary>That best result is always reachable: k = total ^ mask is below 2^maximumBit and gives total ^ k = mask.</details>

<details><summary>Hint 3</summary>Removing the last value needs no rescan: fold it out of the running total with one more XOR, then answer the next query.</details>

## Order

Do 1915 first to see the count form with its eleven targets, then 1371 for the longest form with the first-position map, then 1829 for the per-query form. The [ledger](../worked-examples/xork-ledger.md) traces the count and the query table, and the three solutions are byte-for-byte the sources each harness checks.
