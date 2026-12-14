# 1911. Maximum Alternating Subsequence Sum

## The statement

The alternating sum of a subsequence adds its values at even positions and subtracts the ones at odd positions. Return the largest alternating sum of any subsequence of the array.

## Hints

1. Write the alternating sum of a subsequence as its first value plus the differences between consecutive chosen values.
2. Then the choice is where to start and which rises to collect.
3. Add the first value in full, then every positive step.

## The solution

```java
    /** The largest alternating sum of any subsequence. */
    public static long maxAlternatingSum(int[] nums) {
        if (nums.length == 0) {
            return 0L;
        }
        long total = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                total += nums[i] - nums[i - 1];
            }
        }
        return total;
    }
```

## What it costs

One pass over the array and one running total, so the time is linear and the extra space is constant. The total is kept in a long because the statement allows values large enough to overflow an int when they are added.

## On the official examples

- `4, 2, 5, 3` gives 7: the best subsequence is 4, 2, 5, 3 itself, whose alternating sum is 4 minus 2 plus 5 minus 3.
- `5, 6, 7, 8` gives 8: take the single value 8, which is 5 plus three steps of one.
- `6, 2, 1, 2, 4, 5` gives 10: 6 plus the steps up from 1 to 2, 2 to 4 and 4 to 5.

The demo prints these as `q1911 first 7 brute 7`, `q1911 second 8 brute 8` and `q1911 third 10 brute 10`.

## Why the first value is counted in full

A subsequence starting at value v earns v for its first position and then the differences for the rest. The stock row earns only the differences, because a trade buys before it sells and the buy is paid for. Here there is no buy: the first value is a gain on its own, which is why this problem's answer is the stock profit plus the first chosen value, and why a rising series gives one more here than there.

The search over every subsequence confirms the reading on every small array, which is the check the row uses rather than trusting the algebra alone.

## Where to read next

- [Practice](../problem-sets/stp-practice.md)
- [The ledger](../worked-examples/stp-ledger.md)
- [Greedy by positive daily rises](../../patterns/stock-positive-rises-greedy.md)
- [Chapter 21](../README.md)

![Diagram: maximum alternating subsequence sum](../diagrams/stp-solution-1911.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Start with the first value] --> B[Walk the array once]
    B --> C[Add each positive step]
    C --> D[Skip each fall]
    D --> E[The total is the largest alternating sum]
```

</details>
