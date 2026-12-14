# The practice route

## The two problems

Both practice problems keep this row's cut and change what is cut, which is the point of the pair: one searches the peak of a mountain array and then one side of it, the other searches one argument of a function that rises in both.

## 1095. Find in Mountain Array

A mountain array rises to a single peak and then falls. The array cannot be read directly; it is reached through an interface that answers the value at an index and the length, and the question asks for the smallest index holding a target, or minus one.

The peak is found first, because the slope is a predicate that turns over exactly once: while the middle is below its neighbour the peak is to the right, and otherwise it is at or to the left. With the peak known, an ordinary binary search runs over the rising side, and only if that misses does a second search run over the falling side, where the comparison is turned around.

The official examples answer two and minus one: the target three is at index two in the first mountain and absent from the second.

## 1237. Find Positive Integer Solution for a Given Equation

A function of two positive integers is hidden, and it rises in both arguments. The question asks for every pair of positive integers that makes it equal a target.

For each first argument, the second is found by a binary search, because the function rises in it, so a value below the target moves the search up and a value above moves it down. The first argument itself is walked over its own range, and every pair that lands exactly is collected.

The official examples answer four pairs for a sum of five and two pairs for a product of five.

## Why these two

The first keeps the cut and moves it to a shape: the peak separates a rising side from a falling one, and the test is a comparison of neighbours rather than of a lower value with an upper one. The second keeps the walk and drops the arrays: the cut is an argument of a function, and the test is the function's value against the target.

Neither is a median, and that is deliberate: the cut is what the row teaches, and both problems show it surviving a change of object. The pair is a variation rather than two new shapes, and the row says so plainly.

![Diagram: the practice route](../diagrams/pt-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[1095: a mountain peak] --> B[Answers two and minus one]
    B --> C[1237: a function argument]
    C --> D[Answers four and two]
    D --> E[Both keep one cut]
```

</details>

## Where to read next

- [1095. Find in Mountain Array](../solutions/find-in-mountain-array-1095.md)
- [1237. Find Positive Integer Solution](../solutions/find-positive-integer-solution-for-a-given-equation-1237.md)
- [The ledger of cuts](../worked-examples/pt-ledger.md)
- [Median of two sorted arrays](../notes/14-median-of-two-sorted-arrays.md)
- [Chapter 23](../README.md)
