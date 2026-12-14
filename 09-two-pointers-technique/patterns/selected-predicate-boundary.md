# Selected predicate boundary, consume one unknown occurrence

[Chapter](../README.md) | [Repository](../../README.md) | Source coverage

## Recognition and preconditions

Use this pattern when a binary test divides values into contiguous output groups, mutation is allowed and within-group order is not required. Examples include parity and threshold grouping. A fixed threshold makes the test consistent. Random access permits exchanging unknown cells at opposite ends.

The template trusts non-null input and valid half-open bounds. The [checked class](../src/main/java/atlas/twopointers/PartitionContracts.java) enforces those conditions before writing and adds counters. Direct comparison handles every signed int. Read the [source lesson](../notes/15-partition-array.md) and [earlier scan/write guide](../../patterns/partitioning.md) before comparing movements.

## Three regions prove the movement

At a loop test, [from,left) satisfies value<threshold, [left,right) is unknown and [right,to) does not satisfy it. Initially left=from,right=to. Both settled regions are empty. Bounds remain from<=left<=right<=to.

If the left unknown is true, advancing left extends the true region. If false, decrease right and exchange. Its destination joins the false suffix. The replacement came from the unknown interval, so left stays. With one false unknown left, the swap is with itself, but right still decreases safely.

The measure right-left decreases by exactly one in either branch. At zero, the selected range is settled. Exchanges preserve occurrence counts and touch only selected indices. These facts prove grouping, termination and outside ownership separately.

## Template implementation, standalone Java 17

This full Java 17 class matches [native source](../native/predicate-template/TwoWayTemplate.java). It returns the exclusive end of the true prefix, not a required key position.

```java
public final class TwoWayTemplate {
    // Non-null input, valid half-open bounds; no stability guarantee.
    public static int partition(int[] values, int from, int to, int threshold) {
        int left = from, right = to;
        while (left < right) {
            if (values[left] < threshold) left++;
            else {
                int saved = values[left];
                values[left] = values[--right];
                values[right] = saved;
            }
        }
        return left;
    }
}
```

## Follow a replacement that needs another test

Start [4,1,4,0,3,4], threshold 4, left=0,right=6. First swap 4 with the last 4, right=5. The new value at left is still false. Swap with 3: [3,1,4,0,4,4], right=4. Consume 3 and 1, left=2. Swap its 4 with 0: [3,1,0,4,4,4], right=3. Consume 0 and finish at boundary 3. Six tests classified six occurrences although index 0 was tested three times.

Advancing left after every swap skips replacements. On [1,1,0] with threshold 1, the first exchange gives [0,1,1]. If left also advances, the last false self swap can make left cross right. Returning left then reports two true values although only one exists. A grouped-looking array can hide an invalid returned boundary. Tests must verify that count certificate too.

## Costs and alternatives

For k cells there are exactly k tests and one swap call per false occurrence, including self swaps. Time is Theta(k+1), auxiliary space O(1). A classic two-scan predicate kernel can skip an already-correct false suffix and avoid some swaps. Its inner bounds need their own proof and its exact counters differ.

The [stable rotation baseline](../src/main/java/atlas/twopointers/PartitionContracts.java) inserts true values before the false region. It makes k classifications but can shift Theta(k^2) cells. A buffer gives stable linear output with linear storage. The earlier [DNF](../notes/14-dutch-national-flag.md) instead has three categories and four regions; it is not another phase of this binary template.

## Failure conditions and related patterns

A predicate that changes its answer invalidates settled regions. Concurrent mutation does too. Grouping evens before odds does not alternate them. Distinct values inside each group expose instability that equal scalar values hide. With threshold 3, track true values 1,2 and false values 9,8.

No-mutation sorted queries may use [opposite-end search](../notes/01-opposite-direction-two-pointers.md). Rank selection needs a pivot-aware cross-order relation. Stable records need an appropriate stable method. The [practice route](../problem-sets/partition-contract-practice.md) starts with parity and asks why a category boundary cannot directly drive pivot-final recursion.

![Diagram: selected predicate boundary](../diagrams/selected-predicate-boundary.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["At LOOP TEST<br/>true prefix | unknown | false suffix"] --> B["If left=right: STOP and return left<br/>Otherwise inspect values[left]"]
 B ~~~ C
 C["Choose exactly ONE branch<br/>TRUE: advance left<br/>OR FALSE: decrease right, exchange<br/>Leave left for unknown replacement"] --> D["Either branch consumes ONE unknown<br/>Return to LOOP TEST"]
```

</details>

[Editable diagram](../diagrams/selected-predicate-boundary.mmd) | [SVG](../diagrams/selected-predicate-boundary.svg)
