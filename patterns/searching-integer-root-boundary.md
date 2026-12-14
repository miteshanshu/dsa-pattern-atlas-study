# Keep the last feasible integer root

[Searching note](../06-searching-algorithms/notes/14-square-root-of-number.md) | [Repository](../README.md)

![Diagram: Keep the last feasible candidate](diagrams/searching-integer-root-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
 A["Probe positive middle
Compare middle with n / middle"]
 B["If feasible, save middle
Search larger candidates"]
 C["If infeasible, discard middle
Search smaller candidates"]
 D["Repeat until range is empty
Return last saved feasible value"]
 A ~~~ B
 B ~~~ C
 C ~~~ D
```

</details>

An integer-root query is an answer-space search. The candidates are nonnegative integers. For n=27 their squares pass through 25 and then 36. The answer is where feasibility ends, not where a stored array happens to contain a target.

## Recognition and preconditions

Use this pattern when the output is the largest integer r with `r*r`<=n. Inputs must be nonnegative and stable. The square function is increasing on nonnegative integers. Searching all signed roots would not give the same prefix predicate. A decimal approximation needs a precision/error contract instead and is not what this loop computes.

Zero and one return immediately. For n>=2, start low 1, high n/2+1 and answer 0. The upper endpoint fits signed long without n+1. See the [main note](../06-searching-algorithms/notes/14-square-root-of-number.md) for the even/odd proof that it bounds the root.

## The invariant I actually need

Before every loop test, answer is feasible. Every integer in [0,low) is feasible, and every integer above high is infeasible. If the greatest feasible root has already left the active interval, it is answer. Equivalently, the greatest feasible value is either answer or remains in [low,high]. The first prefix is just 0, and the initial upper bound lies above the root, so these statements hold at the start.

If middle<=n/middle, every candidate through middle is feasible. Save middle. Only a larger candidate can improve it, so low=middle+1 preserves the invariant. Otherwise every candidate from middle upward fails, so high=middle-1 preserves the invariant. The closed interval loses the midpoint on both branches. Its nonnegative length strictly decreases whenever it is nonempty. At termination there are no untested candidates and the invariant leaves answer as the greatest feasible value.

During a nonempty iteration low<=high, the known feasible prefix and infeasible suffix are disjoint. At termination low=high+1. The boundary has been found, and the saved answer equals low-1.

## Template implementation and arithmetic contract

```java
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
```

The divisor is positive, even when high becomes 0 after a failed probe. That update ends the loop rather than dividing by 0. For the supported n>=2, candidate 1 is always feasible anyway. high-low is safe while the loop runs. A feasible middle cannot approach Long.MAX_VALUE, so middle+1 is safe. No candidate square is evaluated.

The [actual Java file](../06-searching-algorithms/src/main/java/atlas/searching/IntegerSquareRoot.java) keeps this loop in one helper. Plain floor and traced floor therefore take the same probes. The trace changes retained memory, not the choice of candidates.

## A reusable trace and a failure case

For 27 the candidates are 7, 3, 5, 6 and the saved values are 0, 3, 5, 5. Returning 3 as soon as it passes would be wrong. For 10, 3 passes because 3<=10/3. That says the floor is at least 3. It does not say 10 is an exact square. Compare quotient and remainder after finding the boundary.

A first-infeasible search is another valid formulation. Its return is that boundary minus 1. An x+1 sentinel is safe when x is int and the endpoint is long, but it overflows if x itself can be Long.MAX_VALUE. Do not port bounds without porting their type proof.

## Cost, variants and alternatives

The range halves, so there are O(log(n+1)) primitive divisions and O(1) plain state. A retained trace costs O(log(n+1)) records. Linear root increments cost O(sqrt(n)+1). Integer Newton iteration can converge faster in iteration count, but it needs its own safe average, initial estimate and termination proof. It is an alternative, not an unexplained replacement for the source's Binary Search on Integer Answer.

Exact membership adds an equality check. Ceiling adds 1 only when the floor is not exact. For a residual square in 633, repeated root searches are correct but two pointers avoid repeated logarithmic work. Read [the worked trace](../worked-examples/integer-root-27-probes.md), [contract comparison](../comparisons/integer-root-floor-vs-square.md), [practice](../problem-sets/integer-root-boundary.md) and [solutions](../solutions/integer-root-boundary.md).
