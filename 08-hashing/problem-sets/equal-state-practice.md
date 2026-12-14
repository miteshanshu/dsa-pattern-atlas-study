# Choose the state and the history before coding

[Hashing](../README.md) | [Repository](../../README.md)

These exercises share prefix balance or parity, but their outputs are different. Before writing a map, say what a stored value means. A frequency counts choices, an earliest boundary maximises a distance, and a greedy return-to-zero cut forms disjoint pieces.


![Diagram: exact boundary-state reasoning](../diagrams/equal-state-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1221 Easy
maximise balanced partition pieces"]
 B["525 Medium
maximise equal-count span length"]
 C["1542 Hard
maximise parity-neighbor span length"]
 A ~~~ B
 B ~~~ C
```

</details>

[Editable diagram](../diagrams/equal-state-practice.mmd).

## Easy 1221, Split a String in Balanced Strings

[Official problem](https://leetcode.com/problems/split-a-string-in-balanced-strings/) | [Separate solution](../solutions/balanced-1221.md)

The globally balanced L/R string must be fully partitioned. Each part needs equal counts. Prefix balance identifies safe cut boundaries, but a frequency map would count overlaps rather than pieces. Try RLRL and explain why the answer is 2 rather than 3.

<details><summary>Hint 1: represent a piece</summary>

Map R to +1 and L to -1. A piece is balanced when its net change is zero.
</details>
<details><summary>Hint 2: choose the first cut</summary>

If a balanced piece contains an earlier zero return, it can be split into two balanced pieces. Delaying that cut cannot improve the number of parts.
</details>
<details><summary>Hint 3: implement and check the contract</summary>

Scan once and count returns to 0. The whole input must end at 0. No map is needed. Complexity is O(n) time and O(1) auxiliary space.
</details>

## Medium 525, Contiguous Array

[Official problem](https://leetcode.com/problems/contiguous-array/) | [Separate solution](../solutions/contiguous-525.md)

The binary array asks for the longest equal-count range. Its boundary balance repeats exactly when the intervening zeros and ones match. The required history is the earliest position, not how often the state occurred.

<details><summary>Hint 1: transform equal counts</summary>

Treat each 0 as -1 and each 1 as +1 without mutating the input. A valid range now has sum 0.
</details>
<details><summary>Hint 2: maximise distance</summary>

For a fixed right boundary, the smallest earlier matching boundary gives the largest length. Retain the first position only.
</details>
<details><summary>Hint 3: seed the initial boundary</summary>

Store balance 0 at boundary 0. After reading element i, the current boundary is i+1. putIfAbsent avoids overwriting the earlier position.
</details>

## Hard 1542, Find Longest Awesome Substring

[Official problem](https://leetcode.com/problems/find-longest-awesome-substring/) | [Separate solution](../solutions/awesome-1542.md)

Rearrangement into a palindrome depends on parity, not character order. Use ten exact bits. Two prefix masks need not match exactly because a palindrome may have one odd-count centre.

<details><summary>Hint 1: identify what survives rearrangement</summary>

A multiset can form a palindrome exactly when at most one digit count is odd. Retain parity rather than full counts.
</details>
<details><summary>Hint 2: relate the two masks</summary>

XOR gives substring parity. It must be zero or have one set bit. Query the identical mask and its ten one-bit neighbors.
</details>
<details><summary>Hint 3: separate unseen from boundary 0</summary>

Use a 1024-entry earliest-position array filled with -1, then set mask 0 to boundary 0. Query before storing the current mask's first position.
</details>

## Check the distinction

On [0,1,0,1,0,1], the main count helper returns 9 balanced ranges, while the longest span has length 6. On RLRL, a full partition has 2 parts although 3 balanced substrings exist. On a one-digit string, an awesome substring of length 1 exists even though no later equal prefix mask is required. These examples test the question being answered, not just an implementation detail.

All titles, difficulties, statements and Java starters were checked on the official judge. Each native assembly is compiled separately and compared with 30000 independently enumerated or dynamic-programming oracle cases plus all official examples. No online verdict is claimed.


[Main lesson](../notes/19-count-equal-prefix-states.md) | [Practice route](equal-state-practice.md)
