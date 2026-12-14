# Subarray XOR practice route

[Hashing](../README.md) | [Main note](../notes/09-subarray-xor-equals-k.md) | [Repository](../../README.md)

![Diagram: Subarray XOR practice route](../diagrams/subarray-xor-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 1720: recover a neighbour<br/>Known previous value; no map"]
 B["Medium 2588: count zero-XOR ranges<br/>Earlier prefix frequencies"]
 C["Hard 1542: longest digit parity range<br/>Earliest compatible masks"]
 A ~~~ B
 B ~~~ C
```

</details>

The central course task is count nonempty contiguous ranges with exact XOR k. I do not attach a made-up LeetCode number to that task. The verified problems below develop its inverse identity, a direct zero-target reduction and a harder change of objective. Each has its own reason for the selected state.

## Easy, 1720 Decode XORed Array

[Current official problem](https://leetcode.com/problems/decode-xored-array/) is Easy and free. Given adjacent XORs and the first original value, reconstruct the hidden nonnegative array. Official n is 2 through 10000; encoded values and first are zero through 100000. The Java starter returns int[] from decode(int[] encoded,int first).

Start by writing one encoded equation. XOR it with the known left operand. The next original value appears because the known operand cancels. Repeat using that recovered value. This needs no hash table: there is only one known previous value, not a search across earlier boundaries.

Hints in order: isolate one unknown; prove recovery of the first pair; use induction to recover the rest. Check first zero and repeated encodings. The [separate original solution](../solutions/xor-decode-1720.md) explains uniqueness and provides an ordinary judge class.

## Medium, 2588 Count the Number of Beautiful Subarrays

[Current official problem](https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/) is Medium and free. The operation removes the same set bit from two different positions. Length is 1 through 100000 and values are zero through 1000000. It explicitly counts nonempty ranges and allows all-zero ranges without performing an operation. The Java starter returns long from beautifulSubarrays(int[] nums).

First prove what one operation preserves. Each column's parity stays unchanged. To finish at zero, every column must have even multiplicity. Then prove sufficiency: pair the one-bits within each column and clear them without borrowing. Even columns are exactly range XOR zero. Only after that proof does the prefix-frequency count apply.

Hints in order: reason about a single column; distinguish necessary from sufficient; count equal prefix states rather than simulating every sequence of moves. The [separate original solution](../solutions/xor-beautiful-2588.md) covers the proof, long answer and zero-case ordering.

## Hard, 1542 Find Longest Awesome Substring

[Current official problem](https://leetcode.com/problems/find-longest-awesome-substring/) is Hard and free. A nonempty digit substring can be rearranged by swaps to become a palindrome. Return its maximum length. Length is 1 through 100000 and the string contains only digits. The Java starter is int longestAwesome(String s).

Only digit-count parity matters. A rearranged palindrome has at most one odd digit count, not necessarily zero. Two boundary masks must therefore differ by zero or one set bit. Ten digit bits give 1024 possible masks and eleven compatible earlier keys per new boundary.

The objective is longest length, so keep earliest positions rather than frequencies. Hints in order: characterize a palindrome's counts; encode ten parities; test the same mask and ten one-bit neighbours; preserve only the earliest compatible boundary. The [existing original solution](../solutions/longest-awesome-1542.md), native class and adapter are reused unchanged from the prior row. New tests compare that adapter with explicit per-range digit counts. Reusing it adds no credit to another source row.

## Alternative considered, not selected

[1310 XOR Queries of a Subarray](https://leetcode.com/problems/xor-queries-of-a-subarray/) was checked as a Medium alternative. It answers supplied range queries from a prefix array, which teaches cancellation but does not require counting earlier frequencies. The selected 2588 has a closer counting objective. No 1310 implementation or completion is claimed in this batch.

## Checks before moving on

Explain why the Easy task has no map, why the Medium task needs frequencies, and why the Hard task keeps earliest positions. In the general course count, test empty input, target zero, repeated words, negative words and a result above int. Native implementations enforce their own official nonnegative or digit domains. Empty containers are documented course extensions, not official judge inputs.

Current official statements, examples, constraints, difficulties, free status and Java starters were read. Teaching and implementations are original. No personal solve, submission or online acceptance is claimed.
