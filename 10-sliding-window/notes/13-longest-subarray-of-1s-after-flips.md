# Longest Subarray of 1s After Flips

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Count what prevents the answer

I want the longest contiguous part that can become all ones after changing at most k individual zeros. Every zero inside a chosen range must be changed once. Ones need no work. Therefore the exact cost of a range is its number of zeros. I do not need to mutate the input, try combinations of flip positions, or count all the ones separately.

The exact source mapping is Invalid Element Counting. Read [variable windows](07-variable-size-sliding-window.md), [the preceding threshold lesson](12-smallest-subarray-with-sum-target.md), [arrays](../../04-arrays/README.md) and [complexity](../../02-time-and-space-complexity/README.md). Earlier 10.07 already has a length-only 1004 practice solution. This occurrence separately develops earliest-start witnesses, zero-position blocks, prefix boundaries and the difference between a valid window and a length-only scan. Earlier files stay unchanged.

For [1, 0, 1, 1, 0, 0, 1, 1, 1, 0] with budget 2, the best range is [2, 9). It has seven values and zeros at positions 4 and 5. Flipping those positions makes the whole range ones. The array need not be sorted, and sorting would destroy contiguity.

## Start with every range

For each start, reset a zero counter and extend every end. Record affordable nonempty ranges and keep the longest, breaking equal lengths by smaller start. Every range is examined, so this quadratic baseline is correct. It is Theta(n squared), not cubic, because zero counts are updated rather than rescanned from scratch. The checked API still copies and validates n values first, so its total extra storage is O(n).

A [prefix search](../patterns/flips-prefix-boundaries.md) instead finds each start's last affordable end in O(log(n+1)). The [zero-block method](../patterns/flips-zero-position-blocks.md) locates maximal ranges between excluded zeros directly. Both help explain what the linear pointer method is skipping.

## Repair before recording a witness

Append one right value and increase zeros only if it is zero. While zeros exceeds budget, remove the left value and advance left. Only after this repair is the current range affordable. Compare it with best. Do not record a range while it still needs too many flips.

The [frontier proof](../patterns/flips-feasible-start-frontier.md) explains why starts can be retired permanently. A range already containing too many zeros cannot become affordable by appending more bits. For one fixed right endpoint, moving left forward never increases zero cost. The repaired left is the earliest feasible start, so its range is the longest valid range ending here.

Each index enters once and leaves at most once, giving Theta(n) scan time. The checked method also copies and validates the whole array, keeping Theta(n) total time and O(n) snapshot storage. The inner scan uses O(1) scalar state. Optional retained diagnostics add O(min(cap,n)) space; the cap never stops the scan.

## A precise reusable contract

The core accepts a nonnull binary int array and a nonnegative int budget, including Integer.MAX_VALUE. Budget above input length is valid. Empty input, or no affordable one-item range, returns canonical [0, 0) with zero flips. Every positive result is half-open and uses the earliest start among longest answers. The input is copied and fully validated before any convenient result. A late value 2 is still rejected when budget covers the whole length.

Range and Plan constructors check shape, not whether a caller's claim matches an input. plan returns the real zero indices from the validated source snapshot. Output lists are detached and immutable. Mutation during copying is outside the snapshot guarantee. See [contract and plan](../patterns/flips-contract-and-plan.md).

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Longest binary range made all ones by flipping at most budget individual zeros. */
public final class FlipWindow {
    private FlipWindow() { }

