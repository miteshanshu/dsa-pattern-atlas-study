# Minimum Window Substring

[Strings chapter](../README.md) | [Repository root](../../README.md)

## Cover the required copies, then remove what is unnecessary

Given a source and a target, I want the shortest contiguous source range containing every required target character, including repeated copies. Order inside the range does not matter. For source ADOBECODEBANC and target ABC, the answer is BANC. For target AABC, one A is not enough even if B and C are present.

The source mapping is Variable Sliding Window + Frequency Map. The useful recognition clue is a covering condition: adding characters never destroys coverage. Once a range covers the target, I can try removing characters from the left. That is different from the [longest distinct window](10-longest-substring-without-repeating-characters.md), where duplicates make a window invalid and shrinking restores validity.

Use the earlier [character counts](07-character-frequency.md), [anagram checking](05-anagram-checking.md) and [variable window](10-longest-substring-without-repeating-characters.md) notes first. The [dedicated pattern](../../patterns/minimum-cover-deficit-window.md) gives the invariant and reusable implementation. The [worked trace](../../worked-examples/minimum-window-banc.md) follows every relevant boundary event.

## Keep copies, not just membership

Let need(c) be the number of copies of c in the target. In the current range [left,right+1), let have(c) be its frequency. For required characters only, the map stores deficit(c)=need(c)-have(c). A positive value means missing copies, zero means exactly enough, and a negative value means surplus.

The scalar missing is the sum of positive deficits, not the number of distinct letters still needed. It starts at target.length(). An incoming required character lowers its deficit by one. It lowers missing only when its old deficit was positive. An irrelevant character changes neither map nor missing. Do not add irrelevant keys: the state can stay proportional to the distinct target units.

