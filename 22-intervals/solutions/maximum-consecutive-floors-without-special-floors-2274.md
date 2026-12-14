# 2274. Maximum Consecutive Floors Without Special Floors

## The statement

Alice has rented every floor from bottom to top, inclusive, and some floors are special. Return the largest number of consecutive floors that are not special.

## Hints

1. The special floors cut the rented range into gaps.
2. Sorting the special floors is what makes neighbouring gaps adjacent in the array.
3. The answer is the largest of the gaps, including the ones before the first special floor and after the last.

## The solution

```java
    /** The largest number of consecutive floors without a special floor. */
    public static int maxConsecutive(int bottom, int top, int[] special) {
        int[] sorted = special.clone();
        Arrays.sort(sorted);
        int best = 0;
        int previous = bottom - 1;
        for (int floor : sorted) {
            best = Math.max(best, floor - previous - 1);
            previous = floor;
        }
        best = Math.max(best, top - previous);
        return best;
    }
```

## What it costs

Sorting the special floors is O(k log k) for k special floors, and the pass after it is linear. The extra space is the sorted copy, which leaves the input alone.

## On the official examples

- Floors 2 to 9 with special floors 4 and 6 answer 3: the gaps are 2 to 3, 5 to 5 and 7 to 9, and the last is three floors.
- Floors 6 to 8 with special floors 7, 6 and 8 answer 0: every floor is special.

The demo prints these as `q2274 first 3 brute 3` and `q2274 second 0 brute 0`.

## Why the ends need care

The gaps before the first special floor and after the last are real gaps and are the ones most often forgotten. The code starts the previous special floor at bottom minus one and finishes with top minus the last special floor, which covers both ends without a special case.

## Where to read next

- [Practice](../problem-sets/srt-practice.md)
- [The ledger](../worked-examples/srt-ledger.md)
- [Interval sorting](../../patterns/interval-sorting.md)
- [Chapter 22](../README.md)

![Diagram: maximum consecutive floors without special floors](../diagrams/srt-solution-2274.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
    A[Sort the special floors] --> B[Measure the gap before the first]
    B --> C[Measure each gap between neighbours]
    C --> D[Measure the gap after the last]
    D --> E[Take the largest]
```

</details>