    /** Half-open witness. Empty has the canonical shape [0,0) with zero flips. */
    public record Range(int start, int end, int zeros) {
        public Range {
            if (start < 0 || end < start || zeros < 0 || zeros > end - start
                    || (start == end && (start != 0 || zeros != 0))) {
                throw new IllegalArgumentException("Invalid range shape");
            }
        }
        public int length() { return end - start; }
    }
    public record Step(int right, int left, int zeros, int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (right < 0 || left < 0 || (long) left > (long) right + 1
                    || zeros < 0 || zeros > (long) right + 1 - left || removed < 0) {
                throw new IllegalArgumentException("Invalid step shape");
            }
        }
    }
    public record Trace(Range best, List<Step> steps, int inspected) {
        public Trace {
            Objects.requireNonNull(best, "best");
            steps = List.copyOf(Objects.requireNonNull(steps, "steps"));
            if (inspected < steps.size()) throw new IllegalArgumentException("Invalid inspected count");
        }
        public boolean truncated() { return steps.size() < inspected; }
    }
    /** Shape checks do not authenticate the positions against a source array. */
    public record Plan(Range range, List<Integer> flipIndices) {
        public Plan {
            Objects.requireNonNull(range, "range");
            flipIndices = List.copyOf(Objects.requireNonNull(flipIndices, "flipIndices"));
            if (flipIndices.size() != range.zeros) throw new IllegalArgumentException("Wrong flip count");
            int previous = -1;
            for (int index : flipIndices) {
                if (index <= previous || index < range.start || index >= range.end) {
                    throw new IllegalArgumentException("Invalid flip positions");
                }
                previous = index;
            }
        }
    }
    private static Range empty() { return new Range(0, 0, 0); }
    private static int[] checked(int[] input, int budget) {
        if (budget < 0) throw new IllegalArgumentException("Negative budget");
        int[] copy = Objects.requireNonNull(input, "input").clone();
        for (int bit : copy) if (bit != 0 && bit != 1) {
            throw new IllegalArgumentException("Expected binary values");
        }
        return copy;
    }
    private static Range choose(Range best, int start, int end, int zeros) {
        int length = end - start;
        if (length > best.length() || (length > 0 && length == best.length() && start < best.start)) {
            return new Range(start, end, zeros);
        }
        return best;
    }
    /** Every nonempty range is enumerated, even after an invalid prefix. */
    public static Range quadratic(int[] input, int budget) {
        int[] a = checked(input, budget);
        Range best = empty();
        for (int start = 0; start < a.length; start++) {
            int zeros = 0;
            for (int end = start; end < a.length; end++) {
                if (a[end] == 0) zeros++;
                if (zeros <= budget) best = choose(best, start, end + 1, zeros);
            }
        }
        return best;
    }
    /** For each start, binary search its farthest affordable exclusive end. */
    public static Range prefixSearch(int[] input, int budget) {
        int[] a = checked(input, budget);
        int[] prefix = new int[Math.addExact(a.length, 1)];
        for (int i = 0; i < a.length; i++) prefix[i + 1] = prefix[i] + (a[i] == 0 ? 1 : 0);
        Range best = empty();
        for (int start = 0; start < a.length; start++) {
            int lo = start, hi = a.length;
            while (lo < hi) {
                int distance = hi - lo;
                int mid = lo + distance / 2 + distance % 2;
                if (prefix[mid] - prefix[start] <= budget) lo = mid;
                else hi = mid - 1;
            }
            best = choose(best, start, lo, prefix[lo] - prefix[start]);
        }
        return best;
    }
    /** Each maximal affordable range lies between two excluded zero positions. */
    public static Range zeroBlocks(int[] input, int budget) {
        int[] a = checked(input, budget);
        int[] positions = new int[a.length];
        int count = 0;
        for (int i = 0; i < a.length; i++) if (a[i] == 0) positions[count++] = i;
        if (budget >= count) return a.length == 0 ? empty() : new Range(0, a.length, count);
        Range best = empty();
        // budget < count, so no budget+1 or budget+count arithmetic is needed.
        for (int first = 0; first <= count - budget; first++) {
            int start = first == 0 ? 0 : positions[first - 1] + 1;
            int end = first + budget == count ? a.length : positions[first + budget];
            best = choose(best, start, end, budget);
        }
        return best;
    }
    public static Range sliding(int[] input, int budget) {
        return scan(checked(input, budget), budget, 0).best;
    }
    public static Trace trace(int[] input, int budget, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative diagnostic cap");
        return scan(checked(input, budget), budget, cap);
    }
    private static Trace scan(int[] a, int budget, int cap) {
        int left = 0, zeros = 0;
        Range best = empty();
        List<Step> steps = new ArrayList<>();
        for (int right = 0; right < a.length; right++) {
            if (a[right] == 0) zeros++;
            int before = left;
            while (zeros > budget) {
                if (a[left] == 0) zeros--;
                left++;
            }
            best = choose(best, left, right + 1, zeros);
            if (steps.size() < cap) steps.add(new Step(right, left, zeros, left - before, best));
        }
        return new Trace(best, steps, a.length);
    }
    /** Length only. The final conceptual window need not be a feasible witness. */
    public static int lazyLength(int[] input, int budget) {
        int[] a = checked(input, budget);
        int left = 0, zeros = 0;
        for (int right = 0; right < a.length; right++) {
            if (a[right] == 0) zeros++;
            if (zeros > budget) {
                if (a[left] == 0) zeros--;
                left++;
            }
        }
        return a.length - left;
    }
    public static Plan plan(int[] input, int budget) {
        int[] a = checked(input, budget);
        Range range = scan(a, budget, 0).best;
        List<Integer> indices = new ArrayList<>();
        for (int i = range.start; i < range.end; i++) if (a[i] == 0) indices.add(i);
        return new Plan(range, indices);
    }
}

```

The [packaged core](../src/main/java/atlas/window/OnesAfterFlips.java) and [standalone](../native/one-flips-template/FlipWindow.java) differ only by package and class names. quadratic, prefixSearch, zeroBlocks and sliding return the same Range. lazyLength returns only a number. Its final conceptual window may be invalid, as [the separate proof](../patterns/flips-lazy-length-invariant.md) shows. trace retains a bounded prefix of repaired states while inspected counts every right endpoint.

## Follow the running example

The [actual ledger](../worked-examples/flips-frontier-and-plan-ledger.md) traces all ten right endpoints. At right 5 there are three zeros, so left crosses a one and then the first zero, reaching 2. At right 8 the range [2, 9) reaches length 7. At right 9 another zero forces left to 5; the best remains the earlier seven-item range. A single if would not maintain the same valid-witness invariant.

## Practice and revision

Use the [hint-first route](../problem-sets/one-flips-practice.md): Easy 485 is the zero-budget special case, Medium 1004 allows independent zero flips, and Hard 995 changes the operation to fixed-width toggles. The hard contrast does not obey the same zero-cost model. The [operation comparison](../comparisons/flips-budget-versus-deletion-and-parity.md) keeps at-most, exactly, deletion and block toggling distinct.

Can I explain why counting zeros is the exact operation cost? Why must a witness be recorded after repair? Why does moving left across ones not repair the budget yet? Why is O(1) inner state not O(1) total checked-call space? Why can the lazy answer be correct while its final window is invalid? Those are the revision questions, not just the loop syntax.

## Visual reasoning

![Diagram: Longest Subarray of 1s After Flips](../diagrams/13-longest-subarray-of-1s-after-flips.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Independent zero flips"] --> B["Range cost = zero count"]
B --> C["Append right bit"]
C --> D["Too many zeros? Remove left until affordable"]
D --> E["Record longest valid range ending here"]
E --> F["Keep earliest start on equal length"]
```

</details>

The [editable diagram](../diagrams/13-longest-subarray-of-1s-after-flips.mmd) and [SVG export](../diagrams/13-longest-subarray-of-1s-after-flips.svg) keep this argument separate from the other guides.
