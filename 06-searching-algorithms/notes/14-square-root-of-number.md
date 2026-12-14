# Search for an integer root without multiplying it

[Searching Algorithms](../README.md) | [Repository](../../README.md)

![Diagram: Find the last feasible integer](../diagrams/14-square-root-of-number.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["n = 27\nCandidate roots in increasing order"]
 B["1  2  3  4  5 are feasible\nTheir squares do not exceed 27"]
 C["6 and every larger value fail\nTheir squares exceed 27"]
 D["Boundary result is 5\nIt is a floor root, not an exact root"]
 A --> B
 B --> C
 C --> D
```

</details>

For 27, the answer is 5. The question is not asking for a decimal approximation to 5.196. It asks for the greatest integer r whose square does not exceed 27. That distinction changes the stopping condition. I cannot stop only when a square equals the input, because most nonnegative integers are not perfect squares.

The source maps this row to Binary Search on Integer Answer. There is no sorted input array. The candidates themselves are ordered integers, and the condition on those candidates changes once. This lesson handles every nonnegative signed Java long. Negative input throws IllegalArgumentException. A trace is optional and has a separate space cost.

## Read the boundary before writing the loop

Read [binary search](02-binary-search.md), [lower bound](05-lower-bound.md), [upper bound](06-upper-bound.md), [basic mathematics](../../03-basic-mathematics/README.md) and [complexity](../../02-time-and-space-complexity/README.md). Here n is the radicand, the number under the root. A feasible candidate r satisfies `r*r` <= n in mathematical integers. For nonnegative candidates, every smaller candidate is feasible too. Once a candidate fails, every larger candidate fails.

The floor root r is specified by `r*r` <= n < `(r+1)*(r+1)`. These are mathematical inequalities, not instructions to multiply arbitrary long values in Java. Zero and one return themselves before any division loop. Zero is a perfect square in the generic API. Official problem 367 instead restricts its input to positive ints, so its judge program does not need a zero-input branch.

## Start with a candidate-by-candidate baseline

Start root at zero. Test whether root+1 is feasible. Keep increasing while it is. The first failure leaves root at the greatest feasible value. The safe condition is root+1 <= n/(root+1). The divisor is always positive. The loop performs floor(sqrt(n)) successful increments and one final failed check, so its time is O(sqrt(n)+1), with constant auxiliary space.

That baseline is useful for small examples and independent comparison. At Long.MAX_VALUE it would need over three billion increments. The included demo does not run it on huge input. A linear algorithm's short source code does not make it cheap.

## Replace repeated increments with a boundary search

For n>=2, search the inclusive range [1,n/2+1]. It contains the floor root. The upper endpoint is deliberately allowed to be infeasible. Binary search does not need every candidate to be feasible. For even n=2k with k>=1, (k+1)^2>2k. For odd n=2k+1 with k>=1, (k+1)^2>2k+1. Therefore n/2+1 is above the real root for n>=2. Handling 0/1 separately avoids awkward exceptions to this bound.

Keep answer=0. A feasible middle is a candidate answer, but a larger feasible root may remain. Save middle and set low=middle+1. An infeasible middle rules out itself and every larger candidate, so set high=middle-1. Continue while low<=high. At termination the candidate interval is empty and answer is the last feasible candidate. The [dedicated pattern](../../patterns/searching-integer-root-boundary.md) gives the invariant and the overflow argument.

Use middle=low+(high-low)/2. The endpoints are nonnegative and ordered whenever the loop runs, so high-low cannot overflow. The initial high is at most 4611686018427387904. Incrementing a feasible middle is safe because a feasible root is at most 3037000499. Reducing an infeasible middle is safe because middle is positive. No n+1 sentinel is formed, even at Long.MAX_VALUE.

## Why division is the useful comparison

For n>=0 and middle>0, `middle*middle`<=n is equivalent to middle<=n/middle with integer division. If middle squared is within n, dividing leaves a quotient at least middle. If it exceeds n, the truncated quotient is below middle. The product itself never needs to exist in a long variable.

A cast after a product is too late. Writing (long)(`intValue*intValue`) does not repair the already-overflowed int multiplication. Widen an operand before multiplying when the widened product is proven to fit. Even long multiplication is unsafe for arbitrary long candidate roots. The generic floor search avoids multiplication completely.

## Four probes, not a decimal approximation

For n=27, the initial range is [1, 14]. Probe 7, quotient 3, so high becomes 6. Probe 3, quotient 9, save 3 and move low to 4. Probe 5, quotient 5, save 5 and move low to 6. Probe 6, quotient 4, so high becomes 5. Now low 6 exceeds high 5. Return 5.

The [worked example](../../worked-examples/integer-root-27-probes.md) gives the exact trace, including saved-answer changes and the long boundary. Do not mistake quotient equality for exact-square equality. For 10, candidate 3 equals 10/3, but the remainder is 1. The floor is 3 and the input is not a perfect square.

## Compiled implementation

This is the exact library file. Plain methods use constant auxiliary state. Trace stores its probe records, so it uses O(log(n+1)) extra space. Trace copies the list and exposes immutable records.

```java
package atlas.searching;

import java.util.ArrayList;
import java.util.List;

/** Integer answer search on nonnegative signed long values. */
public final class IntegerSquareRoot {
    private IntegerSquareRoot() { }
    public record Probe(long low, long high, long middle, long quotient,
                        boolean feasible) { }
    public record Trace(long root, List<Probe> probes) {
        public Trace { probes = List.copyOf(probes); }
    }

    /** O(sqrt(n) + 1) time. Teaching baseline, not suitable for huge values. */
    public static long linear(long n) {
        requireNonnegative(n);
        long root = 0;
        while (root + 1 <= n / (root + 1)) root++;
        return root;
    }

    /** O(log(n + 1)) time, O(1) auxiliary space, with no square multiplication. */
    public static long floor(long n) { return search(n, null); }

    /** Same search, but O(log(n + 1)) retained trace storage. */
    public static Trace trace(long n) {
        List<Probe> probes = new ArrayList<>();
        return new Trace(search(n, probes), probes);
    }

    private static long search(long n, List<Probe> probes) {
        requireNonnegative(n);
        if (n < 2) return n;
        long low = 1, high = n / 2 + 1, answer = 0;
        while (low <= high) {
            long middle = low + (high - low) / 2;
            long quotient = n / middle;
            boolean feasible = middle <= quotient;
            if (probes != null)
                probes.add(new Probe(low, high, middle, quotient, feasible));
            if (feasible) {
                answer = middle;
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return answer;
    }

    /** Zero is a perfect square. Negative values are outside this API's domain. */
    public static boolean isPerfectSquare(long n) {
        long root = floor(n);
        return root == 0 || (n / root == root && n % root == 0);
    }

    public static long ceiling(long n) {
        long root = floor(n);
        return root == 0 || (n / root == root && n % root == 0) ? root : root + 1;
    }

    /** Nonnegative int domain. O(sqrt(c) log(c + 1)) time, O(1) space. */
    public static boolean sumOfTwoSquaresBySearch(int c) {
        requireNonnegative(c);
        long limit = floor(c);
        for (long a = 0; a <= limit; a++) {
            if (isPerfectSquare(c - a * a)) return true;
        }
        return false;
    }

    /** Same int domain; ordered pair frontier reduces work to O(sqrt(c) + 1). */
    public static boolean sumOfTwoSquaresByPointers(int c) {
        requireNonnegative(c);
        long low = 0, high = floor(c);
        while (low <= high) {
            long sum = low * low + high * high;
            if (sum == c) return true;
            if (sum < c) low++;
            else high--;
        }
        return false;
    }

    private static void requireNonnegative(long n) {
        if (n < 0) throw new IllegalArgumentException("nonnegative value required");
    }
}
```

[Library file](../src/main/java/atlas/searching/IntegerSquareRoot.java) | [Runnable demo](../src/main/java/atlas/searching/IntegerSquareRootDemo.java) | [JUnit tests](../src/test/java/atlas/searching/IntegerSquareRootTest.java)

Run from the repository root with Java 17 or newer.

```sh
mvn -pl 06-searching-algorithms -am test
java -cp 06-searching-algorithms/target/classes atlas.searching.IntegerSquareRootDemo
```

The demo prints probes 7, 3, 5, 6 for 27, then floor 5, ceiling 6, false for square membership of 10, floor 3037000499 for Long.MAX_VALUE and true for the two-square sum 5.

## Complexity and what the model counts

Each iteration removes middle and roughly half the remaining candidates. The initial range has O(n+1) candidates, so the floor query takes O(log(n+1)) primitive arithmetic operations, constant auxiliary space and at most 63 probes over the supported signed-long domain. Zero and one take constant time. A fixed-width long bounds the actual running time, but logarithmic candidate-count analysis still explains why this beats incrementing the root.

Java primitive division is treated as constant time in this model. Arbitrary-precision arithmetic has a different bit cost. The tests use BigInteger.sqrt as an independent oracle, not as part of the implementation or as evidence that a BigInteger version would have the same primitive-operation cost.

## Variants change the result, not the ordering

For exact-square membership, find the floor root then check both quotient and remainder, with zero handled before division. For a ceiling root, return the floor unchanged for a perfect square, otherwise floor+1. That addition is safe even at Long.MAX_VALUE because the largest ceiling root is 3037000500. Neither variant returns a decimal root.

For a sum of two squares, enumerate a while `a*a`<=c and ask whether `c-a*a` is a perfect square. The provided public method restricts c to a nonnegative int. Its widened products fit long. It takes O(sqrt(c) log(c+1)+1) time and constant space. A two-pointer frontier is faster at O(sqrt(c)+1), because it reuses order between pairs instead of restarting a root search. Both are explained in the [comparison](../../comparisons/integer-root-floor-vs-square.md).

## Boundary cases and common mistakes

Check 0, 1, 2, the neighbors of every perfect square, the int limit and the long limit. Reject negative values rather than entering an undefined real-root search. Do not divide by a candidate initialized to zero. Do not use low=middle after a feasible lower midpoint, because a two-element range may never shrink. Do not return the first feasible midpoint. It only proves a lower bound, not maximality.

Math.sqrt is correctly rounded for its double argument. That is a different contract from the exact floor of an original long after conversion to double. A value just below a large square can round to that square as a double, and a cast may overestimate its integer root. Our integer proof avoids that conversion. It would also be wrong to say that every int-sized square product overflows long. The standalone int programs use long multiplication with a valid range proof.

## Practice and revision

The [practice set](../../problem-sets/integer-root-boundary.md) has verified 69 and 367 as Easy and 633 as Medium, with staged hints. The [separate solutions](../../solutions/integer-root-boundary.md) include complete independently runnable judge files. No unrelated Hard problem is added only to fill a label.

Before closing the note, explain why the predicate is monotone, why middle is positive, why a feasible middle must be retained as answer, and why the active interval strictly shrinks. The root is a boundary, not necessarily an exact match. The arithmetic condition must remain valid at the largest supported input.

## Interview questions with answers

Why can binary search work without a sorted array? The candidate answers are naturally ordered. The feasibility result is true for an initial prefix, then false. That one-way change is what the loop needs.

Why not return as soon as middle==n/middle? For a floor-root query, that can identify the floor. For a perfect-square question it is insufficient, because division truncates. With 10 and 3 the quotient is 3 but the remainder is 1. Keeping one common boundary loop makes the two result contracts easier to separate.

Why is ordinary Math.sqrt not the submitted solution? These problems ask us to implement the search and may forbid a built-in. More importantly, this generic method promises an exact result for all nonnegative long values, without a floating-point correction step.

Does the trace use constant space? No. The plain query does. A trace retains a logarithmic number of records and defensively copies its list. Reporting both methods as constant-space would hide the cost of the teaching output.

## Related material and sources

[Lower bound](05-lower-bound.md) locates the first passing candidate; [upper bound](06-upper-bound.md) gives another boundary transform. The later source row 06.15 and later mathematics/answer-search occurrences stay separate work. Source ledger records official statements, Java 17 API contracts and rejected unsafe claims from comparison material.
