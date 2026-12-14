# Ledger: the subsequences of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes or a copy of their logic and checked by hand against the rules in the lesson. The demo output is saved in the review evidence of this row.

## All subsequences of 1 2 3

- Keep 1, keep 2, keep 3: `1 2 3`.
- Keep 1, keep 2, leave 3: `1 2`.
- Keep 1, leave 2, keep 3: `1 3`.
- Keep 1, leave 2, leave 3: `1`.
- Leave 1, keep 2, keep 3: `2 3`.
- Leave 1, keep 2, leave 3: `2`.
- Leave 1, leave 2, keep 3: `3`.
- Leave all three: `-`, the empty one.

There are 8 subsequences and 15 calls: 1 at position 0, 2 at position 1, 4 at position 2 and 8 at position 3.

## Calls and subsequences by size

- 0 items: 1 subsequence, 1 call.
- 1 item: 2 subsequences, 3 calls.
- 3 items: 8 subsequences, 15 calls.
- 4 items: 16 subsequences, 31 calls.
- 16 items: 65536 subsequences, 131071 calls.

## pickExactly on 1 2 3 4

- `k = 2`: 19 calls instead of 31, and the 6 subsequences `1 2`, `1 3`, `1 4`, `2 3`, `2 4`, `3 4`.
- `k = 0`: 1 call, because the empty list already has 0 items.
- `k = 1`: 9 calls. `k = 3`: 19 calls. `k = 4`: 9 calls.
- `k = 5`: 1 call, because the 4 items cannot reach 5.

## Problem 401 Binary Watch

The 10 LEDs are worth 8, 4, 2 and 1 hours and 32, 16, 8, 4, 2 and 1 minutes. A call that has more LEDs on than asked stops. For `turnedOn = 0` the method makes 21 calls and finds `0:00`. For `turnedOn = 1` it makes 111 calls and finds 10 times: `8:00`, `4:00`, `2:00`, `1:00` from the hour LEDs and `0:32`, `0:16`, `0:08`, `0:04`, `0:02`, `0:01` from the minute LEDs. Sorted by the clock they are `0:01`, `0:02`, `0:04`, `0:08`, `0:16`, `0:32`, `1:00`, `2:00`, `4:00`, `8:00`, which is the official output. For `turnedOn = 9` the calls never stop early, so there are 2047 calls, and none of the 9-LED times is a valid time, so the answer is empty.

## Problem 2044 Count Number of Maximum Bitwise-OR Subsets

- `[3, 1]`: 7 calls. The largest OR is 3, and the subsets `[3]` and `[3, 1]` reach it, so the answer is 2.
- `[2, 2, 2]`: 15 calls. The largest OR is 2, and each of the 7 non-empty subsets has it, so the answer is 7.
- `[3, 2, 1, 5]`: 31 calls. The largest OR is 7. The 6 subsets are `[3, 5]`, `[3, 1, 5]`, `[3, 2, 5]`, `[3, 2, 1, 5]`, `[2, 5]` and `[2, 1, 5]`, so the answer is 6.

For 16 items that all equal 100000 the answer is 65535, and the method makes 131071 calls.

## Problem 1255 Maximum Score Words Formed by Letters

For the first official example, the words are `dog`, `cat`, `dad` and `good`. The letters are `a a c d d d g o o`, so `cat` cannot be spelled, as there is one `t` missing. The words that can be spelled alone score 10 for `dog`, 11 for `dad` and 12 for `good`. Of the pairs, `dog` with `dad` scores 21 and `dad` with `good` scores 23, and `dog` with `good` cannot be spelled, because it needs three `o`. No set of three words can be spelled. The method makes 15 calls and returns 23.

For the second example it makes 20 calls and returns 27, and for the third, with the single word `leetcode`, it makes 2 calls and returns 0, because the word needs three `e` and the letters have one.

![Diagram: the ledger](../diagrams/generate-subsequences-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1 2 3: 8 subsequences"] --> B
 B["1 2 3: 15 calls"] --> C
 C["401: 111 calls for 1 LED"] --> D
 D["2044: 7, 15 and 31 calls"] --> E
 E["1255: 15, 20 and 2 calls"]
```

</details>

