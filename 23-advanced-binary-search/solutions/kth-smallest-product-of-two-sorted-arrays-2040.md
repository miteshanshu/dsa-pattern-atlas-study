# 2040. Kth Smallest Product of Two Sorted Arrays

## The statement

Two sorted arrays are given, and the question asks for the k-th smallest product of one value from the first array and one from the second, counting repeats. Values may be negative. The official examples are two and five with three and four at k of two, which answers eight, minus four and minus two and zero and three with two and four at k of six, which answers zero, and minus two and minus one and zero and one and two with minus three and minus one and two and four and five at k of three, which answers minus six.

## Hints

There are too many pairs to build, but the products of one fixed value with a sorted array are sorted too, once the sign of that value is known. So a candidate product can be counted, and the count never falls as the candidate rises.

## The solution

Count the pairs at or below a candidate. For each value of the first array, search the second: when the value is positive the products rise along it, so the count is the first index whose product passes the candidate; when the value is negative the products fall, so the count is everything after the last index whose product passes it; and when the value is zero every product is zero, so the count is all of them or none.

Then search the candidate between minus ten to the tenth and plus ten to the tenth, which is the widest a product of two values up to a hundred thousand can be, and keep the smallest candidate whose count reaches k.

```java
    public static long kthSmallestProduct(int[] nums1, int[] nums2, long k) {
        long low = -10_000_000_000L;
        long high = 10_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countAtMost(nums1, nums2, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
```

## What it costs

Each test costs a binary search over the second array for every value of the first, so the lengths multiplied by the logarithm of the second, and the walk takes about thirty-five tests over the candidate range. The pairs are never built.

## Why the search answers the exact question

The count never falls as the candidate rises, because a larger candidate can only admit more pairs. So the candidates whose count reaches k form a suffix of the range, and the smallest of them is the k-th product: fewer than k products are below it and at least k are at most it.

The sign handling is where the row is won: a positive value multiplies a sorted array into a sorted one, and a negative value reverses it, so the same search runs with the comparison turned around.

![Diagram: the products count their pairs](../diagrams/kt-solution-2040.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Two sorted arrays] --> B[Guess a product]
    B --> C[Count pairs at or below]
    C --> D{Enough pairs?}
    D -->|yes| E[Search lower]
    D -->|no| F[Search higher]
```

</details>

## Where to read next

- [The practice route](../problem-sets/kt-practice.md)
- [668. Kth Smallest Number in Multiplication Table](../solutions/kth-smallest-number-in-multiplication-table-668.md)
- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
