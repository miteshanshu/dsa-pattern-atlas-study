# 2439. Minimize Maximum of Array

## The statement

An array of non-negative integers. In one operation, choose a position other than the first, take one unit from it, and add that unit to the position before it. After any number of operations, return the smallest possible value of the array's maximum. The official examples are three, seven, one, six, which answers five, and ten, one, which answers ten.

## Hints

No operation changes the sum of the first k values of the array, because a unit only ever moves from a position to the one before it, so a unit that leaves a prefix has already been counted inside it. That makes the average of every prefix a floor: the maximum can never be smaller than the average of the first k values, whatever k is chosen. The answer is the largest of those floors, rounded up, and the same answer falls out of a search over caps whose test walks the prefixes.

## The solution

Walk the array once, keeping the running sum and the number of values seen. After each value, the smallest integer the prefix allows is the running sum divided by the count, rounded up, and the answer is the largest of those. The search version tests a cap by walking the same prefixes and failing the first time a prefix average rounds up above the cap, then keeps the smallest cap that passes.

Both readings are in the row's class, and the tests check that they agree on the same arrays, which is the cheapest way to keep the two from drifting apart.

## What it costs

One pass, so the time is the length of the array and the extra space is constant. The sums are kept in a long, because a hundred thousand values of a thousand million each is far past what an int holds, and the rounding is done as sum plus count minus one over count rather than with floating point, which would be wrong at the boundary.

## Why the prefix test works

Every unit that reaches a prefix has to pass through it, and no unit ever leaves a prefix for a later position. So the sum of the first k values never changes, and the maximum after any number of operations is at least the average of that prefix. Pushing units leftwards from the end reaches exactly the largest of those averages, which is why the bound is not just a floor but the answer.

![Diagram: the array solution](../diagrams/ba-solution-2439.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The cap to test] --> B[Walk the prefixes]
    B --> C[Sum and length]
    C --> D{Average above cap?}
    D -->|yes| E[Cap too small]
    D -->|no| F[Cap holds]
    E --> G[Search above]
    F --> H[Search below]
```

</details>

## Where to read next

- [The practice route](../problem-sets/ba-practice.md)
- [2616. Minimize the Maximum Difference of Pairs](../solutions/minimize-the-maximum-difference-of-pairs-2616.md)
- [Book allocation](../notes/06-book-allocation.md)
- [Chapter 23](../README.md)
