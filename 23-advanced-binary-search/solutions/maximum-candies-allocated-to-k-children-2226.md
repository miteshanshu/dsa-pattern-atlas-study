# 2226. Maximum Candies Allocated to K Children

![Diagram: the largest size that serves enough](../diagrams/bsa-solution-2226.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Each pile is split but never merged] --> B[Fix a pile size and count the children]
    B[Fix a pile size and count the children] --> C[A bigger size can only serve fewer]
    C[A bigger size can only serve fewer] --> D[Search the largest size that serves enough]
    D[Search the largest size that serves enough] --> E[Zero when the total is short]
```

</details>

## The statement

Piles of candies and a number of children. Each pile may be split into any number of smaller piles but two piles may never be merged, each child takes piles from one original pile only, and some piles may go unused. Return the largest number of candies every child can be given.

## Hints

1. The answer is a pile size, and it lies between one and the largest pile in the input.
2. A pile of a fixed size serves the count of whole piles of that size inside each pile, so the count falls as the size rises.
3. If the total is smaller than the number of children, no size works at all and the answer is zero.

## The solution

```java
    /** The most candies each of the k children can get when every pile is split but never merged. */
    public static int maximumCandies(int[] candies, long k) {
        long total = 0;
        int high = 0;
        for (int pile : candies) {
            total += pile;
            high = Math.max(high, pile);
        }
        if (total < k) {
            return 0;
        }
        int low = 1;
        int answer = 0;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (childrenServed(candies, mid) >= k) {
                answer = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return answer;
    }
```

## What it costs

One count per probe is one division per pile, so the cost is the piles times the probes, which is the piles times about thirty for any input inside the official limits. The space is a few numbers, and the piles are never copied.

## Why the count is the right test

A pile of size p can only be split into whole piles of size s, so it serves the floor of p over s children, and no arrangement of the candies can serve more children than that sum. A larger s can only lower every term, so the test passes for a size and for every smaller size, and the largest passing size is therefore a genuine answer rather than a lucky one. The zero case is the one place where the test passes nowhere, which is why the answer starts at zero and the search is skipped entirely when the total is short.

## Where to read next

- [The practice route](../problem-sets/bsa-practice.md)
- [The two directions and their sentinels](../explanations/bsa-directions.md)
- [Monotonic feasibility predicate](../../patterns/monotonic-feasibility-predicate.md)
