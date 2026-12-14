# Prefix count arrays against rescanning the range

[Prefix Sum & Difference Arrays](../README.md) | [Repository root](../../README.md)

## Two shapes for the same questions

The direct way answers each question by walking the range and counting: no setup, cost O(length) per question. The prefix count array pays O(n) once, or O(26 * n) for an alphabet table, and then answers each question from two cells per category. The break-even is the number of questions: q questions of average length a cost O(q * a) by scanning against O(n + q) with one category.

## Where each side wins

- One question about one range: the scan walks only that range, and building a table costs more. Scanning wins.
- Many questions about one string: this is problem 2055 and problem 1177 at their limits, where `10^5` characters meet `10^5` queries. Scanning is up to `10^10` steps; the table is `2.6 * 10^6` cells and about `2.6 * 10^6` further steps for the queries. The table wins.
- Questions after the string changes: the arrays are stale after any edit, and rebuilding per edit is worse than scanning. Scanning wins, and a task with many edits and many questions needs a dynamic structure.
- A small collection: problem 1170 has at most two thousand queries and two thousand words of at most ten characters, so comparing every query with every word is `4 * 10^6` comparisons and would pass too. The lesson counts by frequency because it is the shape the other two need.
- One category against twenty-six: for one letter, one array is enough. For a question about all letters, such as odd counts, the table keeps the question at `26` steps instead of a rescan of the range.

## The space cost is real

One category adds `n + 1` cells. The full table adds `26 * (n + 1)`, which at `n = 10^5` is `2 600 026` cells, about ten megabytes in `int`. When memory is the limit, a rolling parity mask in one `int` per position can answer the odd question alone, but this lesson does not use that method and says so.

![Diagram: the two methods](../diagrams/prefix-count-methods.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One range: scan it"] --> B
 B["Many ranges: prefix per category"] --> C
 C["Table fills once, O(26 n)"] --> D
 D["Edits make the arrays stale"] --> E
 E["Edits and questions: dynamic structure"]
```

</details>


## Measured against the tests

Every claim here is checked by oracles, not clocks. The test classes compare table counts with scans on random strings, check the odd-letter count against a scan, run the three problem methods against direct walks and, for problem 1177, against a search over every palindrome of the same length, and run each problem at its limits once to show it completes.
