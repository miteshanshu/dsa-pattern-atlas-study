# 400. Nth Digit

## The statement

A position in the infinite sequence of whole numbers written one after another, and the question asks for the digit at that position. The official examples are three, which answers three, and eleven, which answers zero because the eleventh digit belongs to the number ten.

## Hints

The digits written up to a number only grow as the number grows, so the number that covers the position is a search over the numbers rather than a scan. The digits written up to a number can be counted in one pass over the lengths.

## The solution

Search the numbers from one to the position itself, since the position is always covered by a number no larger than itself. The test counts the digits written by the numbers up to the candidate, which is a sum over the lengths: nine numbers of one digit, ninety of two, nine hundred of three, and so on, with the last length cut at the candidate.

The first number whose count reaches the position is the one that contains it. The position inside that number is the position minus the count before it, minus one, and the answer is that character of the number written as text.

## The code

```java
    public static int findNthDigit(int n) {
        long low = 1;
        long high = n;
        while (low < high) {
            long mid = low + (high - low) / 2;
            if (digitsUpTo(mid) >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        long number = low;
        long before = digitsUpTo(number - 1);
        int offset = (int) (n - before - 1);
        return Long.toString(number).charAt(offset) - '0';
    }
```

## What it costs

The test walks the lengths, of which there are at most ten for a position inside an int, and the search runs a logarithmic number of tests over the numbers, so the whole answer costs ten times the logarithm of the position. The counts are kept in a long, because the digits written up to two thousand million are far more than an int holds.

## Why the count answers the exact question

The count of digits up to a number is exactly the number of digits the sequence has written when it finishes that number, so the first number whose count reaches the position is the one the position falls inside. The count never falls as the number rises, which is what makes the search exact, and the subtraction that follows places the digit inside that one number.

![Diagram: nth digit](../diagrams/nr-solution-400.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The position] --> B[Search the number]
    B --> C[Count digits up to it]
    C --> D{Count reaches the position?}
    D -->|yes| E[Search lower]
    D -->|no| F[Search higher]
    E --> G[Subtract the digits before]
    F --> G
    G --> H[The digit inside it]
```

</details>

## Where to read next

- [The practice route](../problem-sets/nr-practice.md)
- [483. Smallest Good Base](smallest-good-base-483.md)
- [Nth root](../notes/13-nth-root.md)
- [Chapter 23](../README.md)