![Diagram: Expand until covered, record, then shrink while covered](../../05-strings/diagrams/20-minimum-window-substring.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Target ABC
Missing copies: 3"] --> B["Expand right
Update required deficit"]
 B --> C{"Missing = 0?"}
 C -->|No| B
 C -->|Yes| D["Record shorter range
Before removing left"]
 D --> E["Remove left unit
Update its deficit"]
 E --> F{"Still covered?"}
 F -->|Yes| D
 F -->|No| B
```

</details>

## Start with a restarting search

For every possible left boundary, reset the target deficits and extend a right boundary until the first covering range appears. Longer ranges with that same start cannot improve the minimum. Compare that first valid range with the best answer, then restart at the next left boundary.

That baseline is correct because it considers the shortest valid range for every start. It repeats nearly the same scans and count updates. If m is source length and n target length, expected work is O(m squared + n) after rejecting n>m. Copying k target-map entries for each start costs O(mk), and k<=n<=m on that path. The live map space is O(k). The [baseline implementation](../src/main/java/atlas/strings/MinimumWindows.java) is separate from the optimized method and is tested against an independent candidate-enumeration oracle.

## Reuse the current window

The optimized method never resets its map. Each incoming unit extends the current window. When missing becomes zero, record the current candidate, remove the leftmost unit, and repeat while coverage remains true. If a removed required unit had old deficit zero, its new deficit is one and missing increases. Removing surplus, whose old deficit was negative, does not break coverage.

The [exact Java implementation](../src/main/java/atlas/strings/MinimumWindows.java) uses immutable half-open Range offsets and Optional to distinguish no match from the empty target. Its requirements helper builds target frequencies. Range and the helper are in the same file.

```java
    public static Optional<Range> byDeficitMap(String source, String target) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(target, "target");
        if (target.isEmpty()) return Optional.of(new Range(0, 0));
        if (target.length() > source.length()) return Optional.empty();
        Map<Character, Integer> deficit = requirements(target);
        int missing = target.length(), left = 0;
        int bestStart = -1, bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < source.length(); right++) {
            char incoming = source.charAt(right);
            Integer before = deficit.get(incoming);
            if (before != null) {
                if (before > 0) missing--;
                deficit.put(incoming, before - 1);
            }
            while (missing == 0) {
                int length = right - left + 1;
                if (bestStart < 0 || length < bestLength) { bestStart = left; bestLength = length; }
                char outgoing = source.charAt(left++);
                before = deficit.get(outgoing);
                if (before != null) {
                    deficit.put(outgoing, before + 1);
                    // A zero becomes one: the removed copy was necessary.
                    if (before == 0) missing++;
                }
            }
        }
        return bestStart < 0 ? Optional.empty()
                : Optional.of(new Range(bestStart, bestStart + bestLength));
    }
```

The [checked adapter](../src/main/java/atlas/strings/MinimumWindowJudge.java) enforces the official nonempty English-letter domain. The wider library accepts empty strings and arbitrary UTF-16 units, rejects null, and defines an empty target as the empty range [0,0). It returns the earliest start among equal minimum lengths. Official problem 76 guarantees a unique answer; the tie rule still makes the wider API predictable.

## Why moving left does not lose an answer

At each right boundary, the inner loop visits valid starts until removing one necessary copy makes the window invalid. All still-later starts at that same right boundary are invalid too, since removing more characters cannot restore missing copies. Earlier starts already removed either produced a candidate when valid or cannot give a shorter future answer than that candidate: keeping their old left boundary and moving right only increases length.

Therefore, if an optimal range ends at the current right boundary, either its start is visited now or an equally short or shorter candidate was already recorded. Both pointers only move forward. Together with the deficit invariant, that proves coverage and minimum length, not merely termination.

## Work, memory and character units

Building the map takes O(n) expected work. Right advances m times, and left advances at most m times over the entire run, even though its loop is nested. With expected constant-time HashMap operations, the search takes O(m+n) expected work and O(k) auxiliary map entries. It does not allocate substrings for each candidate. The string-returning wrapper copies only the final answer, adding output length storage and work. HashMap operation bounds are assumptions, not a promise that every map implementation is constant time.

These offsets and lengths are Java UTF-16 code units. A surrogate half can be counted separately or returned alone. The multiset test can cover two surrogate units separated in the source without finding their combined emoji code point. No Unicode normalization, grapheme segmentation or case folding is performed. For a code-point contract, decode both inputs into code points and preserve a source-offset mapping; do not silently rename char counts as user-visible characters.

## Run and inspect

With Java 17 and Maven at the repository root:

```sh
mvn -pl 05-strings -am clean verify
java -cp 05-strings/target/classes atlas.strings.MinimumWindowDemo
```

The demo prints:

```text
BANC
Range[start=1, end=6]
true
true
```

In AAABBC with target AABC, the first A is surplus. Removing it leaves [1,6), AABBC, of length five. Removing the next A breaks coverage. In a with target aa, the target is longer, so no range is possible. A target character absent from the source leaves missing positive throughout.

## Common mistakes and limits

A set loses duplicate requirements. Decrementing missing for every incoming copy lets surplus pretend to satisfy other missing letters. Increasing missing for every removal throws away valid surplus windows. Recording after removal can miss the last valid candidate. Replacing the shrink loop with one if does not find the shortest cover for that right boundary.

The ordinary window proof needs inclusion-monotone coverage. An exact-count condition is different: expansion can introduce forbidden surplus. An ordered subsequence condition is different too. Frequency maps cannot distinguish ABC from CBA. The [comparison](../../comparisons/minimum-cover-vs-distinct-window.md) gives counterexamples and a selection rule.

[Practice](../../problem-sets/minimum-window-practice.md) has verified Hard 76 and Easy 383. The Easy exercise isolates multiset accounting; it does not itself require a minimum contiguous range. No Medium label is invented to fill a category. These rows remain separate from later string transformation, segmentation and edit-distance lessons.

## Revision questions

- What does a negative deficit mean, and why is it useful?
- Why is missing a count of copies rather than distinct keys?
- Why must a candidate be recorded before removing left?
- What monotonicity makes discarded starts safe?
- How can the total left-pointer work be linear with a nested loop?
- What changes when characters mean code points or grapheme clusters?
