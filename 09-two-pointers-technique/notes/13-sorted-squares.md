# Sorted squares: compare magnitudes, finish the suffix

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## The sign changes what sorted means

I start with `[-6,-2,0,3,5]`. Squaring in the same order gives `[36,4,0,9,25]`, which is not sorted. Negative values get closer to zero as we move right, so their squares get smaller. Nonnegative values have the opposite behavior. The input order is useful, but it is not already the output order.

The source technique is Compare Absolute Values from Both Ends. We need every occurrence, including both copies of a repeated value and both values in a pair such as `-3,3`. A set of squares answers a different question. We return a new array, preserve the input, and sort the transformed values, not their original signed values.

Read [merge frontiers](12-merge-two-sorted-arrays.md), array indexing and numeric ranges first. Endpoint selection and split merging solve the same transformation with different unfinished regions. Neither method sorts an arbitrary unsorted input without extra work.

## Start with a correct baseline

Square each value into a `long[]`, then sort that array. [squareThenSort](../src/main/java/atlas/twopointers/MagnitudeFrontiers.java) accepts unsorted input too. It keeps duplicates and never changes the caller's array. It takes O(n log(n+1)) sorting time in a general comparison-sort accounting, plus n transformations. Storage includes the n-element result and whatever the sorting implementation uses.

A presence table is not this baseline: it loses multiplicity. A priority queue can retain occurrences, but adds logarithmic queue work when the input order already gives the next candidate. Repeated front insertion into an array-backed sequence can shift a growing prefix, giving quadratic total movement.

## Why one endpoint is enough to retire

Let `left..right` be the unresolved sorted interval. Every value inside lies between its two endpoints. Its absolute value cannot exceed both endpoint magnitudes. If the interval lies entirely below zero, the left value has greatest magnitude. If it lies entirely above zero, the right value does. If it crosses zero, the greatest distance from zero is still at an endpoint.

Squaring preserves the order of nonnegative magnitudes. The larger endpoint magnitude therefore gives the largest remaining square. Put that square in the last free output slot, not the first. Move only the endpoint used. Both endpoint values still represent separate occurrences on a tie; this implementation takes the right one first. Their squared values are equal, so numeric output is unaffected. No record-stability guarantee is made.

Before each write, the suffix after `write` is sorted and contains exactly the largest squares already removed from the unresolved interval. Every unresolved square is at most the first value of that suffix when the suffix is nonempty. The next maximum belongs immediately before it. One endpoint retires and one output slot becomes final. Initially the suffix is empty. After n writes the unresolved interval is empty, so the whole output is sorted and complete.

## Trace the actual values

| Write slot | Endpoint magnitudes | Chosen original | Final suffix |
| --- | --- | --- | --- |
| 4 | 6 and 5 | -6 | 36 |
| 3 | 2 and 5 | 5 | 25,36 |
| 2 | 2 and 3 | 3 | 9,25,36 |
| 1 | 2 and 0 | -2 | 4,9,25,36 |
| 0 | 0 and 0 | 0 | 0,4,9,25,36 |

The middle occurrence is processed. Using `left < right` without a final meeting-point write would lose it. Empty input has no loop iterations. All-negative, all-nonnegative, all-zero and repeated-value arrays follow the same invariant.

## Arithmetic is part of correctness

The checked library accepts every Java int value. `Math.abs(Integer.MIN_VALUE)` is negative. Multiplying two ints can overflow before assignment to long. The code first widens the original value, then takes its magnitude or squares it. The greatest possible square is 4611686018427387904, so every int square fits in long. `50000*50000` does not fit int, despite a tutorial claim checked during research.

The official 977 constraints are smaller, so its existing native int implementation is valid under that problem's contract. Do not broaden that contract merely because the method accepts `int[]`. The general implementation and the native judge class deliberately have different output types.

## Run and inspect

[Core implementation](../src/main/java/atlas/twopointers/MagnitudeFrontiers.java), [demo](../src/main/java/atlas/twopointers/MagnitudeFrontiersDemo.java), [tests](../src/test/java/atlas/twopointers/MagnitudeFrontiersTest.java) and [minimal template](../templates/SortedMagnitudeTemplate.java) are separate files.

```sh
mvn -pl 09-two-pointers-technique -am clean verify
java -cp 09-two-pointers-technique/target/classes atlas.twopointers.MagnitudeFrontiersDemo
```

The endpoint loop performs exactly n magnitude comparisons and n output writes. The checked API also reads the input to validate nondecreasing order. Total time is Theta(n), result storage Theta(n), and workspace beyond the output is constant. Work counters exclude validation and allocation, so they are not elapsed-time measurements.

The [pattern](../patterns/endpoint-magnitude-order.md) gives the template and failure boundaries. The [worked ledger](../worked-examples/magnitude-ledger.md) contrasts emission with removal. The [comparison](../comparisons/magnitude-or-count.md) separates this from pair counting. Later PDF rows remain separate, even when a practice application uses another technique.

## Diagram

![Diagram: Sorted squares: compare magnitudes, finish the suffix](../diagrams/13-sorted-squares.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Sorted unresolved values<br/>-6 -2 0 3 5"] --> B["Magnitudes at ends<br/>6 versus 5"]
 B --> C["Choose -6<br/>write 36 in final slot"]
 C --> D["Unresolved -2 0 3 5<br/>final suffix 36"]
 D --> E["Choose 5 then 3 then-2 then 0"]
 E --> F["Sorted output<br/>0 4 9 25 36"]
```

</details>

[Diagram source](../diagrams/13-sorted-squares.mmd) | [Practice](../problem-sets/magnitude-practice.md)
