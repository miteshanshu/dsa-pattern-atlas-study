# Ledger: one string and the three problems

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

Every number below is worked by hand from the sample of this row, and the demo prints the same lines next to the oracles. The demo needs no seed, because it uses fixed inputs.

## Building one category

The string is `ab|ab|b`, positions `0` to `6`, and the category is the character `b`. Each step copies the previous cell and adds one when the character is `b`:

| step | character | adds | prefix |
|------|-----------|------|--------|
| 0 | start | | 0 |
| 1 | a | 0 | 0 |
| 2 | b | 1 | 1 |
| 3 | pipe | 0 | 1 |
| 4 | a | 0 | 1 |
| 5 | b | 1 | 2 |
| 6 | pipe | 0 | 2 |
| 7 | b | 1 | 3 |

So the array is `[0, 0, 1, 1, 1, 2, 2, 3]`. The range `[1, 4]` is `b|ab`, with two `b` characters, and `prefix[5] - prefix[1] = 2 - 0 = 2`. On the string `abcab` the letter `a` in `[0, 4]` is `prefix[5] - prefix[0] = 2 - 0 = 2`, with `a` at positions `0` and `3`. The demo prints both counts with the oracle agreeing.

## The plates of problem 2055

`s = **|**|***|`, positions `0` to `9`, with candles at `2`, `5` and `9`. The plate prefix is `[0, 1, 2, 2, 3, 4, 4, 5, 6, 7, 7]`. Query `[2, 5]`: the first candle at or after `2` is `2`, the last at or before `5` is `5`, and `plates[6] - plates[2] = 4 - 2 = 2`. Query `[5, 9]`: the candles are `5` and `9`, and `plates[10] - plates[5] = 7 - 4 = 3`. The answer is `[2, 3]`, matching the official example. In the second official example, the query `[4, 5]` holds no candle: the first candle at or after `4` is `6`, the last at or before `5` is `3`, and `6` is not before `3`, so the answer is `0`.

## The palindromes of problem 1177

`s = abcda`. The odd letters per query are `1` for `d`, `2` for `bc`, `4` for `abcd` twice, and `3` for `abcda` (`b`, `c` and `d` are odd, `a` appears twice). Half of each, rounded down, is `0`, `1`, `2`, `2` and `1`. Against the allowed `k` of `0`, `0`, `1`, `2` and `1`, the answers are `true`, `false`, `false`, `true` and `true`, matching the official example. The second example, `lyb` with `[0, 1, 0]` and `[2, 2, 1]`, has two odd letters in `ly`, so `1 > 0` gives `false`, and one letter in `b`, so `0 <= 1` gives `true`.

## The frequencies of problem 1170

`queries = [bbb, cc]`, `words = [a, aa, aaa, aaaa]`. The smallest letter of `bbb` appears `3` times, of `cc` `2` times, and the words have frequencies `1`, `2`, `3` and `4`. The buckets hold one word at each of `1` to `4`. Words with a frequency above `3`: one. Above `2`: two. The answer is `[1, 2]`, matching the official example. The first example, `cbd` against `zaaaz`, has frequency `1` against `3`, so one word is larger.

![Diagram: the ledger](../diagrams/prefix-count-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Copy the cell and add one"] --> B
 B["Array 0,0,1,1,1,2,2,3"] --> C
 C["Range 1..4 is 2 minus 0"] --> D
 D["Direct scan agrees"]
```

</details>


## The same counts in the code

`PrefixCount.categoryPrefix` and `PrefixCount.rangeCount` run exactly these steps, `PrefixCountOracle` rescans every range, and the test class requires them equal on hundreds of random strings. The demo prints the sample above and the official examples with their oracles.
