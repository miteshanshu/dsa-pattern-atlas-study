# Ledger: one sum and the three problems

[Recursion](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## The calls of sumTo(3)

| Step | Event | Waiting calls |
|------|-------|---------------|
| 1 | call sumTo(3) | 1 |
| 2 | call sumTo(2) | 2 |
| 3 | call sumTo(1) | 3 |
| 4 | call sumTo(0) | 4 |
| 5 | base sumTo(0) = 0 | 3 |
| 6 | return sumTo(1) = 1 | 2 |
| 7 | return sumTo(2) = 3 | 1 |
| 8 | return sumTo(3) = 6 | 0 |

There are `2 * 3 + 2 = 8` events and the most calls waiting at once is `4`. The lesson sample is `sumTo(4)`, which has `10` events and a depth of `5`, and it returns `4 + 6 = 10`.

## The digit sum of 4072

`digitSum(4072)` peels the last digit each time. `4072 % 10 = 2` and `4072 / 10 = 407`. Then `7` and `40`. Then `0` and `4`. Then `4` and `0`. The base case returns `0`. On the way back: `4 + 0 = 4`, `0 + 4 = 4`, `7 + 4 = 11`, `2 + 11 = 13`. The answer is `13`, and the digit loop agrees.

## The digits of problem 1837

Official example 1 is `n = 34`, `k = 6`. The last digit is `34 % 6 = 4` and the rest is `34 / 6 = 5`. Then `5 % 6 = 5` and `5 / 6 = 0`, which is the base case. The sum is `4 + 5 + 0 = 9`, since 34 in base 6 is 54. Example 2 is `n = 10`, `k = 10`. The last digit is `0` and the rest is `1`. Then `1` and `0`. The sum is `0 + 1 + 0 = 1`.

## The rows of problem 38

`countAndSay(4)` calls `countAndSay(3)`, which calls `countAndSay(2)`, which calls `countAndSay(1)`. The base case gives `"1"`. Row 2 reads one `1`, so it is `"11"`. Row 3 reads two `1`s, so it is `"21"`. Row 4 reads one `2` and one `1`, so it is `"1211"`, which is the official answer. Row 5 reads one `1`, one `2` and two `1`s, so it is `"111221"`. The tests check every row from 1 to 30 against a loop, and the length of row 30 is `4462`.

## The bits of problem 1545

For `n = 3` and `k = 1`, the string `S(3)` is `0111001` with length `7` and middle `4`. Position 1 is before the middle, so the answer is bit 1 of `S(2)`, then bit 1 of `S(1)`, which is `0`. The official answer is `"0"`.

For `n = 4` and `k = 11`, the string `S(4)` is `011100110110001` with length `15` and middle `8`. Position 11 is after the middle. It mirrors position `15 - 11 + 1 = 5` of `S(3)`, flipped. Position 5 of `S(3)` is after its middle `4`, so it mirrors position `7 - 5 + 1 = 3` of `S(2)`, flipped. Position 3 of `S(2)` is after its middle `2`, so it mirrors position `3 - 3 + 1 = 1` of `S(1)`, flipped. Bit 1 of `S(1)` is `0`. Going back up: bit 1 of `S(1)` is `0`, so `S(2)` position 3 is `1`, then `S(3)` position 5 is `0`, then `S(4)` position 11 is `1`. The official answer is `"1"`.

![Diagram: the ledger](../diagrams/basic-recursion-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["sumTo(3): four calls go down"] --> B
 B["Base case returns 0"] --> C
 C["Returns 1, 3, 6 come up"] --> D
 D["digitSum(4072) = 13"] --> E
 E["Direct loops agree"]
```

</details>


## The same steps in the code

`BasicRecursion.sumToTrace` records exactly these events, `BasicRecursionOracle.sumToTraceLoop` writes them with loops, and the tests require the two to be equal for every `n` from 0 to 60. The demo prints the trace of `sumTo(3)`, the depth, the digit sum, and the official examples of the three problems.
