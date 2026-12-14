# Ledger: the moves of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## Hanoi for 1, 2 and 3 disks

- 0 disks: no move, 1 call.
- 1 disk: `1 A>C`, 1 move, 3 calls.
- 2 disks: `1 A>B`, `2 A>C`, `1 B>C`, 3 moves, 7 calls.
- 3 disks: `1 A>C`, `2 A>B`, `1 C>B`, `3 A>C`, `1 B>A`, `2 B>C`, `1 A>C`, 7 moves, 15 calls.
- 4 disks: 15 moves and 31 calls. Disk 4 moves once, as the eighth move, `4 A>C`.
- Hand count for 3 disks: the top call makes 2 calls for 2 disks, each makes 2 calls for 1 disk, and each of those makes 2 calls for 0 disks. That is 1 + 2 + 4 + 8 = 15 calls, and 1 + 2 + 4 = 7 calls that make a move.
- For 10 disks: 1023 moves and 2047 calls. For 20 disks: 1048575 moves and 2097151 calls. For 62 disks: 4611686018427387903 moves.

## Problem 3304 Find the K-th Character in String Game I

The word after each round is the word followed by the word with each letter moved on by one. For `k = 5` the answer is `b`, with 2 calls: 5 is in the second half of 8, which is position 1 with one step added, and position 1 is `a`. For `k = 10` the answer is `c`, with 3 calls: 10 is in the second half of 16, then 2 is in the second half of 2. For `k = 4` the answer is `c`, with 3 calls. For `k = 500` the answer is `h` with 8 calls, and for `k = 256` it is `i` with 9 calls. A pattern shows: the answer is the letter `popcount(k - 1)` steps after `a`, and the calls are that count plus one. For `k = 500` the number 499 is `111110011` in binary and has 7 ones, so the letter is `h` and the calls are 8.

## Problem 390 Elimination Game

For `n = 9` the list goes `1 2 3 4 5 6 7 8 9`, then `2 4 6 8`, then `2 6`, then `6`. The recursion gives 6 in 4 calls: the survivor of 1 is 1, of 2 is `2 * (1 + 1 - 1) = 2`, of 4 is `2 * (2 + 1 - 2) = 2`, and of 9 is `2 * (4 + 1 - 2) = 6`. For `n = 1` the answer is 1 in 1 call. For `n = 10` it is 8 in 4 calls, for `n = 100` it is 54 in 7 calls, and for `n = 1000000000` it is 534765398 in 30 calls.

## Problem 3307 Find the K-th Character in String Game II

- `k = 5` with operations `0 0 0`: the answer is `a`. The word is `aaaaaaaa`.
- `k = 10` with operations `0 1 0 1`: the answer is `b` in 3 calls. The word is `aabbaabbbbccbbcc`, and its tenth letter is `b`.
- `k = 16` with operations `1 1 1 1`: the answer is `e` in 5 calls, because 15 is `1111` in binary and has 4 ones.
- `k = 10^14` with 100 operations all of type 1: the answer is `e` in 31 calls, because 10^14 - 1 has 30 ones in binary. With 100 operations all of type 0 the answer is `a`, also in 31 calls.

![Diagram: the ledger](../diagrams/tower-of-hanoi-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Hanoi: 3, 7, 15 and 31 calls"] --> B
 B["3304: k 5, 10, 4 and 500"] --> C
 C["390: n 9, 10, 100 and 1e9"] --> D
 D["3307: k 10 and 1e14"]
```

</details>

