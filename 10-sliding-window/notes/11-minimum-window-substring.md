# Minimum Window Substring needs every required copy

[Sliding Window](../README.md) | [Repository root](../../README.md)

## Recognise a cover, not an upper budget

I have a source sequence and a target multiset. I need the shortest contiguous source range containing every target copy. For source AAABBC and target AABC, AABBC works. ABC does not, because the second A is required. Target order does not matter. Source order cannot be rearranged.

The exact source mapping is Frequency Map + Validity Counter. Read [frequency counting](../../08-hashing/notes/03-frequency-counting.md), [expand and shrink](07-variable-size-sliding-window.md) and the earlier [Strings occurrence](../../05-strings/notes/20-minimum-window-substring.md) first. That occurrence uses UTF-16 units and missing copies.

This row independently derives a satisfied-type counter, then compares the two counters under an explicit code-point contract. Its existence does not automatically complete this later source row.

Coverage survives extension. Removing more source tokens cannot repair a missing requirement. Those facts permit a moving frontier. They are different from [at-most distinct](09-longest-substring-with-at-most-k-distinct.md), where the window shrinks while invalid and records a longest valid length. Here it shrinks while valid and records before removal.

The [choice guide](../comparisons/minimum-cover-objectives.md) gives counterexamples to exchanging those templates.

## Start with the repeated work

For every left boundary, restart a count map. Extend right until all target counts are met, keep that first valid range, then try the next start. The first valid range for a fixed start is its shortest. Comparing these candidates therefore finds the global minimum.

The baseline checks each required key after adding a token. With m source tokens, n target tokens and k distinct target tokens, this implementation takes expected O(m squared times k + n) work in the worst case, plus decoding. It stores only required keys but also materializes code points and offsets. The [baseline proof](../patterns/cover-restarting-baseline.md) states why it is deliberately independent from the optimized counter.

## Derive constant-time validity

Keep need(c), the target multiplicity, and have(c), the current range count for required tokens only. required is the number of distinct target tokens. formed counts how many required types currently have enough copies. A type contributes either zero or one, even when its requirement is two or its actual count is five.

On entry, increment have(c). Increase formed only if the new count equals need(c). Surplus copies do not satisfy another type. Before removal, decrease formed only if the old count equals need(c), then decrement the count. Removing surplus stays valid. Irrelevant tokens do not create map keys or change formed.

When formed equals required, record the current range. Then remove left and keep going while coverage remains. This is the mapped [validity-counter invariant](../patterns/cover-validity-counter.md). The [missing-copy companion](../patterns/cover-copy-deficits.md) uses another scalar with another initial value. Mixing their updates breaks duplicates.

## Why discarded starts are safe

A left boundary is discarded only after its current valid range was examined. Any future range with that same start is longer, so it cannot improve this minimum. When shrinking stops, the remaining window misses a copy. Every later start at the same right boundary is a subset and misses that copy too.

If a global optimum ends at the current right boundary, its start is either examined now or was discarded after an equal or shorter valid candidate. No candidate better than the best is lost. Both boundaries only advance. This proves the answer and the work bound, not merely termination.

## Contract and runnable implementation

The [core](../src/main/java/atlas/window/MinimumCoverWindow.java) has shortest, byMissingCopies, quadratic and bounded trace. It chooses the minimum number of Java code points, with the earliest start among equal lengths. Results carry both code-point coordinates and UTF-16 slicing offsets. Empty target returns [0,0); no match is Optional.empty. Null inputs reject.

A public Range constructor checks coordinate shape, not provenance against a source it does not hold.

The [contract](../patterns/cover-units-and-ownership.md) explains unpaired surrogates, no normalization or grapheme segmentation, immutable traces and memory costs. This is a deliberate wider library contract. The [official 76 solution](../solutions/cover-minimum-76.md) instead uses fixed arrays only under the verified English-letter bounds.

The complete [standalone MinimumCover](../native/minimum-cover-template/MinimumCover.java) below compiles with Java 17 and no repository imports. Its only changes from the checked core are package and class names.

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

Run `mvn -pl 10-sliding-window -am test` from the repository root.

The [demo](../src/main/java/atlas/window/MinimumCoverDemo.java) and [actual ledger](../worked-examples/cover-threshold-ledger.md) show every valid candidate for AAABBC/AABC. [Core tests](../src/test/java/atlas/window/MinimumCoverWindowTest.java) use sorted-multiset enumeration, Unicode boundaries, empty/missing results and immutable capped traces. [Practice tests](../src/test/java/atlas/window/MinimumCoverPracticeTest.java) check three different output objectives.

## Costs and limits

Hash maps give expected O(m+n) search time. The total shrinking work is at most m removals, despite the nested loop. Only target keys are retained, so map entries use O(k). This implementation also decodes both strings and stores source offsets, giving O(m+n) total auxiliary storage. Returning coordinates does not copy a substring. A caller creating the final substring must account for that output's work and storage.

A trace retains at most min(cap,m) candidates, because each candidate removes a different left boundary. It still completes the search. An arbitrary cap is not a guarantee that an arbitrary allocation fits memory. The [filtered variant comparison](../comparisons/minimum-cover-objectives.md) explains why filtering positions is an optional constant-factor choice, not a better asymptotic bound.

## Mistakes and revision

A set loses duplicate requirements. formed is not total matched copies. Incrementing it whenever have is greater than or equal to need counts surplus again. Record before removal. Use a while, not one if, to remove all safe prefixes. Replacing equal-length best candidates changes the earliest-tie contract. Measuring UTF-16 length while promising code-point length chooses a different objective.

The [practice route](../problem-sets/cover-counter-practice.md) has two verified Medium problems and Hard 76. No Easy problem is forced to fill a label. Explain how 1358 counts all starts after shrinking until invalid. Derive why 1234 must cover excess counts rather than every occurrence. These transfers do not complete later source rows.

To revise, trace two required A copies and one surplus A. State formed before and after removing each. Prove why a missing suffix cannot be repaired by removing more. Explain why a multiset cover is not an ordered subsequence and why a code point is not necessarily one visible grapheme.

## Visual explanation

![Diagram: Minimum Window Substring needs every required copy](../diagrams/11-minimum-window-substring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Need every target copy] --> B[Expand right]
 B --> C[Update one required count]
 C --> D{All required types satisfied}
 D -->|no| B
 D -->|yes| E[Record current range]
 E --> F[Remove left token]
 F --> D
```

</details>

[Diagram source](../diagrams/11-minimum-window-substring.mmd) | [Sliding Window](../README.md) | [Repository root](../../README.md)
