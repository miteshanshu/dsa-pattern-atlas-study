# Local Ordering: write only the constraints the answer needs

[Sorting chapter](../07-sorting-algorithms/README.md) | [Wave note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md) | [Repository](../README.md)

Sorted order compares a value with every value implied by transitivity. A wave only constrains neighboring directions. The distinction matters because I can satisfy the weaker rule in one pass instead of paying for a global sort. Local ordering is a way to model the target, not a promise that every local rule has a greedy solution.

For peak-first non-strict order, every even index is at least its existing neighbors. For valley-first order, every even index is at most those neighbors. Strict order replaces both relations with strict inequalities. These are different predicates. The input multiset is preserved, but records are not stable and original indices are not retained.

![Diagram: Contract choices](../07-sorting-algorithms/diagrams/wave-local-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent output contracts"]
 space
 B["Non-strict, any wave<br/>One adjacent-repair pass"]
 space
 C["Strict, duplicates allowed<br/>Separate small and large ranks"]
 space
 D["Fixed original ratings<br/>Change assignments, not the ratings"]
```

</details>

## Recognise the weaker target

If a question asks only for alternating neighboring values and permits any result, sorting is sufficient but unnecessary. If it asks whether an unchanged input is alternating, a validator is enough. If it asks for a subsequence or counts peaks, rearranging values can destroy the very object being measured. Read the requested mutation and objective before choosing the loop.

The runnable predicate `AlternatingOrder.isAlternating(values, evenPeaks, strict)` visits each edge once. It is `O(n)` time and `O(1)` space and accepts empty or singleton arrays vacuously. It does not establish multiset preservation by itself. Tests independently sort copies of before and after arrays to check ownership of every value. The complete class is in the [main note](../07-sorting-algorithms/notes/16-wave-zigzag-sorting.md#runnable-java-17).

## Strict rank separation

For `[1,5,1,1,6,4]`, sorted ranks give `[1,1,1 | 4,5,6]`. Read each half backward and alternate writes: valley 1, peak 6, valley 1, peak 5, valley 1, peak 4. Equal boundary values need separation, not another comparison operator in the greedy loop.

The sorted candidate has valleys in descending order, so each peak only needs to exceed the valley immediately on its left. Its right valley, if any, is no larger. Infeasibility is real: `[1,2,2]` cannot be valley-first strict because the repeated maximum would have to be a valley at one end without a larger adjacent peak. `[1,1,2]` can be `[1,2,1]`. Both pass a raw count-at-most-ceiling bound. The main note gives the ordered-matching necessity proof and the implementation checks the exact final predicate.

The virtual-index alternative visits odd slots first, putting large ranks into peaks before assigning small ranks to valleys. The mapping uses an odd modulus to traverse both parity groups without a collision. For length five it visits 1,3,0,2,4; for length six it visits 1,3,5,0,2,4. Randomized median selection is expected linear, worst quadratic. A private copy preserves failure atomically and costs linear space.

## Local does not mean independent

Candy has fixed ratings and must allocate an ordered label on both sides of every child. A rising run can propagate a minimum requirement through its entire length. A left pass establishes lower bounds from the left, a right pass adds the missing lower bounds from the right, and the maximum satisfies both. Swapping ratings would change the question. The [Hard transfer](../solutions/wave-candy-135.md) exists to show this boundary, not to pretend Candy is a wave-sorting problem.

For every proposed local algorithm, state its dependency graph, which already-satisfied constraints a change touches, and why those constraints survive. If they do not survive, use a second directional pass, a stronger rank construction, or another pattern. [Greedy Swapping](greedy-neighbor-swapping.md) supplies the exchange proof for the non-strict case. The [practice ladder](../07-sorting-algorithms/problem-sets/wave-practice.md) separates related contracts instead of merging them.


## Template implementation

This method matches the tested [AlternatingOrder class](../07-sorting-algorithms/src/main/java/atlas/sorting/AlternatingOrder.java) exactly. Its helpers and imports are defined in the full class included in the main note.

```java
    public static boolean isAlternating(int[] values, boolean evenPeaks, boolean strict) {
        Objects.requireNonNull(values, "values");
        for (int i = 1; i < values.length; i++) {
            boolean up = ((i & 1) == 1) != evenPeaks;
            if (up ? (strict ? values[i - 1] >= values[i] : values[i - 1] > values[i])
                    : (strict ? values[i - 1] <= values[i] : values[i - 1] < values[i])) return false;
        }
        return true;
    }
```
