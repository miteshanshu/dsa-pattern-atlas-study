# 540. Single Element in a Sorted Array

## The statement

A sorted array is given in which every value appears exactly twice except one, and the answer is that single value. The array always has an odd length.

The official examples are one, one, two, three, three, four, four, eight, eight, which answers two, and three, three, seven, seven, ten, eleven, eleven, which answers ten.

## Hints

Do not look for a value. Look at where the pairs start. Before the single value, the pairs begin on even positions, and after it they begin on odd ones.

That change of parity is a boundary, and a boundary can be halved towards.

## The solution

Keep the midpoint on an even position by stepping it back one when it lands on an odd index. Then compare the value there with the next one. If they are equal the pair is whole, so the single value is to the right and the interval starts after the pair. If they differ the pair is broken, so the single value is at the midpoint or to its left.

```java
while (low < high) {
    int mid = low + (high - low) / 2;
    if (mid % 2 == 1) {
        mid--;
    }
    if (nums[mid] == nums[mid + 1]) {
        low = mid + 2;
    } else {
        high = mid;
    }
}
return nums[low];
```

## Why the parity test is exact

Before the single value every value sits in a pair that starts at an even index, because the array begins at index zero and pairs fill two positions at a time. After the single value every pair starts one place later, at an odd index. So a whole pair at an even midpoint means the midpoint is before the single value, and a broken pair means it is at or after it. The interval shrinks by at least one position every test, so the loop ends on the answer.

## What it costs

The interval halves, so the search costs a logarithm, and each test reads two values and does one parity check. The array is never counted and no value is looked up twice.

![Diagram: the parity halving](../diagrams/rs-solution-540.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[Middle index on an even position] --> B{Midpoint equals its next value?}
    B -->|yes| C[The pair is whole, go right]
    B -->|no| D[The single is here or left]
    C --> E[Interval shrinks by two]
    D --> E
```

</details>

## Where to read next

- [The practice route](../problem-sets/rs-practice.md)
- [34. Find First and Last Position](find-first-and-last-position-of-element-in-sorted-array-34.md)
- [Three questions on one array](../comparisons/rs-forms.md)
- [Chapter 23](../README.md)
