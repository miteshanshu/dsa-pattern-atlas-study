[Stack](../README.md) | [Repository root](../../README.md)

# 2671. Frequency Tracker

## What the problem asks

A structure takes numbers one at a time, removes one copy of a number, and answers whether any number currently has a given frequency. Every call has to be cheap, so counting on demand is not allowed.

The official contract is at https://leetcode.com/problems/frequency-tracker/ and the examples answer `true` after two adds of the same number, `false` after an add and a delete, and `false` then `true` around a single add.

## Three hints, in order

- One map from number to count answers how many copies a number has.
- A second map from count to how many numbers have that count answers the frequency question without a scan.
- Every add or delete moves one number between two counts, so both maps change in the same two steps.

## The solution

`add` takes the number's old count, lowers the number of numbers with that count, raises the count, and raises the number of numbers with the new count. `deleteOne` does the mirror image and removes the number entirely when its count reaches zero. `hasFrequency` reads the second map.

```java
    public void add(int number) {
        int before = countOf.getOrDefault(number, 0);
        if (before > 0) {
            numbersWith.merge(before, -1, Integer::sum);
        }
        countOf.put(number, before + 1);
        numbersWith.merge(before + 1, 1, Integer::sum);
    }
```

## Complexity

Every operation is a constant number of map lookups, so the time is constant per call and the space is the number of distinct numbers.

## Where it goes wrong

- Scanning the counts on every frequency question, which is the cost the second map removes.
- Forgetting to lower the old count, which leaves numbers counted twice.
- Keeping a number with a count of zero in the first map, which then answers a frequency of zero as present.
- Deleting a number that was never added, which must be ignored rather than made negative.

![Diagram: two maps, one lookup](../diagrams/ms-solution-2671.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["One map counts numbers"]
 A --> B["One map counts the counts"]
 B --> C["A frequency is a lookup"]
```

</details>

