# Ledger: the permutations of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes and checked by hand against the rules of the lesson. The demo output is saved in the review evidence of this row.

## The forms on 1 2 3

- Swapping: `1 2 3`, `1 3 2`, `2 1 3`, `2 3 1`, `3 2 1`, `3 1 2`, with 16 calls.
- The used array: `1 2 3`, `1 3 2`, `2 1 3`, `2 3 1`, `3 1 2`, `3 2 1`, with 16 calls.
- Hand count of the calls: 1 at the top, 3 at depth 1, 6 at depth 2 and 6 at depth 3, which is 16.
- For 8 items both forms make 109601 calls and 40320 permutations.

## Repeated values: 1 1 2

- The plain forms list 6 permutations, with every distinct one twice.
- Both forms for repeated values list `1 1 2`, `1 2 1` and `2 1 1`, with 9 calls each.
- Hand count for the used array: sorted `1 1 2`. The top call has 3 children, but the second `1` is skipped because the first is not used, so 2 children: `1` and `2`. The path `1` has children `1` and `2`, and the path `2` has the child `1`, because the second `1` is skipped. Count: 1 top, 2 at depth 1, 3 at depth 2 and 3 at depth 3, which is 9.

## Problem 1079 Letter Tile Possibilities

For `AAB` the search makes 9 calls and finds 8 sequences: `A`, `B`, `AA`, `AB`, `BA`, `AAB`, `ABA`, `BAA`. For `AAABBC` it makes 189 calls and finds 188. For `V` it makes 2 calls and finds 1. For `ABCDEFG`, with no repeated letter, it finds 7 + 42 + 210 + 840 + 2520 + 5040 + 5040 = 13699 sequences with 13700 calls, one call more than the sequences, because the top call makes no sequence. Every call except the top one counts one sequence, and the top call counts none.

## Problem 996 Number of Squareful Arrays

- `1 17 8`: 10 calls and 2 permutations, `1 8 17` and `17 8 1`. The sums 1 + 8 = 9, 8 + 17 = 25 and 17 + 8, 8 + 1 are squares, and 1 + 17 = 18 is not, so no path puts those two side by side.
- `2 2 2`: 4 calls and 1 permutation. The sum 4 is a square, and the skip rule keeps the copies in order.
- Twelve copies of 2: 13 calls and 1 permutation.
- The twelve numbers 0, 1, 3, 6, 10, 15, 21, 28, 36, 45, 55 and 66: 725 calls and 12 permutations.
- The twelve numbers 1 to 12: 51 calls and 0 permutations, because the refusal cuts every branch early.

## Problem 2231 Largest Number After Digit Swaps by Parity

For 1234 the search makes 15 calls: 1 at the top, 2 choices for the first digit (1 or 3), 4 at depth 2, 4 at depth 3 and 4 at depth 4. The largest is 3412. For 65875 it makes 39 calls and the answer is 87655. A number of 9 even digits, such as 204868642, makes 986410 calls, which is the sum of `9! / (9 - k)!` for `k` from 0 to 9, and the answer is 886644220. The number 1000000000 has one odd digit and nine zeros, so it makes 986411 calls and the answer is 1000000000. The search is the plain permutation search on the digits of one parity, and a sort of the digits is far simpler.

![Diagram: the ledger](../diagrams/generate-permutations-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1 2 3: 6 permutations, 16 calls"] --> B
 B["1 1 2: 3 distinct, 9 calls"] --> C
 C["1079: 9, 189, 2 and 13700 calls"] --> D
 D["996: 10, 4, 13, 725 and 51 calls"] --> E
 E["2231: 15, 39 and 986410 calls"]
```

</details>

