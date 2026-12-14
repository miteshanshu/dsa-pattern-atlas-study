# 1201. Ugly Number III

## The statement

Three positive numbers and a rank. A number is called ugly when it is divisible by at least one of the three, and the question asks for the number of that rank in increasing order. The official examples are two, three and five with rank three, which answers four; two, three and four with rank four, which answers six; and two, eleven and thirteen with rank five, which answers ten.

## Hints

For a candidate value, the test asks how many numbers up to it are divisible by one of the three, and that count never falls as the candidate rises. The smallest value whose count reaches the rank is therefore a search.

## The solution

Count first, then search. The count up to a value is the sum of the three separate counts, minus the multiples of each pair, plus the multiples of all three, because a number divisible by two of the three is counted twice by the sum and has to be taken out once. The least common multiple of a pair is the step of the numbers divisible by both, so each of the seven terms is a division.

Then search the values from one up to the largest the statement allows, testing the count at the middle, moving down when it reaches the rank and up when it does not, and stopping on the smallest value whose count reaches the rank.

## The code

```java
    public static int nthUglyNumber(int n, int a, int b, int c) {
        if (n < 1 || a < 1 || b < 1 || c < 1) {
            return -1;
        }
        long low = 1;
        long high = 2_000_000_000L;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (countAt(mid, a, b, c) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }
```

## What it costs

One test costs a constant number of divisions, and the search runs a logarithmic number of tests over the range of values, so the whole answer costs the logarithm of that range. The counts are kept in a long, because a rank near a thousand million and values near two thousand million pass what an int holds once they are added.

## Why the count answers the exact question

The count is the size of a union, so it is the number of distinct ugly numbers up to the value, not a sum that double-counts. A value passes exactly when the rank is reached by then, the count never falls as the value rises, and the smallest value that reaches the rank is the number of that rank, because every ugly number below it is counted and it is itself the last one counted.

![Diagram: the multiple count](../diagrams/dv-solution-1201.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The value to test] --> B[Count the multiples]
    B --> C{Rank reached?}
    C -->|yes| D[Search lower]
    C -->|no| E[Search higher]
    D --> F[The value of that rank]
    E --> F
```

</details>

## Where to read next

- [The practice route](../problem-sets/dv-practice.md)
- [1283. Find the Smallest Divisor Given a Threshold](find-the-smallest-divisor-given-a-threshold-1283.md)
- [Smallest divisor given a threshold](../notes/12-smallest-divisor-given-threshold.md)
- [Chapter 23](../README.md)
