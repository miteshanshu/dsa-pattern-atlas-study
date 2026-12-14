# Range Sum Query

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with many questions

Take the array `3 -1 4 1 -5 9 2` and ask for the sum from position 2 to position 5, both ends included. The values are `4 1 -5 9`, and the sum is 9. Now someone asks about positions 1 to 3, then 4 to 6, then the whole array. Each question is its own small loop.

The row 11.01 built the array of cumulative sums. This row is about the question side. When the questions come as a list, each one is a pair of positions `[l, r]`, and the answer should cost one subtraction. For this array the cumulative sums are `0 3 2 6 7 2 11 13`. The range 2 to 5 is `pre[6] - pre[2] = 11 - 2 = 9`.

The PDF names the technique of this row Prefix Difference. I read it as the difference of two prefix cells, and this lesson uses that reading: an answer is `pre[r + 1] - pre[l]`.

## What the task asks

I get an array and a list of queries. Each query names a range with both ends included, and I return one answer per query. The array does not change between queries. All queries are known up front, or they arrive one at a time, and either way the cells are built once.

## The one idea

Build `pre` as before, with `pre[0] = 0` and `pre[i + 1] = pre[i] + a[i]`. For a query with inclusive ends `l` and `r`, the answer is `pre[r + 1] - pre[l]`. The `+ 1` is there because `pre[i]` covers the first `i` values, and the range has to include `a[r]`.

The second idea is that the values summed do not have to be the input values. If the question is "how many positions in `l..r` have a property", turn the property into a 0 or 1 per position and take prefix sums of the zeros and ones. The sum over a range is then a count. Two of the three practice problems use that form.

![Diagram: Range Sum Query](../diagrams/02-range-sum-query.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Turn each position into a number"] --> B
 B["Build the prefix cells once"] --> C
 C["Query l to r: pre[r + 1] minus pre[l]"] --> D
 D["One subtraction per query"]
```

</details>

[Editable diagram](../diagrams/02-range-sum-query.mmd).

The code is the class [RangeSum](../src/main/java/atlas/rangesum/RangeSum.java). Its `build` method makes the cells, `inclusive` answers one query, and `countFlags` makes the cells for a list of yes or no flags.

## Three uses

The first use is the plain range sum. For the sample array, `inclusive(pre, 2, 5)` prints 9, and a direct loop prints 9. Problem 1588 asks for the sum of every odd-length subarray, which is a sum of many range sums, and the prefix cells give each window by one subtraction.

The second use is a count of positions with a property. The words `aba bcb ece aa e` give the flags yes, no, yes, yes, yes for "starts and ends with a vowel". The prefix counts are `0 1 1 2 3 4`. The query `[1, 4]` is `count[5] - count[1] = 4 - 1 = 3`. Problem 2559 asks for exactly this, for many queries.

The third use is a count of broken adjacent pairs. For the array `4 3 1 6`, the pair at positions 1 and 2 has two odd numbers, which is a clash. The clash flags per position, where position `i` stands for the pair `(i - 1, i)`, are no, no, yes, no, and the counts are `0 0 0 1 1`. A range `[from, to]` is special when no pair inside it clashes. Its pairs are the positions `from + 1` to `to`, so the count is `count[to + 1] - count[from + 1]`. Problem 3152 asks for this.

## A trace of the sample

The ledger on [its own page](../worked-examples/range-sum-ledger.md) shows each cell and several queries. The printed run of the class is:

- `prefix=[0, 3, 2, 6, 7, 2, 11, 13]`
- `range[2,5]=9 direct=9`
- `range[0,6]=13 range[3,3]=1`
- `odd=58 linear=58 oracle=58`
- `flagsPrefix=[0, 1, 1, 2, 3, 4] vowel=[2, 3, 0]`
- `special=[false, true] oracle=[false, true]`

## Cost

Building costs one pass, so O(n) time and O(n) space. Each query costs O(1). For `q` queries the total is O(n + q). A loop per query costs O(n) each, so O(n q) in all, which is too slow when both are 100000. The [comparison page](../comparisons/range-sum-versus-indicator-prefix.md) puts the three forms side by side.

## Mistakes worth naming

- Using `pre[r] - pre[l]` for inclusive ends. That leaves out `a[r]`. With an inclusive end the rule is `pre[r + 1] - pre[l]`.
- Building the cells again for every query, which throws away the whole gain.
- Forgetting that a flag array describes positions, while a pair needs two positions. In problem 3152 the flag at position `i` stands for the pair `(i - 1, i)`, so a query reads the flags from `from + 1`.
- Using `int` for sums of large values. With 100000 values of 100000 the total is 10,000,000,000. The class stores sums as `long`.
- Treating a one-element range as an error. A range with `l = r` has no pairs, so for problem 3152 it is always special.

## Recognizing it in a problem

The cues are a list of range queries on one fixed array, and an answer that is a sum or a count. If the statement asks for how many positions in a range have some property, make flags and count them. If the array changes between queries, the built cells go stale, and a later chapter handles that case.

## Habits that keep it correct

Write down what `pre[i]` means before writing a query: the sum of the first `i` values. Say aloud whether the query ends are inclusive. Draw the cells for a five-value input and read two queries off them. Test the fast answer against a direct loop on random arrays, with every possible range. The tests in this lesson check every range of 2000 random arrays of length 1 to 15.

## Questions to answer before moving on

1. Why is the answer `pre[r + 1] - pre[l]` and not `pre[r] - pre[l]`?
2. How do you turn "count the positions with a property" into a sum?
3. In problem 3152, why does a query start reading flags at `from + 1`?
4. Why does a loop per query fail at 100000 queries on 100000 values?
5. What goes wrong if the array changes after the cells are built?

## Where to go next

The [proof page](../explanations/range-sum-proof.md) turns these claims into an invariant. The [contract page](../explanations/range-sum-contract.md) fixes the input rules. The [comparison](../comparisons/range-sum-versus-indicator-prefix.md) sets the three forms side by side. The [worked ledger](../worked-examples/range-sum-ledger.md) follows the sample cell by cell. The [practice set](../problem-sets/range-sum-practice.md) lists three problems, and the solutions are [1588](../solutions/odd-length-1588.md), [2559](../solutions/vowel-ranges-2559.md) and [3152](../solutions/special-array-3152.md). The reusable pattern is [Prefix Difference](../../patterns/prefix-difference.md).
