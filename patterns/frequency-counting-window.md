# Frequency Counting + Window

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## The operation chooses the counter

This exact source label belongs to Atlas 10.14, [Longest Repeating Character Replacement](../10-sliding-window/notes/14-longest-repeating-character-replacement.md). I want a longest contiguous range that can become one repeated uppercase letter after at most k individual changes. Frequencies tell me how many positions a chosen target already owns. They are not a distinct-letter count or a supplied target multiset.

For width w and target T with count fT, exactly w-fT positions differ from T. Each needs one independent edit and those edits are sufficient. A modal letter maximizes fT, so the minimum work is width minus the live maximum count. This necessary-and-sufficient cost is the reason a frequency window fits. The phrase substring alone would not prove it.

The earlier [Sliding Window + Frequency Counting](replacement-frequency-window.md) guide belongs to a different exact PDF label in Strings 05.11 and stays unchanged. Shared mathematics does not silently finish another source occurrence. Here the route starts with target-specific mismatches, derives the feasible-start frontier, then returns a real witness and concrete edits.

## Recognition and preconditions

Look for contiguity, independent unit edits, freely chosen final target and an at-most budget. The input alphabet here is exactly uppercase A-Z. A replacement changes one position without changing the cost of another position. Sorting would destroy original adjacency and indices. A set would lose the multiplicity that determines the cost.

Fixed-target enumeration is a useful bridge. Choose one of 26 targets, count every other letter as one invalid unit and repair a standard budget window. Repeat for every target and keep the longest range, then earliest start. This is O(26 n), with constant live scalar state per target. Every possible uniform result has some target in that enumeration, so the comparison is complete.

The combined exact histogram keeps all targets' counts during one text pass. It rescans 26 counters after additions and removals to recover a true live mode. Both approaches are O(26 n), not two different asymptotic classes under this fixed alphabet. They differ in state sharing and memory access. The [proof guide](../10-sliding-window/explanations/replacement-frontier-proof.md) derives both rather than guessing a loop.

## Why the frontier advances safely

Appending one letter adds one to width and at most one to maximum count. The edit deficit cannot fall. A rejected start therefore stays invalid for every later end. Removing one letter reduces width by one and maximum by at most one, so deficit cannot rise. Repair eventually reaches a feasible nonempty range for any nonnegative budget.

The invariant has three parts. Counts exactly describe the live range. After repair, that range is feasible. Every earlier start was proved invalid and cannot return. This makes left the earliest feasible start for the current end, hence gives the longest feasible range ending there. Best over all ends is the global optimum. Explicit length-then-start comparison keeps deterministic earliest ties even when candidates are visited in target-first order.

For AABABBA, k=1, best reaches `[0,4)` at AABA. After adding the next B, removing the first A leaves ABAB, which still costs two edits; a second removal is needed. At the final end, exact repair leaves BBA, but saved best remains AABA. [The seven-step ledger](../10-sliding-window/worked-examples/replacement-frontier-ledger.md) explains every actual state and the plan that changes original index 2 to A.

## Template implementation

This full Java 17 class is the exact tested [standalone template](../10-sliding-window/native/replacement-frontier-template/ReplacementWindow.java). It has no repository imports and includes the record shapes, validation, independent range approaches, exact scanner, edit planning and length-only comparison. The packaged core differs only by package and class name.

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;

/** Unit-cost replacements in uppercase A-Z text. Input strings are never changed. */
public final class ReplacementWindow {
    private ReplacementWindow() { }

    /** Half-open original offsets. Shape checks do not bind a range to a string. */
    public record Range(int start, int end) {
        public Range {
            if (start < 0 || end < start) throw new IllegalArgumentException("range");
        }
        public int length() { return end - start; }
    }

    /** Actual edits returned by plan; manual construction checks shape, not source truth. */
    public record Plan(Range range, OptionalInt target, List<Integer> editIndices) {
        public Plan {
            Objects.requireNonNull(range, "range");
            Objects.requireNonNull(target, "target");
            editIndices = List.copyOf(editIndices);
            if (range.length() == 0) {
                if (range.start() != 0 || target.isPresent() || !editIndices.isEmpty()) {
                    throw new IllegalArgumentException("noncanonical empty plan");
                }
            } else if (target.isEmpty() || target.getAsInt() < 'A' || target.getAsInt() > 'Z') {
                throw new IllegalArgumentException("target");
            }
            int previous = -1;
            for (int index : editIndices) {
                if (index <= previous || index < range.start() || index >= range.end()) {
                    throw new IllegalArgumentException("edit order or bounds");
                }
                previous = index;
            }
        }
    }

