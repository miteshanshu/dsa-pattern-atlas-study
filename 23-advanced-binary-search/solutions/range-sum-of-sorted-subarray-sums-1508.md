# 1508. Range Sum of Sorted Subarray Sums

## The statement

An array of n positive integers is given. Every non-empty subarray sum is computed and the sums are sorted, and the question asks for the sum of the numbers from index left to index right of that sorted list, indexed from one, modulo ten to the ninth plus seven. The official examples on the array of one, two, three and four answer thirteen for the first five sums, six for the third and fourth, and fifty for all ten.

## Hints

The sorted list is too long to build once n reaches a thousand, since it holds half a million numbers. But the sums of a window can be counted and added without being listed, if the values are positive: a window that is too large can be shrunk from its left end, and a window that fits can be extended at its right end.

## The solution

Count the window sums at or below a candidate in one pass. Every value is positive, so the left end only ever moves right, and the sums of the windows that end at a position are read from prefix sums rather than added one by one.

Then search the candidate. The smallest candidate whose count reaches a number is the value at that position of the sorted list, and the sum of everything at or below it is known from the same pass, so the sum of the first count sums is the pass's sum minus the repeats of the boundary value.

Ask twice: the first right sums minus the first left minus one sums is the range the problem wants.

```java
    public static int rangeSum(int[] nums, int n, int left, int right) {
        long upToRight = sumOfSmallest(nums, right);
        long upToLeft = sumOfSmallest(nums, left - 1);
        return (int) (((upToRight - upToLeft) % MOD + MOD) % MOD);
    }
```

## What it costs

The count pass is linear in n, and the search runs a logarithmic number of passes over the range of sums, so each of the two searches costs n times the logarithm of the total. The sorted list is never built, and the arithmetic stays inside a long until the final modulus.

## Why the search answers the exact question

The count never falls as the candidate rises, because a larger candidate can only admit more windows. So the candidates whose count reaches a position form a suffix of the range, and the smallest of them is the value at that position. The sum of the sums at or below it comes from the same window pass, and subtracting the repeats of the boundary value leaves exactly the sums below it, which is what the two searches combine into a range.

![Diagram: range sum of sorted subarray sums](../diagrams/km-solution-1508.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Positive array] --> B[Guess a sum]
    B --> C[Slide a window]
    C --> D[Count and add]
    D --> E{Enough windows?}
    E -->|yes| F[Search lower]
    E -->|no| G[Search higher]
```

</details>

## Where to read next

- [The practice route](../problem-sets/km-practice.md)
- [2812. Find the Safest Path in a Grid](find-the-safest-path-in-a-grid-2812.md)
- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [Chapter 23](../README.md)
