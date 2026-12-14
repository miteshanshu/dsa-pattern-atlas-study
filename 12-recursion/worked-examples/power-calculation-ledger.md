# Ledger: four forms of 3 to the 5 and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand. The demo prints the same lines against the oracles, with no random input, because it uses fixed examples. The modulus is 1000, and no value reaches it.

## The linear form for 3 to the 5

The calls ask for the exponents 5, 4, 3, 2, 1 and 0, which is 6 calls, and `5 + 1 = 6`. The returns come from the exponent 0 up: 1, then 3, 9, 27, 81 and 243.

## The two-call form for 2 to the 4

The call for 4 makes two calls for 2. Each call for 2 makes two calls for 1, and a call for 1 returns 2 with no calls below it. So there are 1 + 2 + 4 = 7 calls, and `2 * 4 - 1 = 7`. The calls for 1 return 2, each pair gives `2 * 2 = 4`, and the pair of 4s gives `4 * 4 = 16`, which is `2` to the `4`.

## The reuse form for 3 to the 5

| Call | Exponent | Half returned | Square | Extra factor | Returns |
| --- | --- | --- | --- | --- | --- |
| 1 | 5 | 9 | 81 | times 3 | 243 |
| 2 | 2 | 3 | 9 | none | 9 |
| 3 | 1 | 1 | 1 | times 3 | 3 |
| 4 | 0 | none | none | none | 1 |

The calls ask for the exponents 5, 2, 1 and 0, which is 4 calls, and 5 has 3 binary digits, so `3 + 1 = 4`. The trace lists `return 0 1`, `return 1 3`, `return 2 9` and `return 5 243`.

## The squaring form for 3 to the 5

The exponent 5 is odd, so the call takes out a factor 3 and asks for the base 3 at the exponent 4. The exponent 4 is even, so it asks for the base 9 at the exponent 2. The exponent 2 is even, so it asks for the base 81 at the exponent 1. The exponent 1 is odd, so it takes out a factor 81 and asks for the exponent 0, which returns 1. The returns are 1, then `81 * 1 = 81`, then 81, then 81, then `3 * 81 = 243`. There are 5 calls. The exponent 5 is 101 in binary, with 3 digits and 2 ones, so `3 + 2 = 5`. The multiplications are the 3 times 81, the squares 3 times 3 and 9 times 9, and the 81 times 1, which is 4, one fewer than the calls.

## Problem 326, the numbers 27 and 45

For 27 the call is divisible by 3 and asks about 9. Then 9 asks about 3, and 3 asks about 1, which returns true. That is 4 calls. For 45 the call asks about 15, and 15 asks about 5. The number 5 is not divisible by 3, so it returns false. That is 3 calls. The number 0 and the number -1 are below 1, so they return false at once.

## Problem 2550, the polygons with 3 and 4 vertices

Each monkey has 2 choices, so there are `2^n` moves. If all monkeys go the same way, none collides, and that is 2 moves. If both directions appear, going around the circle there is a place where a monkey going clockwise has a neighbor going anticlockwise ahead of it, and those two meet on an edge. So every other move collides. For `n = 3` that is `8 - 2 = 6`, and for `n = 4` it is `16 - 2 = 14`. These are the official examples 1 and 2.

## Problem 891, the array 2, 1, 3

Sorted, the array is 1, 2, 3. The item at index 0 is the smallest of `2^2 = 4` subsequences and the largest of `2^0 = 1`. The item at index 1 is the smallest of 2 and the largest of 2. The item at index 2 is the smallest of 1 and the largest of 4. The sum is `1 * (1 - 4) + 2 * (2 - 2) + 3 * (4 - 1) = -3 + 0 + 9 = 6`, the official example 1. The check by hand lists the seven subsequences: the widths are 0, 0, 0, 1, 1, 2 and 2, and they add up to 6.

![Diagram: the ledger](../diagrams/power-calculation-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3 to the 5: ask the exponent 5"] --> B
 B["Ask the exponent 2"] --> C
 C["Ask the exponent 1, then 0"] --> D
 D["The exponent 0 returns 1"] --> E
 E["Return 3, 9, then 243"]
```

</details>

## The same steps in the code

`PowerDivideAndConquer.returnTrace` records the returns of the reuse form, and `RecursiveBinaryExponentiation.returnTrace` records the returns of the squaring form. The tests compare the sizes with the call counts and the last entry with the true power. The demo prints both traces for 3 to the 5 and the answers of the official examples of 326, 2550 and 891.
