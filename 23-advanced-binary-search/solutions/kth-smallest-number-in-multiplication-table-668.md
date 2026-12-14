# 668. Kth Smallest Number in Multiplication Table

## The statement

A table with m rows and n columns holds the product of its row number and its column number, and the question asks for the k-th smallest value in that table, counting repeats. The official examples are a three by three table at k of five, which answers three, and a two by three table at k of six, which answers six.

## Hints

The table is too large to build when both sides reach thirty thousand, but it is sorted along every row and every column. A candidate value can be tested by counting the cells at or below it, and that count never falls as the candidate rises.

## The solution

Count the cells at or below a candidate: row i holds the multiples of i, so it contributes the smaller of n and the candidate divided by i, and the rows are summed.

Then search the candidate. The smallest candidate whose count reaches k is the answer, because the count of a value that is smaller than the answer is below k and the count of the answer reaches it.

```java
    public static int findKthNumber(int m, int n, int k) {
        int low = 1;
        int high = m * n;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (countAtMost(m, n, mid) >= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
```

## What it costs

Each test costs one division per row, so m operations, and the walk takes a logarithmic number of tests over the range from one to m times n. The whole answer costs m times the logarithm of the table, and the table is never built.

## Why the search answers the exact question

The count never falls as the candidate rises, because raising the candidate can only add cells. So the candidates whose count reaches k form a suffix of the range, and the smallest of them is the k-th value: every value below it appears at most k minus one times in total, and it appears enough times to reach k.

![Diagram: the table counts its cells](../diagrams/kt-solution-668.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The table] --> B[Guess a value]
    B --> C[Count cells at or below]
    C --> D{Enough cells?}
    D -->|yes| E[Search lower]
    D -->|no| F[Search higher]
```

</details>

## Where to read next

- [The practice route](../problem-sets/kt-practice.md)
- [2040. Kth Smallest Product of Two Sorted Arrays](../solutions/kth-smallest-product-of-two-sorted-arrays-2040.md)
- [Kth element of two sorted arrays](../notes/15-kth-element-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
