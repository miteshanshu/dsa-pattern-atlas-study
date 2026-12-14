# Frequency Map + Validity Counter

[Sliding Window](../10-sliding-window/README.md) | [Repository root](../README.md)

## Recognition and scope

I need a contiguous range containing at least a required number of each target token. Extra copies are allowed. The objective is the shortest such range, not an exact permutation or a longest range under an upper budget. The exact source occurrence is [Atlas 10.11](../10-sliding-window/notes/11-minimum-window-substring.md). Its earlier Strings occurrence is a separate treatment with another stated character unit.

## Derive one scalar from many frequencies

need holds positive target counts. have holds current counts only for required keys. required is need.size(). formed counts required keys with have at least need. Addition changes formed only when the new count reaches equality. Removal changes it only when the old count was exactly equal. All other updates leave that type's truth value unchanged.

With target AABC, formed starts at zero and must reach three, not four. Adding the second A satisfies one type. Adding a third A does not satisfy another. See the [threshold guide](../10-sliding-window/patterns/cover-validity-counter.md) and the [actual ledger](../10-sliding-window/worked-examples/cover-threshold-ledger.md).

## Why the scan can forget a start

While formed equals required, record the candidate before removing left. Any future end with that discarded start makes a longer range than a candidate already examined. Once coverage breaks, removing still more tokens cannot restore it. Each current end therefore either examines a globally optimal start or finds that it was safely retired earlier. Strict improvement keeps the earliest start among equal lengths.

## Template implementation

This is the complete independently compiled Java 17 standalone template. It matches the [tested core](../10-sliding-window/src/main/java/atlas/window/MinimumCoverWindow.java) after package/class renaming. Minimum length uses Java code points. Range also retains UTF-16 slice offsets. The wider contract and its diagnostic trace are explained after the listing.

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Multiset cover by Java code points, not graphemes or UTF-16 units. */
public final class MinimumCover {
    private MinimumCover() { }
    /** Code-point coordinates choose the optimum; UTF-16 coordinates slice the source. */
    public record Range(int startCodePoint, int endCodePoint, int startUtf16, int endUtf16) {
        public Range {
            if (startCodePoint < 0 || endCodePoint < startCodePoint || startUtf16 < 0
                    || endUtf16 < startUtf16 || startUtf16 < startCodePoint
                    || endUtf16 - startUtf16 < endCodePoint - startCodePoint)
                throw new IllegalArgumentException("Invalid coordinates");
        }
        public int lengthCodePoints() { return endCodePoint - startCodePoint; }
    }
    /** A candidate is recorded before removing its leftmost token. */
    public record Candidate(int rightExclusive, int left, int satisfiedTypes, int requiredTypes,
                            Range range, boolean improvesBest) { }
    private record Input(int[] source, int[] target, int[] offsets) { }
    private record Scan(Optional<Range> best, List<Candidate> candidates) { }

