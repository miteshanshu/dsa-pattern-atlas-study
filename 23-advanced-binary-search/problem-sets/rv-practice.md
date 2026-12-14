# The practice route

## What the pair is for

This row's technique is a real-valued answer found by halving. The two problems below carry it in the two shapes a reader will meet: a real answer whose test counts something, and a real answer whose test compares two candidate points. Between them they cover the stopping rule, the reported end, and the reason a real search cannot look for a match.

## 3453. Separate Squares I

The statement gives squares by their bottom-left corner and side length, allows them to overlap, and asks for the lowest horizontal line that leaves half the total area below it and half above it. Answers within ten to the minus five are accepted.

This is the row's shape exactly. The candidate is a height, the test is the area below the line at that height, and the area rises as the line rises, so the answers split into a failing run and a passing run with one boundary. The difference from the row's own lesson is what the test counts: stations become square units, and the count is a sum of clipped heights rather than a sum of divisions.

The problem is worth reading for its tolerance. The total area can reach a trillion square units, so the line has to be found to about a millionth of a unit while the areas themselves are enormous. A search that stops when the areas are equal never stops; a search that stops after a fixed count of halvings is exact to whatever the count buys.

## 1515. Best Position for a Service Centre

The statement gives customer positions in a plane and asks for the position of a service centre that minimises the sum of the Euclidean distances to every customer, again to within ten to the minus five.

The answer is a real number, and the search is over a real range, but the test is not a yes or no question: it compares the sum at two candidate positions and keeps the better side. The proof is convexity, not monotonicity, and the search narrows two ranges rather than one. That is why it is here: a reader who has just learned the monotone version will reach for it and find the discard rule is different.

The row's declaration: this problem's discard compares two interior points rather than testing a count, so it is the sibling of the row's technique and not the technique itself. It is included because the row's own technique has no free problem left that the atlas does not already carry.

## Why these two and not the obvious pair

The two problems that belong to this technique most directly are 774 Minimize Max Distance to Gas Station and 644 Maximum Average Subarray II. Both are premium-only: their official records return a paid flag with no statement attached, so neither can be read, and neither was used.

The free real-valued problems the atlas already carries are 786 K-th Smallest Prime Fraction and 1792 Maximum Average Pass Ratio, so both were already spent before this row. 69 Sqrt(x), 367, 633, 374 and 278 are all in the practice index too, which is how the atlas records a problem as spent.

So the pair was chosen by checking the index for absence rather than by picking the closest titles. Both problems below are absent from it, both are free, and both were read from their official records before any page was written. No online verdict is claimed for either.

![Diagram: the two practice shapes](../diagrams/rv-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[The row's search] --> B[3453: an area counts the test]
    A --> C[1515: two points are compared]
    B --> D[A monotone count, one range]
    C --> E[A convex sum, two ranges]
    D --> F[Both stop after a fixed count of halvings]
    E --> F
```

</details>

## Where to read next

- [3453. Separate Squares I](../solutions/separate-squares-i-3453.md)
- [1515. Best Position for a Service Centre](../solutions/best-position-for-a-service-centre-1515.md)
- [The row itself](../notes/19-minimise-maximum-distance.md)
- [Chapter 23](../README.md)
