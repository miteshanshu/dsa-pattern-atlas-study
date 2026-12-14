# Prefix XOR Practice

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Three problems

Three official problems, each exercised by a tested standalone solution and by the class of this row. Read the hints in order; each one gives away a little more. The statements, examples and constraints were read from the saved official GraphQL responses, all three problems are free, and no online verdict is claimed. The saved responses carry no Java method templates, so the method names are my own choice.

- [1486 XOR Operation in an Array](https://leetcode.com/problems/xor-operation-in-an-array/) (Easy): the running accumulation.
- [1310 XOR Queries of a Subarray](https://leetcode.com/problems/xor-queries-of-a-subarray/) (Medium): range queries from stored boundaries.
- [1442 Count Triplets That Can Form Two Arrays of Equal XOR](https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/) (Medium): equal halves become equal boundaries.

Honest edges. Decode XORed Array (1720), Count the Number of Beautiful Subarrays (2588) and Find Longest Awesome Substring (1542) ask XOR questions with bitmask counting and already appear in the hashing chapter, so they are not repeated here. Problem 1310 was checked there as an alternative without an implementation, so this row is its first implementation; the practice page of that row says none was claimed. No Hard problem was selected: the three problems above cover the accumulation, the query form and the counting form of the same idea.

![Diagram: the practice set](../diagrams/prefixxor-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One idea: equal boundaries cancel"] --> B
 B["1486: accumulate a generated array"] --> C
 C["1310: range XOR from two boundaries"] --> D
 D["1442: equal halves need a zero XOR"]
```

</details>

[Editable diagram](../diagrams/prefixxor-practice.mmd).

## Easy

### 1486 XOR Operation in an Array (Easy)

[Problem](https://leetcode.com/problems/xor-operation-in-an-array/) | [Solution](../solutions/xor-operation-1486.md)

<details>
<summary>Hint 1</summary>

The array is generated, not given: nums[i] = start + 2 * i. Does it need to be stored at all?

</details>

<details>
<summary>Hint 2</summary>

Keep one running value, start it at 0, and fold each generated value in as you count i from 0 to n - 1.

</details>

<details>
<summary>Hint 3</summary>

xor = 0; for i in 0..n-1: xor ^= start + 2 * i. The answer is xor.

</details>

## Medium

### 1310 XOR Queries of a Subarray (Medium)

[Problem](https://leetcode.com/problems/xor-queries-of-a-subarray/) | [Solution](../solutions/xor-queries-1310.md)

<details>
<summary>Hint 1</summary>

Thirty thousand queries over a fixed array rule out walking every range. What stored array makes each query O(1)?

</details>

<details>
<summary>Hint 2</summary>

Build prefix XORs with pre[0] = 0 and pre[i + 1] = pre[i] ^ arr[i]. The shared prefix of two boundaries cancels under XOR.

</details>

<details>
<summary>Hint 3</summary>

The answer to [left, right] is pre[right + 1] ^ pre[left]. Mind the right boundary: it sits one past the run.

</details>

### 1442 Count Triplets That Can Form Two Arrays of Equal XOR (Medium)

[Problem](https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/) | [Solution](../solutions/triplet-xor-1442.md)

<details>
<summary>Hint 1</summary>

Two halves with the same XOR mean the XOR of the whole run is 0. What does a zero-XOR run say about its two boundaries?

</details>

<details>
<summary>Hint 2</summary>

The boundaries carry equal prefix XORs. For each earlier boundary with the same value, how many triplets does the run between them offer?

</details>

<details>
<summary>Hint 3</summary>

A run from boundary l to boundary r offers r - l - 1 splits. Keep a count and a position sum per prefix value, and at boundary r add count * (r - 1) - positionSum. Count before you record.

</details>

## Order

Do 1486 first to fix the operator on a generated array. Then 1310, the row itself, where the stored boundaries pay across many queries. Then 1442, where an equality between halves becomes an equality between boundaries and the map carries a count and a position sum. The [ledger](../worked-examples/prefixxor-ledger.md) and the three solutions are there to check each step.
