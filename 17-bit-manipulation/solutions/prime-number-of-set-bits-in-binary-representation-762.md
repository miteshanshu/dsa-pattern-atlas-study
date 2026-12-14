[Bit Manipulation](../README.md) | [Repository root](../../README.md)

# 762. Prime Number of Set Bits in Binary Representation

## What the problem asks

Two ends of a range are given, and the question is how many values between them have a prime number of set bits.

The official contract is at https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/ and its examples answer `4` and `5`.

## Three hints, in order

- Count each value's set bits, and a table makes that one pass for the whole range.
- A value up to a million has at most twenty set bits, so the prime test is small.
- Test the count, not the value.

## The solution

```java
    public static int countPrimeSetBits(int left, int right) {
        if (left < 1 || right < left) {
            throw new IllegalArgumentException("bad range " + left + " " + right);
        }
        int[] counts = BitDpWalk.byHalving(right);
        int found = 0;
        for (int value = left; value <= right; value++) {
            if (PRIME[counts[value]]) {
                found++;
            }
        }
        return found;
    }
```

The table is built to the right end, because a value's count comes from a smaller value and the right end is the largest one asked about. The counting loop then starts at the left end, so the values before it are paid for once in the table and never again.

## What it costs

- One step per value up to the right end for the table, then one step per value in the range.
- One table of the right end's size.
- Constant work per value for the prime test, because the count is at most twenty.

## What the tests check

- Both official examples, a single value, and a two-value range.
- A range that starts below one, and a reversed range, both refused.
- The agreement with counting every value of the range and testing primality by trial division on three hundred random ranges.

![Diagram: build, keep, test, count](../diagrams/cb-solution-762.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
  A[Build the table to the right end] --> B[Keep values from the left end]
  B --> C[Test each count for primality]
  C --> D[Count the primes]
```

</details>
