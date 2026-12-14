# Running sum over a fixed width

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/01-fixed-size-sliding-window.md)

## Replace two contributions, not the whole block

A running sum is useful when every candidate is a consecutive block of the same width. I retain the sum of the current block. Moving right removes its leftmost contribution and adds one new contribution. The common positions keep their contribution without being read again for that answer.

For [8,-4,7,2] and k=2, rebuilding gives sums 4,3,9. Starting at 4, subtract 8 and add 7 to reach 3. Then subtract -4 and add 2 to reach 9. Removing a negative number increases the sum, which is correct. The geometry does not depend on value signs.

## Recognition and preconditions

The words exactly k consecutive values, every k days, or a fixed-length average are clues. I still check contiguity, positive width and whether the outgoing value is available. An input array supplies it directly. A stream needs saved expiry order. Arbitrary reordered choices or arbitrary query ranges need different handling.

All int values fit this lesson's long sum. Even the largest Java int-array length multiplied by the largest absolute int value stays below the long range. The scan never sums more than k live int contributions. Subtracting the outgoing term first also keeps the intermediate value equal to a sum over k-1 live positions.

## Baseline and template

For m=n-k+1 fitting windows, rebuilding costs Theta(m&#42;k) additions and O(1) working state plus O(m) output. The [standalone WindowSums](../native/fixed-window-template/WindowSums.java) is the complete rolling template, including validation and empty-result rules. The [core](../src/main/java/atlas/window/FixedWindow.java) supplies both rolling and recomputed versions so their outputs can be compared directly.

The order is build, observe, remove, add, observe. A first-window sum of zero is valid; it is not a marker for uninitialized state. Width 1 still follows the same rule, with an empty overlap. Width n has initialization and one observation but no slide.

## Template implementation

This is the complete separately compiled scalar template. The [frequency companion](fixed-frequency-updates.md) derives occurrence updates for the same boundary move.

```java
import java.util.Objects;

public final class WindowSums {
    private WindowSums() { }
    public static long[] sums(int[] values, int width) {
        Objects.requireNonNull(values, "values");
        if (width <= 0) throw new IllegalArgumentException("width must be positive");
        if (width > values.length) return new long[0];
        long[] answer = new long[values.length - width + 1];
        long sum = 0;
        for (int i = 0; i < width; i++) sum += values[i];
        answer[0] = sum;
        for (int right = width; right < values.length; right++) {
            sum -= values[right - width];
            sum += values[right];
            answer[right - width + 1] = sum;
        }
        return answer;
    }
}
```

## State proof and enumeration

The invariant is that the total equals the sum of exactly the current half-open interval. Initialization adds each member of [0,k) once. A slide removes the old left occurrence and adds the new right occurrence, preserving every common contribution. Thus the invariant holds for the next interval. Starts advance by one through n-k, so each legal interval appears exactly once.

For a maximum average, every candidate has the same positive denominator k. Comparing sums therefore preserves average order. Choose the best integer sum and divide once using floating point. For an average threshold, multiply the threshold by k in a widened type and compare integers. These are different reductions over the same sum states.

## Numerical failure that a long assignment does not fix

Take outgoing Integer.MIN_VALUE and incoming Integer.MAX_VALUE with width 1. The true change is 4,294,967,295. An int expression `incoming - outgoing` wraps before being added to a long. Separate `sum -= outgoing` and `sum += incoming` use the long accumulator during each operation. Casting one subtraction operand to long is another valid fix, but the checked code uses separate statements to make the state change explicit.

A division between integers truncates before a double receives it. Native 643 uses `(double) best / k`. Native 1343 instead uses `sum >= (long) k * threshold`; there is no need to introduce rounding at all. Do not multiply two ints first and cast the already-overflowed product afterward.

## Costs and alternatives

Building k items and sliding n-k times gives Theta(n) time for fitting width, including k=n. Returning all m sums needs O(m) result space; the numeric scan itself is constant space. A maximum-only scan can avoid that output sequence, as the separate [643 solution](../solutions/average-643.md) does.

Prefix sums keep O(n) reusable precomputed totals and answer arbitrary static ranges in O(1) each. They are useful when query positions do not arrive as adjacent windows. A rolling sum avoids storing all prefixes when only this one sequential width is needed. A streaming sum adds O(k) expiry storage unless an outside source supplies outgoing values.

## Mistakes, variants and practice

A max scalar is not a sum: subtracting an expired maximum does not produce the next maximum. A product also needs special handling for zeros and arithmetic semantics, so a sum loop is not a universal aggregate loop. Floating-point running averages have rounding behavior that this int-to-long contract avoids.

Use [643](../solutions/average-643.md) for a signed maximum average and [1343](../solutions/average-threshold-1343.md) for an exact threshold count. [2461](../solutions/distinct-sum-2461.md) adds a frequency condition. The [worked ledger](../worked-examples/fixed-window-ledger.md) traces all sum changes alongside frequencies.

For revision, derive the outgoing index from the old interval instead of memorizing it. State where widening occurs. Count initialization and slides separately. Then explain why the first and last blocks are included.

## Visual reasoning

![Diagram: Running sum over a fixed width](../diagrams/fixed-running-sum.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Old block [8,-4]<br/>sum 4"] --> B["Subtract outgoing 8<br/>shared sum -4"]
 B --> C["Add incoming 7<br/>new sum 3"]
 C --> D["New block [-4,7]<br/>one step right"]
 D --> E["Subtract -4, add 2<br/>sum 9 for [7,2]"]
```

</details>

[Editable diagram](../diagrams/fixed-running-sum.mmd).
