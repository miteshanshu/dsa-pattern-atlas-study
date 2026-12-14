# Prefix Count Arrays

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Start with one question

Take the string `ab|ab|b` and ask how many times `b` appears between positions `1` and `4`. The direct way walks those four characters. A prefix count array answers it from two cells. Write `prefix[i]` for the number of `b` characters among the first `i` characters, so `prefix` is `[0, 0, 1, 1, 1, 2, 2, 3]`. The count in the inclusive range `[l, r]` is `prefix[r + 1] - prefix[l]`, and here that is `prefix[5] - prefix[1] = 2 - 0 = 2`. The [worked ledger](../worked-examples/prefix-count-ledger.md) builds the whole array one character at a time.

The idea is the prefix sum of the first lessons with one change: the number being summed is `1` when the character belongs to a category and `0` when it does not. One category needs one array. A whole alphabet needs one array per letter, a table of `26` rows, and any letter's count in any range is still two cells subtracted.

## What the task asks

The PDF row is Prefix Count Arrays, and it names the technique Character Frequency / Category Counting. The question that decides every problem here is: what is the category, and is the question about a range of positions or about a count over a collection? This row adds its own tested template at [Character Frequency / Category Counting](../../patterns/prefix-category-counts.md).

- Problem 2055 has two categories on one line, plates and candles. Plates are counted by one prefix array, and the candles only decide where the range really starts and ends.
- Problem 1177 has twenty-six categories, one per letter, and the question for each range is how many letters have an odd count.
- Problem 1170 counts by category too, but the categories are frequency values from `1` to `10` and the sums run over those values, not over positions of a string. It is the plainest case of counting by category and then summing.

![Diagram: Prefix Count Arrays](../diagrams/16-prefix-count-arrays.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Pick the category to count"] --> B
 B["One running count per category"] --> C
 C["Range count is two cells apart"] --> D
 D["Read odd, plate or larger counts"]
```

</details>


## Cost

Building one category array costs O(n) time and O(n) space. A table for the alphabet costs O(26 * n) time and space, because every cell copies the previous one and adds the new letter. Each range question then costs O(1) per category, so O(26) for a question about every letter. For q questions that is O(26 * (n + q)) against O(n * q) for rescanning. Problem 1177 at its limits is `10^5` characters, so the table has `26 * (10^5 + 1)` cells, about ten megabytes in `int`. The [comparison page](../comparisons/prefix-count-versus-scan.md) sets the shapes next to each other.

## Mistakes worth naming

- Reading the range as `prefix[r] - prefix[l]`. The array has one extra leading cell, so an inclusive range ends at `prefix[r + 1]` and starts at `prefix[l]`.
- Forgetting the leading zero. `prefix[0]` is `0`, and without it a range that starts at position `0` has nothing to subtract.
- Using the characters as raw indexes. A letter is stored at its offset from `a`, and a character outside the alphabet is rejected rather than written to the wrong row.
- Counting plates between the ends of the query instead of between the first and last candle inside it. In problem 2055 the range must shrink to the nearest candles first, and when the first candle is after the last one the answer is zero.
- Treating the odd-letter count as the replacement count. In problem 1177 each replacement fixes two odd letters, so the number needed is half of the odd count, rounded down.
- Summing the wrong direction in problem 1170. The answer for a query counts words with a strictly larger frequency, so the running sum starts at the top frequency and moves down.

## Recognizing it in a problem

The clue is a question about how many items of a kind lie in a range, asked many times about the same unchanging sequence. The words "how many of this letter between", "how many of these in the substring" and "count of words with a larger value" point here. If the sequence changes between questions, the arrays go stale, and the question needs a structure that updates.

## Habits that keep it correct

Decide the categories first and write down how many there are. Allocate one extra leading cell. Fill the whole table before the first question. Check a range of length one by hand, and a range that starts at zero. Keep the table in `int`, since a count never exceeds the string length.

## Questions to answer before moving on

1. In the sample, why is `prefix[5] - prefix[1]` the count for positions `1` to `4`?
2. In problem 2055, why does the answer stay at zero when the nearest candle on the right is past the nearest candle on the left?
3. In problem 1177, why does a range with an odd number of odd letters still need only half of that count, rounded down?
4. In problem 1170, why does the sum run from the largest frequency down?

## Where to go next

The [proof](../explanations/prefix-count-proof.md) shows why subtracting two cells counts a range and why the odd rule is exact. The [contract](../explanations/prefix-count-contract.md) states what the class accepts and returns. The [ledger](../worked-examples/prefix-count-ledger.md) works the sample and all three problems by hand. Practice is [2055, 1177 and 1170](../problem-sets/prefix-count-practice.md), and the reusable template is [Character Frequency / Category Counting](../../patterns/prefix-category-counts.md). The earlier [Range Sum Query lesson](02-range-sum-query.md) uses the same subtraction for sums, and its practice already holds the one-category case of problem 2559.