    /** Post-repair scalar snapshot; target is the smallest letter tied for the live mode. */
    public record Step(int end, int left, char target, int maximum, int deficit,
                       int removed, Range best) {
        public Step {
            Objects.requireNonNull(best, "best");
            if (left < 0 || end <= left || target < 'A' || target > 'Z'
                    || maximum < 1 || maximum > end - left
                    || deficit != end - left - maximum || removed < 0
                    || best.end() > end) throw new IllegalArgumentException("step");
        }
    }

    /** Retained prefix only. A cap never limits scanning or validation. */
    public record Trace(Range best, int processed, int removals, List<Step> steps) {
        public Trace {
            Objects.requireNonNull(best, "best");
            steps = List.copyOf(steps);
            if (processed < 0 || removals < 0 || removals > processed
                    || best.end() > processed || steps.size() > processed) {
                throw new IllegalArgumentException("trace shape");
            }
        }
    }

    private static void validate(String text, int budget) {
        Objects.requireNonNull(text, "text");
        if (budget < 0) throw new IllegalArgumentException("negative budget");
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c < 'A' || c > 'Z') throw new IllegalArgumentException("expected A-Z");
        }
    }

    private static int mode(int[] counts) {
        int winner = 0;
        for (int i = 1; i < 26; i++) {
            if (counts[i] > counts[winner]) winner = i;
        }
        return winner;
    }

    private static boolean improves(int start, int end, Range best) {
        int length = end - start;
        return length > best.length() || (length == best.length() && start < best.start());
    }

    /** O(n squared + 26n) reference with a fresh running histogram for each start. */
    public static Range quadratic(String text, int budget) {
        validate(text, budget);
        Range best = new Range(0, 0);
        for (int start = 0; start < text.length(); start++) {
            int[] counts = new int[26];
            int maximum = 0;
            for (int end = start + 1; end <= text.length(); end++) {
                maximum = Math.max(maximum, ++counts[text.charAt(end - 1) - 'A']);
                if (end - start - maximum > budget) break;
                if (improves(start, end, best)) best = new Range(start, end);
                if (end == text.length()) break; // Never increment Integer.MAX_VALUE.
            }
        }
        return best;
    }

    /** O(26n) target-first derivation: every other letter is one invalid unit. */
    public static Range byFixedTargets(String text, int budget) {
        validate(text, budget);
        Range best = new Range(0, 0);
        for (char target = 'A'; target <= 'Z'; target++) {
            int left = 0, changes = 0;
            for (int right = 0; right < text.length(); right++) {
                if (text.charAt(right) != target) changes++;
                while (changes > budget) {
                    if (text.charAt(left++) != target) changes--;
                }
                int end = right + 1;
                if (improves(left, end, best)) best = new Range(left, end);
            }
        }
        return best;
    }

    /** Earliest longest genuinely feasible range. O(26n) time, O(26) live space. */
    public static Range exact(String text, int budget) {
        return trace(text, budget, 0).best();
    }

    public static Trace trace(String text, int budget, int cap) {
        validate(text, budget);
        if (cap < 0) throw new IllegalArgumentException("negative cap");
        int[] counts = new int[26];
        int left = 0, removals = 0;
        Range best = new Range(0, 0);
        List<Step> steps = new ArrayList<>();
        for (int right = 0; right < text.length(); right++) {
            counts[text.charAt(right) - 'A']++;
            int target = mode(counts), removed = 0;
            int end = right + 1;
            while (end - left - counts[target] > budget) {
                counts[text.charAt(left++) - 'A']--;
                removed++;
                target = mode(counts);
            }
            removals += removed;
            if (improves(left, end, best)) best = new Range(left, end);
            if (steps.size() < cap) {
                steps.add(new Step(end, left, (char) ('A' + target), counts[target],
                        end - left - counts[target], removed, best));
            }
        }
        return new Trace(best, text.length(), removals, steps);
    }

    /** Minimal edits for the chosen range, not an instruction to mutate the input. */
    public static Plan plan(String text, int budget) {
        Range best = exact(text, budget);
        if (best.length() == 0) return new Plan(best, OptionalInt.empty(), List.of());
        int[] counts = new int[26];
        for (int i = best.start(); i < best.end(); i++) counts[text.charAt(i) - 'A']++;
        char target = (char) ('A' + mode(counts));
        List<Integer> edits = new ArrayList<>();
        for (int i = best.start(); i < best.end(); i++) {
            if (text.charAt(i) != target) edits.add(i);
        }
        return new Plan(best, OptionalInt.of(target), edits);
    }

    /** O(n) length only; its final live positions need not form a feasible range. */
    public static int historicalLength(String text, int budget) {
        validate(text, budget);
        int[] counts = new int[26];
        int left = 0, high = 0;
        for (int right = 0; right < text.length(); right++) {
            high = Math.max(high, ++counts[text.charAt(right) - 'A']);
            if (right + 1 - left - high > budget) counts[text.charAt(left++) - 'A']--;
        }
        return text.length() - left;
    }
}
```

## Contract and retained output

Input must be a nonnull String containing only A-Z, with a nonnegative int budget. Empty text is accepted and returns canonical `[0,0)`. Budget above input length is accepted, even Integer.MAX_VALUE. Whole-input validation happens before scanning and is not skipped when diagnostics cap is zero. No input is modified.

Search returns longest length first, then earliest start. Plan chooses the alphabetically first tied mode within that selected range and collects its non-target indices in increasing order. For ABBA, k=2, the target is A and edits are `[1,2]`. Minimal edits apply within the chosen range, not ahead of the earliest-start range criterion. The empty plan has no target or edits.

List.copyOf detaches the retained output lists. Their immutable records and Integer elements cannot be mutated through the result. Public constructors check shape, not whether manually supplied data came from any source. The [contract guide](../10-sliding-window/explanations/replacement-frontier-contract.md) explains source provenance, validation order and bounds separately.

Exact scanning has O(26 n) time and O(26) live space, including the O(n) alphabet validation. Diagnostics retain O(min(cap, n)) scalar snapshots; cap limits retention, never processing. Planning adds linear passes over the chosen range and O(edits) returned positions. Counting only live scalar state while ignoring copied trace or plan output would understate memory.

## A cheaper length promise is not a witness

Historical high never decreases, even when the live maximum falls. Its retained width grows or stays the same and can finish on invalid positions. Correctness for length needs two proofs: every width growth once had a real feasible witness, and relaxed removal cannot cross the start of any optimal range before its end is reached. Neither proves current validity. [The comparison](../10-sliding-window/comparisons/replacement-frontier-versus-historical.md) gives both arguments.

For AABABBA, k=1, lazy final ABBA has width 4 but needs two edits. Returning 4 is correct; returning those positions with a one-edit plan is false. Use exact live mode when a caller needs coordinates or edits. For length alone, historical scanning is O(n) with O(26) state after its distinct invariant is understood.

## Variants and failure conditions

At budget zero, equal runs are enough. With a supplied cover multiset, count missing occurrences and shrink while valid instead of repairing invalidity. With no repeats allowed, each individual count is capped at one. A fixed-width anagram compares the whole histogram to a supplied target. These are different conditions despite sharing increment/decrement operations.

Weighted replacements can make a minority target cheaper than the mode. Restricted target choices can remove a modal letter from consideration. Swaps conserve occurrence totals instead of freely creating letters. Unicode text needs a defined unit and a different validation and storage contract. None is justified by replacing an int array with a map and keeping every proof unchanged.

## Practice and revision

The [hint-first route](../10-sliding-window/problem-sets/replacement-frontier-practice.md) has nine hints before separate original solutions for Easy 1446, Medium 424 and Hard 76. The first uses adjacent equal runs; the second uses exact mode deficit; the third is a contrasting required-occurrence cover. Current official statements, examples, bounds and Java starters were read. Local independent cases are not online acceptance or personal solve history.

Revision starts with deriving width minus mode, then proving both monotonicities. Explain why exact repair may need two removals, why final exact width can be shorter than saved best, and why lazy final positions cannot supply edits. Then reproduce the target-A plan for `[0,4)` of AABABBA. The source-order index retains all six later unfinished Sliding Window rows.

## Visual explanation

![Diagram: From exact occurrence cost to a verified edit plan](../10-sliding-window/diagrams/replacement-frontier-root.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Define one independent unit edit] --> B[Count occurrences inside a contiguous range]
 B --> C[Exact cost is width minus modal count]
 C --> D[Extension cannot lower cost]
 D --> E[Retire over-budget starts permanently]
 E --> F[Score exact feasible frontier]
 F --> G[Select range then target then edit indices]
```

</details>

[Editable source](../10-sliding-window/diagrams/replacement-frontier-root.mmd) | [SVG export](../10-sliding-window/diagrams/replacement-frontier-root.svg)
