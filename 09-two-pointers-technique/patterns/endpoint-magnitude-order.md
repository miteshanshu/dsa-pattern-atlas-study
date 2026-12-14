# Endpoint magnitude order

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Recognition and contract

Use this when the input is sorted on a line and the next output extremum can be proved to lie at one of the unresolved ends. Sorted squares are one example. Sorted distances from a fixed target have the same endpoint-maximum property, provided subtraction is safe. A transformation with an interior peak need not have its maximum at an endpoint.

The standalone template requires non-null, nondecreasing int input. It returns fresh long output without validation or mutation. The checked [MagnitudeFrontiers](../src/main/java/atlas/twopointers/MagnitudeFrontiers.java) validates order and rejects an unsorted input. It throws NullPointerException for null. It accepts empty input. These contracts are intentional, not hidden defensive work in a claimed constant-time operation.

## State and movement

`left..right` holds the original occurrences not yet emitted. `out[write+1..n)` holds a sorted final suffix. Exactly one original occurrence and one destination slot disappear per step. When two magnitudes match, choose either for numeric squares, but still process the other occurrence later. The template chooses right. Comparing endpoint values directly fails on negative input because signed order differs from magnitude order.

The endpoint maximum proof has two parts. First, all unresolved values lie within the endpoint interval, so none has greater distance from zero than both ends. Second, squaring a nonnegative magnitude preserves its order. Without both statements, pointer movement is a guess.

## Template implementation

```java
/** Non-null, nondecreasing int input. Fresh output, no mutation, all int squares fit long. */
public final class SortedMagnitudeTemplate {
    private SortedMagnitudeTemplate() {}
    public static long[] squares(int[] values) {
        long[] out = new long[values.length];
        int left = 0, right = values.length - 1;
        for (int write = out.length - 1; write >= 0; write--) {
            long a = Math.abs((long) values[left]);
            long b = Math.abs((long) values[right]);
            long chosen = a > b ? values[left++] : values[right--];
            out[write] = chosen * chosen;
        }
        return out;
    }
}
```

[Standalone source](../templates/SortedMagnitudeTemplate.java) compiles separately with Java 17. The proof is the same as the checked method, but the template trusts its preconditions. Changing it to use long input would require a new arithmetic contract: arbitrary long squares do not fit long.

## Alternatives and variants

Split at the first nonnegative value. Walk left through the negative side and right through the nonnegative side. Those two square streams are increasing, so emit the smaller next square at the front. This is [splitMerge](../src/main/java/atlas/twopointers/MagnitudeFrontiers.java). It needs no copied sublists, but does need a split scan and two tail-draining loops. It takes Theta(n) time, n result cells, constant workspace and at most n-1 competing-stream comparisons.

Endpoint selection instead needs no split and chooses maxima for the back. These are alternatives, not stages of one algorithm. Square-and-sort handles unsorted input directly. For a general transform, first prove where its extrema lie. A convex quadratic has endpoint maxima, but coefficients, overflow and a concave case change the implementation. This lesson does not claim to solve every transformation.

## Where the pattern fails

For unsorted `[2,-3,1]`, repeatedly taking endpoint maxima can produce `[1,9,4]`, which is wrong. The largest square 9 is initially hidden inside. A checked call rejects that input. A same-array backward write can overwrite a value still needed: with `[-4,-1,3]`, writing 16 over 3 destroys an unresolved candidate. Output allocation is doing real work for safety, not incidental decoration.

A set or presence table loses duplicate squares. Front insertion can hide quadratic shifts. An int absolute-value comparison is not safe for full-int input. Equality does not permit moving both pointers with only one write. Always account for each occurrence.

## Cost and related work

The template takes n iterations, Theta(n) time, Theta(n) output cells and constant extra workspace. Validation adds another linear pass in the checked API. The result array is mutable and belongs to the caller; modifying it does not change input or future outputs. No immutable-snapshot wrapper is implied by the Output record.

Use the [earlier merge lesson](../notes/12-merge-two-sorted-arrays.md) to compare independent sorted streams. Practice 977 emits all squares. Practice 658 keeps only k closest values, so it retires a farthest endpoint without emitting it. Practice 719 counts pair distances with a moving left boundary and binary search, a different invariant.

## Diagram

![Diagram: Endpoint magnitude order](../diagrams/endpoint-magnitude-order.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Unresolved interval<br/>left through right"] --> B["Every interior magnitude<br/>bounded by an endpoint"]
 B --> C["Maximum square<br/>belongs at write"]
 C --> D["One endpoint retires<br/>one slot becomes final"]
 D --> E["Sorted completed suffix<br/>all occurrences retained"]
```

</details>

[Diagram source](../diagrams/endpoint-magnitude-order.mmd) | [Practice](../problem-sets/magnitude-practice.md)
