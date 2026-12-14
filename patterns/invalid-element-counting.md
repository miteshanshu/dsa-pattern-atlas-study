# Invalid Element Counting

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## Count the work a range actually needs

I need a longest contiguous binary range that can become all ones after changing at most k individual zeros. The exact source occurrence is [Longest Subarray of 1s After Flips](../10-sliding-window/notes/13-longest-subarray-of-1s-after-flips.md). Every zero inside a chosen range must change once; ones need no work. Therefore zero count is both necessary and sufficient. I do not need to simulate flip choices or sort the array.

More generally, invalid-element counting fits when every element independently contributes zero or one to a nonnegative repair cost. Check that changing one position does not alter another position's cost. Fixed-width toggles fail this test because operations overlap and can undo earlier bits. The word flips alone does not identify the pattern.

## Start with all ranges, then remove repeated work

The quadratic reference fixes a start and extends every end, updating zero count one element at a time. Record every affordable nonempty range. Compare longer length first, then smaller start. This is Theta(n squared), not cubic, because no complete range is recounted on each extension. The checked API also copies and validates input, so it uses O(n) space.

For the repaired scan, zeros is the exact count in [left,right+1). Append a value and add one only for zero. While zeros exceeds budget, remove the old left value and advance left. Only after the repair is the range a valid candidate. One append can require several removals, so replacing while with if does not preserve this witness contract.

For a fixed right endpoint, affordable starts form a suffix. Removing elements cannot increase zero count. Every smaller start rejected earlier stays invalid when another bit is appended, because extension cannot lower cost. Repair therefore reaches the earliest affordable start, giving the longest valid range ending here. The best across all right endpoints is globally longest. Updating only on strict improvement preserves earliest start because equal-length ranges at later endpoints start later. The [frontier proof](../10-sliding-window/patterns/flips-feasible-start-frontier.md) separates the exact count, current validity and historical best.

For [1,0,1,1,0,0,1,1,1,0] and budget 2, right 5 introduces a third zero. Removing the one at index 0 changes no cost; removing zero at index 1 repairs the range, with left 2. At right 8, [2,9) has length 7. At right 9, removing ones at 2 and 3 then zero at 4 makes left 5. The earlier best remains [2,9). Its actual flips are indices [4,5]. The [ten-step ledger](../10-sliding-window/worked-examples/flips-frontier-and-plan-ledger.md) follows every state.

## Template implementation

This complete Java 17 class has no repository imports. It is the exact tested [standalone template](../10-sliding-window/native/one-flips-template/FlipWindow.java), derived from the packaged core by package/class renaming. It includes independent range approaches, a length-only contrast, bounded traces and a real flip plan.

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

## Contract and memory belong to the method

Input is a nonnull binary int array and budget is any nonnegative int, including Integer.MAX_VALUE. A copied snapshot is fully validated before any convenient result. Empty input or no affordable positive range returns canonical [0,0) with zero flips. Other ranges are half-open and carry exact zero count. Equal longest lengths choose earliest start. This is an at-most budget, so unused flips are allowed.

plan scans the selected snapshot range for its original zero positions. The returned list is detached and immutable. Range and Plan constructors validate shape, not whether a caller's claim came from a source array. Concurrent mutation during copying is outside the snapshot guarantee. The [contract guide](../10-sliding-window/patterns/flips-contract-and-plan.md) explains ownership and integer bounds.

Right advances n times and left advances at most n times in total. The scan is Theta(n), even if one repair removes many values. The inner scan has O(1) scalar state, but the full checked call has an O(n) copied array. A retained diagnostic prefix adds O(min(cap,n)) steps; the cap never stops validation or scanning. A plan adds O(z) output positions for the chosen range's z zeros. All counts fit int because they count input positions, not arbitrary weights.

## Alternative state, different promises

[Prefix boundary search](../10-sliding-window/patterns/flips-prefix-boundaries.md) finds each start's farthest affordable end in O(n log(n+1)) total time. Prefix zeros are nondecreasing, including duplicates from ones. Compare prefix differences with budget rather than adding budget to a prefix, which could overflow. The upper midpoint must move lo when only two candidates remain.

[Zero-position blocks](../10-sliding-window/patterns/flips-zero-position-blocks.md) enumerate maximal ranges between excluded zeros in O(n) time and O(n) storage. Guard budget against total zero count before computing positions involving budget. For budget zero, candidates are gaps between zeros and may be empty. Canonical empty must not be replaced by a later empty gap.

The [lazy length scan](../10-sliding-window/patterns/flips-lazy-length-invariant.md) moves left at most once after an invalid append. Width never decreases and every width increase has a valid witness somewhere in the scan. Its final conceptual range may still be invalid. For [1,1,0,0], budget zero, length 2 is correct but final [2,4) is not a witness. Use repaired scanning when coordinates, earliest ties, traces or flip positions matter.

Exactly k changes, mandatory deletion, negative repair weights and fixed-width toggles need their own contracts or proofs. Read the [operation comparison](../10-sliding-window/comparisons/flips-budget-versus-deletion-and-parity.md) before adapting the loop. A frequency maximum for character replacement is a different state, not a completed later source row.

## Practice and revision

The [hint-first route](../10-sliding-window/problem-sets/one-flips-practice.md) has nine increasing hints before separate original Easy 485, Medium 1004 and Hard 995 solutions. The first resets a streak at zero. The second stores zero positions and jumps left beyond the oldest excess zero, using O(n) storage. The last uses forced parity repair for fixed-width toggles and can return impossible. Full official statements, examples, bounds and Java starters were read. Local tests are not an online verdict or a personal solve claim.

For interview revision, explain why zero count equals the needed work, why a rejected start never returns, why recording waits until after repair and why O(1) scan state does not mean O(1) checked-call space. Reproduce the [4,5] flip plan from the ledger. Then explain why the lazy final coordinates cannot be returned. Earlier practice remains unchanged; this occurrence does not complete later character-replacement, deque or bit-operation rows.

## Visual explanation

![Diagram: Independent zero-cost frontier and actual plan](../10-sliding-window/diagrams/flips-invalid-root-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TB
A["Choose a contiguous binary range"] --> B["Each original zero needs one independent change"]
B --> C["Append right; update the exact zero count"]
C --> D["Over budget: remove left until affordable"]
D --> E["Record this valid longest range ending here"]
E --> F["Keep the earlier start on equal lengths"]
F --> G["For a plan, collect the chosen original zero indices"]
```

</details>

[Editable diagram](../10-sliding-window/diagrams/flips-invalid-root-map.mmd) | [SVG export](../10-sliding-window/diagrams/flips-invalid-root-map.svg)
