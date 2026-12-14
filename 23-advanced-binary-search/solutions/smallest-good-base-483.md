# 483. Smallest Good Base

## The statement

A number written as a string, and a base is good when the number written in that base is all ones. Return the smallest good base. The official examples are thirteen, which answers three because thirteen in base three is one one one, four thousand six hundred and eighty-one, which answers eight, and a quintillion, which answers the number one below it because two digits of ones is always the number itself.

## Hints

For a fixed number of ones the run of powers rises with the base, so the base that lands exactly on the number is a search rather than a scan. The number of ones can be anything from three up to about sixty, because two to the sixtieth is already past a quintillion.

## The solution

Run the number of ones down from its largest possible count. For each count, search the base: the smallest base is two, and the largest base worth testing is found by doubling until the run of ones passes the number. Binary search then finds the largest base whose run stays inside the number, and if that run is the number itself, this base is the answer for this count.

The last count that finds a base wins, because a longer run of ones needs a smaller base. If no count from three upwards lands exactly, the answer is the base with two digits of ones, which is the number minus one.

## The code

```java
    public static String smallestGoodBase(String n) {
        long value = Long.parseLong(n);
        for (int digits = 60; digits >= 3; digits--) {
            long base = baseFor(value, digits);
            if (base >= 2) {
                return Long.toString(base);
            }
        }
        return Long.toString(value - 1);
    }

    /** The base whose run of the given number of ones equals the value, or -1 when there is none. */
    static long baseFor(long value, int digits) {
        long low = 2;
        long high = 2;
        while (sumOf(high, digits, value) != -1) {
            if (high > value / 2) {
                return -1;
            }
            high *= 2;
        }
        while (low < high) {
            long mid = low + (high - low + 1) / 2;
            if (sumOf(mid, digits, value) != -1) {
                low = mid;
            } else {
                high = mid - 1;
            }
        }
        return sumOf(low, digits, value) == value ? low : -1;
    }
```

## What it costs

Each run of ones costs the number of ones, and each search costs a logarithmic number of runs over the bases, so one count costs the number of ones times the logarithm of the base. Sixty counts at the top end are cheap, because the longest runs are tried first and the search for each is over a range that shrinks fast.

## Why the search answers the exact question

The search finds the largest base whose run of ones stays inside the number. If that run is the number, the base is good, and it is the smallest good base for this count because any smaller base would give a shorter run and any larger one would pass the number. Running the counts from the largest down therefore finds the smallest base overall, since a smaller base needs more ones.

The doubling bound is what keeps the search honest: it never assumes a closed form for the largest base, which floating-point powers would round.

![Diagram: smallest good base](../diagrams/nr-solution-483.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Count of ones] --> B[Search the base]
    B --> C[Double until it passes]
    C --> D[Binary search the largest]
    D --> E{Run equals the number?}
    E -->|yes| F[Answer this base]
    E -->|no| G[Try one fewer one]
```

</details>

## Where to read next

- [The practice route](../problem-sets/nr-practice.md)
- [400. Nth Digit](nth-digit-400.md)
- [Nth root](../notes/13-nth-root.md)
- [Chapter 23](../README.md)
