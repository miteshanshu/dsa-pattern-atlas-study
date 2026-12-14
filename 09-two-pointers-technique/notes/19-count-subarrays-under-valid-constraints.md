# Count Subarrays Under Valid Constraints

[Chapter](../README.md) | [Repository](../../README.md) | [Main note](../notes/19-count-subarrays-under-valid-constraints.md)

## Count a family, not one best window

A valid window can stand for several answers. If the current range is [left,right] and every suffix of that range is valid, its right endpoint has right-left+1 valid starting positions. Adding that number after each expansion counts all valid nonempty subarrays. Taking the maximum length would answer a different question.

I start by asking what a valid start looks like for one fixed right endpoint. For nonnegative values and a sum budget, dropping values from the left cannot increase the sum. Once a start is valid, every later start is valid too. The valid starts are a suffix of the available start positions. One boundary can describe the whole family without listing its members.

This is the sliding two-pointer pattern mapped to source row 09.19. Both endpoints move forward. They are not opposite-end pair pointers, and the left cursor is not a read/write compaction position. The next [pair-difference row](../README.md) remains a separate lesson. The later sliding-window topic also remains separate; recognising one counting pattern does not complete those source entries.

## Prerequisites and the question to ask first

Read [same-direction pointers](02-same-direction-two-pointers.md), [array traversal](../../04-arrays/README.md) and [hashing](../../08-hashing/README.md). Know that a subarray is contiguous and identified by its indices. Equal-valued ranges at different positions are different subarrays. A subsequence may skip positions and cannot be counted by this endpoint formula.

Before choosing this pattern, establish both facts:

- Shrinking a valid range from the left keeps it valid. Then valid starts at a fixed right endpoint form a suffix.
- Extending an invalid range to the right keeps it invalid. Then a start discarded earlier can never become useful later.

The first fact justifies the contribution. The second justifies never moving left backward. Efficient insertion and removal of the tracked state are also needed. A predicate being easy to evaluate is not enough. The [pattern proof](../patterns/valid-suffix-contribution.md) separates these obligations.

## Brute force without hiding another factor

Choose each left endpoint, set a running sum to zero, and extend right one position at a time. Test the new sum after every extension. There are n(n+1)/2 nonempty ranges, and updating the running sum costs constant time, so this version takes O(n squared) time and O(1) auxiliary space. Recomputing the entire sum for each pair would instead take O(n cubed). Neither version needs to allocate every subarray.

[quadraticSumAtMost](../src/main/java/atlas/twopointers/ValidSuffixCount.java) is deliberately independent of the pointer boundary. It is useful on small inputs and as a reference check. It validates nonnegative input just like the faster public method, but does not break early or use the optimized loop's boundary to decide which ranges exist.

## Replace repeated enumeration with a boundary

For sum at most budget, first validate all values are nonnegative. Expand right and add its value. While the sum is too large and the window is nonempty, subtract values[left] and increment left. Now either there is a largest valid suffix or there are no nonempty valid ranges ending here. For a nonnegative budget, add right-left+1. The empty case has left=right+1 and contributes zero.

Each right advances exactly once per input value. Each left advances at most n times across the entire scan, not n times for every right. Adding their movements gives O(n), even though the implementation contains a while inside a for. The checked domain pass is another O(n) scan. Normal query space stays O(1); a retained trace has different costs.

## A dry run where zero matters

Use [0,2,0,3] with budget 2. At right 0, the sum is zero and one range is valid. At right 1, both [0,2] and [2] qualify, so add two. At right 2, add three: [0,2,0], [2,0] and [0]. At right 3, the incoming 3 forces every value out, including the 3 itself. Add zero. The total is 1+2+3+0=6. The [complete boundary ledger](../worked-examples/zero-budget-boundaries.md) follows the actual compiled output and identifies all six ranges.

The zeros are not a special patch. Nonnegative sums are monotone even when they stay equal. A budget of zero can admit many nonempty all-zero ranges. A negative budget admits no nonempty range, because every sum is at least zero. Do not copy a distinct-count helper's budget<=0 guard into a sum helper.

## Runnable implementations and deliberate contracts

[ValidSuffixCount](../src/main/java/atlas/twopointers/ValidSuffixCount.java) provides sumAtMost, sumExactly, a quadratic sum baseline, a bounded immutable trace, positive-integer productBelow and positive-integer scoreBelow. All checked methods reject null. Sum methods reject any negative value. Product and score methods reject zero as well as negatives, even when the threshold would make the answer zero. No method writes to the array. The caller must keep the array stable during the call.

The [contract explanation](../explanations/valid-suffix-contract.md) includes the complete compiled core and its arithmetic proof. The [pattern page](../patterns/valid-suffix-contribution.md) includes an independent standalone sum template with trusted preconditions. It is not a generic callback accepting any validity predicate. The arithmetic operations and domain assumptions are part of why it works.

## Exact counts, products and scores

For an integer-valued statistic, the ranges whose statistic equals k are those counted by atMost(k) but not atMost(k-1). For nonnegative sums, both counts have valid forward boundaries. For binary arrays this gives an exact-sum route. With signed values, the set identity is still true, but this linear sum helper is not a correct way to compute its two sides.

Positive integer products fit the same suffix reasoning because every factor is at least one. A zero destroys that argument, and a positive fraction below one can make extension decrease a product. The generalized product core checks the bound before multiplication, while [native 713](../solutions/positive-product-713.md) relies on the official smaller numeric limits. A long variable alone is not an overflow proof.

A positive score defined as sum times length also increases under extension and decreases under shrinking. [Native 2302](../solutions/positive-score-2302.md) shows that application. The generalized core compares by division rather than forming a potentially overflowing score. These are different state formulas using the same endpoint-count proof, not consecutive phases of one algorithm.

## Failure cases and common mistakes

With signed values, a valid range can have an invalid suffix. For [-3,4] and budget 2, the complete range is valid but suffix [4] is not. A discarded start can also return: for [4,-3] and budget 2, start 0 is invalid at right 0 and valid at right 1. These examples defeat suffix closure and invalid-extension closure respectively. Do not repair them with an extra condition and keep the same formula.

Adding the contribution before shrinking counts invalid starts. Counting only one per endpoint loses valid suffixes. Subtracting values[right] instead of values[left] corrupts state. Removing an outgoing map key while another copy remains corrupts distinct counts. Using int for the total fails once the count exceeds about 2.1 billion. Changing strict product or score bounds to non-strict ones changes the problem.

## Practice, revision and interview checks

Start with Medium [Subarray Product Less Than K](https://leetcode.com/problems/subarray-product-less-than-k/), then Hard [Count Subarrays With Score Less Than K](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/). The [practice route](../problem-sets/valid-suffix-practice.md) keeps hints separate from the original solutions. No unrelated Easy problem fills a difficulty label.

For revision, prove why every accepted starting position is present and why every discarded one stays discarded. Explain why the nested loop is linear, why zero budget differs between sums and distinct values, and why exact counts need two boundaries or two passes. Which state changes if the rule becomes product instead of sum? What fails when zeros enter the product input? Why can native multiplication be safe while a broader reusable API needs a division guard? What does a diagnostic trace retain that a normal count does not?


## Visual reasoning

![Diagram: Count Subarrays Under Valid Constraints](../diagrams/19-count-subarrays-under-valid-constraints.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Expand right and update state] --> B{Current nonempty range invalid?}
 B -->|yes| C[Remove value at left
Advance left]
 C --> B
 B -->|no or empty| D[Valid nonempty starts form one suffix]
 D --> E[Add number of starts
right minus left plus one]
 E --> F[Continue with next right endpoint]
```

</details>
