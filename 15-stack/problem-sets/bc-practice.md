[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the minimum additions row

## What the row already holds

The row's own question is how many characters make a string of one bracket type balanced, and both routes for it are compiled here. So no practice slot is spent on the plain version. The two picks are the same count with a different unit: one where an opener needs two closers, and one where the count is of swaps rather than insertions.

## Pick one: 1541 Minimum Insertions to Balance a Parentheses String, Medium

A string of round brackets where an opener is closed by two consecutive closers, and the answer is the fewest characters that can be inserted anywhere to balance it.

The official examples are a string where one opener is short a closer, a string that is already balanced because its opener is followed by two closers, and a string that needs an opener at the front and two closers at the end.

The lesson is that the counter survives the change of grammar with one adjustment: a closer is read together with the character after it. A pair of closers closes an opener, a lone closer needs one insertion, and a closer with no opener needs an opener in front of it. The total is the insertions plus twice the openers left.

The official statement is at https://leetcode.com/problems/minimum-insertions-to-balance-a-parentheses-string/ and the method name minInsertions follows the official template.

## Pick two: 1963 Minimum Number of Swaps to Make the String Balanced, Medium

A string of square brackets with equal numbers of each, and the answer is the fewest swaps of two positions that make it balanced.

The official examples are two closers before two openers fixed by one swap, four closers before four openers fixed by two, and a balanced pair that needs none.

The lesson is that one swap can fix two unmatched closers: a closer with nothing open is paired with an opener from the far end, and both stop being problems at once. So the answer is the count of unmatched closers halved and rounded up.

The official statement is at https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/ and the method name minSwaps follows the official template.

![Diagram: Two problems that repair a string](../diagrams/bc-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["1541 inserts characters"]
 A --> B["1963 swaps characters"]
 B --> C["Both repair the imbalance"]
```

</details>

## How the two fit the row

Both are the counter with a different thing being counted. 1541 counts insertions on a grammar where two closers belong to one opener, so the pass steps two characters at a time and every opener left costs twice as much. 1963 counts swaps on a string that is guaranteed to have the right totals, so the only thing left is the unmatched closers and a swap that clears two of them.

Neither needs a stack, and both are one pass with a constant number of counters.

## What to do

1. Write 1541 by reading a closer with the character after it, and check the three official examples by hand before running anything.
2. Write 1963 by counting the unmatched closers and halving the count upward, then repair the official example by hand and see the two closers one swap clears.
3. Change 1541 to the stack route, pushing an opener and popping two closers for it, and compare what the two versions report.
4. Change 1963 to try every pair of positions on the official examples, and say why a simulation finds more swaps than the count.
