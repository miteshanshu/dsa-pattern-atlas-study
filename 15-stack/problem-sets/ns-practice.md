[Stack](../README.md) | [Repository root](../../README.md)

# Practice for the next smaller element row

## What the row already holds

The row's own question is the next smaller position for every position, and both routes for it are compiled here, so no practice slot is spent on the plain version. The two picks are the same stack used for a count and for a choice.

## Pick one: 3113 Find the Number of Subarrays Where Boundary Elements Are Maximum, Hard

An array of positive integers, and the answer is how many subarrays have both ends equal to the largest value inside them.

The official example is five values, one, four, three, three and two, with six such subarrays, and the statement lists them.

The lesson is that an increasing stack can keep, for each value still standing, how many equal values have been seen in a row with nothing larger between them. A larger value clears the stack, an equal value joins the run, and each position adds its run length to the total, because that is how many subarrays end there with the value as their largest and their boundary.

The official statement is at https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/ and the method name numberOfSubarrays follows the official template.

## Pick two: 1673 Find the Most Competitive Subsequence, Medium

An array and a length k, and the answer is the lexicographically smallest subsequence of that length.

The official examples are three, five, two and six with k of two giving two and six, and eight values with k of four giving two, three, three and four.

The lesson is an increasing stack of the chosen values with a length limit: a larger value on top is popped when a smaller one arrives, but only while enough values remain to still fill the subsequence. That limit is the one thing this row's own pass does not have.

The official statement is at https://leetcode.com/problems/find-the-most-competitive-subsequence/ and the method name mostCompetitive follows the official template.

![Diagram: Two problems, one stack](../diagrams/ns-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["3113 counts equal boundaries"]
 A --> B["1673 keeps the smallest choice"]
 B --> C["Both pop with a smaller value"]
```

</details>

## How the two fit the row

Both keep an increasing stack and both pop with a smaller arrival, which is this row's rule. 3113 pops everything smaller than the arriving value and then merges equal values into one run, because the answer counts subarrays rather than positions. 1673 pops larger values while a smaller one arrives, which is the same comparison seen from the other side, with a bound on how many pops it can afford.

## What to do

1. Write 3113 with a stack of value and run length, and check the official example by hand before running anything.
2. Write 1673 with a fixed size stack and the remaining-values condition, and check both official examples by hand.
3. Change 3113 to check every subarray against the statement's rule, and say why that is cubic.
4. Change 1673 to keep every subsequence of length k, and say why the number of them makes that unusable.

