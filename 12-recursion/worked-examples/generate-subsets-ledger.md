# Ledger: the subsets of the lesson and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below was computed by running the classes or a copy of their logic and checked by hand against the rules in the lesson. The demo output is saved in the review evidence of this row.

## The forms on 1 2 3

- The plain form: `1 2 3`, `1 2`, `1 3`, `1`, `2 3`, `2`, `3`, `-`, with 15 calls.
- The loop form: `-`, `1`, `1 2`, `1 2 3`, `1 3`, `2`, `2 3`, `3`, with 8 calls, one for each subset.
- The loop form for 16 items makes 65536 calls, and the plain form 131071.

## Repeated values: 1 2 2

- The plain form lists 8 subsets, and `1 2` and `2` are each listed twice, with 15 calls.
- The form for repeated values lists `1 2 2`, `1 2`, `1`, `2 2`, `2` and `-`, which is 6 subsets, with 11 calls.
- Counting the calls: the first call, then the include side of `1` with calls for the items after it, and the exclude side that goes straight to the first `2`. The two runs are `1` and `2 2`, so the leaves are 2 times 3.

## The guarded form: 1 2 3 4 with the sum 5

- It finds `1 4` and `2 3`, with 22 calls. The plain form would make 31.
- For the target 0, the first call already has the sum, so it records the empty subset and makes 1 call.
- For the target 11, which is above the total of 10, no include is ever refused, so it makes all 31 calls and finds nothing.

## Problem 2706 Buy Two Chocolates

For the prices `1 2 2` with 3 money, the method makes 10 calls. The cheapest pair costs 3, so the leftover is 0. For the prices `3 2 3` with 3 money it makes 8 calls, no pair fits, and the answer is the money, 3. For `1 1` with 100 money it makes 5 calls and the leftover is 98. For 50 prices of 100 with 100 money, no pair fits, and it makes 1324 calls. For 50 prices of 1 with 100 money it makes 2549 calls and the leftover is 98. The calls stay far below `2^50` because a call stops when none are needed.

## Problem 1239 Maximum Length of a Concatenated String with Unique Characters

- `un`, `iq`, `ue`: 13 calls. The words `un` and `iq` give 4, `iq` and `ue` give `ique`, which is 4, and `un` with `ue` shares `u`. The answer is 4.
- `cha`, `r`, `act`, `ers`: 22 calls. `cha` with `ers` gives 6 and `act` with `ers` gives 6. `cha` and `act` share `c` and `a`, and `r` and `ers` share `r`. The answer is 6.
- The one word of 26 letters: 3 calls and the answer 26.
- 16 words of one different letter each: nothing is refused, so 131071 calls, and the answer is 16.

## Problem 1601 Maximum Number of Achievable Transfer Requests

The method has no refusal test and checks at the end, so it makes `2^(r + 1) - 1` calls for `r` requests. The first official example has 6 requests, so 127 calls, and the answer is 5: the request `3 to 4` cannot be paired, and the other five balance. The second has 3 requests, so 15 calls, and the answer is 3, because `0 to 0` changes nothing and `1 to 2` with `2 to 1` swap. The third has 4 requests, so 31 calls, and the four requests form a ring of buildings, so the answer is 4.

![Diagram: the ledger](../diagrams/generate-subsets-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1 2 3: 8 subsets, 15 or 8 calls"] --> B
 B["1 2 2: 6 distinct, 11 calls"] --> C
 C["1 2 3 4 sum 5: 22 calls"] --> D
 D["2706 and 1239: 10, 8, 13, 22 calls"] --> E
 E["1601: 127, 15 and 31 calls"]
```

</details>