    private static Input decode(String source, String target) {
        Objects.requireNonNull(source, "source"); Objects.requireNonNull(target, "target");
        int[] a = source.codePoints().toArray(), b = target.codePoints().toArray();
        int[] offsets = new int[a.length + 1];
        for (int i = 0; i < a.length; i++) offsets[i + 1] = offsets[i] + Character.charCount(a[i]);
        return new Input(a, b, offsets);
    }
    private static Map<Integer,Integer> requirements(int[] target) {
        Map<Integer,Integer> result = new HashMap<>();
        for (int token : target) result.merge(token, 1, Integer::sum);
        return result;
    }
    private static Range range(Input in, int start, int end) {
        return new Range(start, end, in.offsets[start], in.offsets[end]);
    }
    public static Optional<Range> shortest(String source, String target) {
        return formed(decode(source, target), 0).best;
    }
    /** Missing counts copies; formed counts satisfied distinct requirements. */
    public static Optional<Range> byMissingCopies(String source, String target) {
        Input in = decode(source, target);
        if (in.target.length == 0) return Optional.of(range(in, 0, 0));
        Map<Integer,Integer> deficit = requirements(in.target);
        int missing = in.target.length, left = 0, bestStart = -1, bestEnd = 0;
        for (int right = 0; right < in.source.length; right++) {
            int token = in.source[right]; Integer before = deficit.get(token);
            if (before != null) {
                if (before > 0) missing--;
                deficit.put(token, before - 1);
            }
            while (missing == 0) {
                if (bestStart < 0 || right + 1 - left < bestEnd - bestStart) {
                    bestStart = left; bestEnd = right + 1;
                }
                token = in.source[left++]; before = deficit.get(token);
                if (before != null) {
                    deficit.put(token, before + 1);
                    if (before == 0) missing++;
                }
            }
        }
        return bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
    }
    /** Restart for every start and scan the required keys for coverage. */
    public static Optional<Range> quadratic(String source, String target) {
        Input in = decode(source, target);
        if (in.target.length == 0) return Optional.of(range(in, 0, 0));
        Map<Integer,Integer> need = requirements(in.target);
        int bestStart = -1, bestEnd = 0;
        for (int left = 0; left < in.source.length; left++) {
            Map<Integer,Integer> have = new HashMap<>();
            for (int right = left; right < in.source.length; right++) {
                if (need.containsKey(in.source[right])) have.merge(in.source[right], 1, Integer::sum);
                boolean covered = true;
                for (var entry : need.entrySet()) {
                    if (have.getOrDefault(entry.getKey(), 0) < entry.getValue()) { covered = false; break; }
                }
                if (covered) {
                    if (bestStart < 0 || right + 1 - left < bestEnd - bestStart) {
                        bestStart = left; bestEnd = right + 1;
                    }
                    break;
                }
            }
        }
        return bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
    }
    /** Cap bounds retained candidates, not processing or final answer quality. */
    public static List<Candidate> trace(String source, String target, int cap) {
        if (cap < 0) throw new IllegalArgumentException("Negative trace cap");
        return formed(decode(source, target), cap).candidates;
    }
    private static Scan formed(Input in, int cap) {
        if (in.target.length == 0) return new Scan(Optional.of(range(in, 0, 0)), List.of());
        Map<Integer,Integer> need = requirements(in.target), have = new HashMap<>();
        int satisfied = 0, required = need.size(), left = 0, bestStart = -1, bestEnd = 0;
        List<Candidate> trace = new ArrayList<>();
        for (int right = 0; right < in.source.length; right++) {
            int token = in.source[right]; Integer goal = need.get(token);
            if (goal != null) {
                int count = have.merge(token, 1, Integer::sum);
                if (count == goal) satisfied++;
            }
            while (satisfied == required) {
                boolean improves = bestStart < 0 || right + 1 - left < bestEnd - bestStart;
                if (improves) { bestStart = left; bestEnd = right + 1; }
                if (trace.size() < cap) trace.add(new Candidate(right + 1, left, satisfied, required,
                        range(in, left, right + 1), improves));
                token = in.source[left++]; goal = need.get(token);
                if (goal != null) {
                    int count = have.get(token);
                    if (count == goal) satisfied--;
                    if (count == 1) have.remove(token); else have.put(token, count - 1);
                }
            }
        }
        Optional<Range> best = bestStart < 0 ? Optional.empty() : Optional.of(range(in, bestStart, bestEnd));
        return new Scan(best, List.copyOf(trace));
    }
}
```

## Cost and boundary conditions

Let m and n be source and target code-point lengths. Expected time is O(m+n), assuming expected constant map operations. Both pointers move at most m times. The implementation materializes both code-point arrays and source UTF-16 offsets, so total auxiliary storage is O(m+n), plus at most O(min(cap,m)) retained trace candidates.

The required-key maps alone cost O(k) for k distinct target tokens. A generic hash map does not establish an unconditional worst-case linear bound.

Empty target returns the empty range at zero. An absent cover returns Optional.empty. Null rejects. Equal-length ties retain the earliest start. Unpaired surrogates are individual Java code-point tokens. Normalization, visible grapheme clusters and case folding are not performed. Range construction checks basic shape only, not coordinate provenance. The immutable trace is a capped prefix of candidate events, but processing continues after the cap.

The [restarting baseline](../10-sliding-window/patterns/cover-restarting-baseline.md) rescans target keys per extension. The [missing-copy alternative](../10-sliding-window/patterns/cover-copy-deficits.md) tracks total missing copies instead of satisfied types. Do not exchange their initial values or threshold rules.

## Practice and revision

The [hint-first route](../10-sliding-window/problem-sets/cover-counter-practice.md) gives Medium 1358, Medium 1234 and Hard 76 with separate original complete Java solutions. Counting valid starts, covering global excess and returning a shortest substring share a monotone predicate but record different answers.

The [choice comparison](../10-sliding-window/comparisons/minimum-cover-objectives.md) distinguishes them from exact frequencies, subsequences and signed sums.

To revise, trace AAABBC/AABC. Explain why the first surplus A can leave without breaking coverage, while the second cannot. State the character unit before comparing lengths. Explain why measuring the filtered target positions rather than original positions would be wrong. This guide does not mark any later source occurrence complete.

## Visual explanation

![Diagram: satisfied types change only at their own thresholds](../10-sliding-window/diagrams/frequency-map-validity-counter.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Required key with goal g] --> B[Before add count below g]
 B --> C[Add reaches exactly g]
 C --> D[Formed gains one type]
 D --> E[Extra copies keep formed unchanged]
 E --> F[Remove until old count equals g]
 F --> G[Next removal loses one type]
 G --> H[Record only while all types satisfied]
```

</details>

[Diagram source](../10-sliding-window/diagrams/frequency-map-validity-counter.mmd) | [Repository root](../README.md)
