# The practice route

## The two problems

Both practice problems keep the row's search over a candidate and change what the test runs over, which is the point of the pair: one counts window sums, and the other replaces the count with a walk to the far corner.

## 1508. Range Sum of Sorted Subarray Sums

An array of positive integers is given, and the sums of all its non-empty subarrays are sorted. The question asks for the sum of the numbers from one index to another in that sorted list, modulo a fixed number.

A candidate is tested by counting the window sums at or below it, and because every value is positive the window can be shrunk from its left end and never has to grow back, so one pass counts and sums them. The answer is two searches: the sum of the smallest right sums minus the sum of the smallest left minus one, with the arithmetic done modulo the statement's modulus.

The official examples answer thirteen, six and fifty on the array of one, two, three and four.

## 2812. Find the Safest Path in a Grid

A grid of empty cells and thieves is given. The safeness of a path is the smallest distance from any cell of the path to any thief, and the question asks for the largest safeness of a path from the top left corner to the bottom right.

The distances are read first, by a walk that starts at every thief at once and spreads outwards. Then a candidate safeness is tested by a walk from the corner that steps only into cells whose distance is at least the candidate, and the answer is the largest candidate that still reaches the far corner.

The official examples answer zero for a grid whose corners are thieves, and two for the other two grids.

## Why these two

The first keeps the counting test and moves it to a new object, which is the row's own subject. The second changes the test to a reachability walk, which is a contrast rather than a new count, and it is the same contrast the chapter used at row 23.11 with 1631. Repeating that contrast across two rows rather than inside one is deliberate, and the two solution pages point at each other so the second meeting is deliberate.

![Diagram: The practice route](../diagrams/km-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
graph TD
    A[1508: subarray sums] --> B[Slide a window]
    B --> C[Count and add]
    C --> D[2812: grid safeness]
    D --> E[Spread from thieves]
    E --> F[Walk the safe cells]
```

</details>

## Where to read next

- [1508. Range Sum of Sorted Subarray Sums](../solutions/range-sum-of-sorted-subarray-sums-1508.md)
- [2812. Find the Safest Path in a Grid](../solutions/find-the-safest-path-in-a-grid-2812.md)
- [The ledger of counts](../worked-examples/km-ledger.md)
- [Kth smallest in a sorted matrix](../notes/16-kth-smallest-in-sorted-matrix.md)
- [Chapter 23](../README.md)
