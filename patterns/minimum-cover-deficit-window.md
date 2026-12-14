# Minimum Cover with a Deficit Map

[Minimum Window Substring](../05-strings/notes/20-minimum-window-substring.md) | [Strings chapter](../05-strings/README.md) | [Repository root](../README.md)

## Recognize the direction of validity

Use this pattern when the answer is a shortest contiguous range covering a multiset of required items. Multiplicity matters, order does not, and adding an item cannot invalidate a covered range. The objective asks me to remove unnecessary prefix items after coverage is reached.

The target can contain duplicates. A map of signed deficits and a missing-copy total is enough. There is no need to compare two full maps after every pointer movement. The [worked BANC trace](../worked-examples/minimum-window-banc.md) explains the boundary changes with real values.

![Diagram: Signed deficits and the missing-copy invariant](../05-strings/diagrams/minimum-cover-deficit-pattern.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Deficit = need minus have
Only target keys stored"] --> B["Positive: copies missing
Zero: exact supply
Negative: surplus"]
 B --> C["Incoming required unit
Decrement its deficit"]
 C --> D["Old value positive?
Then missing decreases"]
 D --> E["Outgoing required unit
Inside valid shrink loop
Increment its deficit"]
 E --> F["Old value zero?
Then missing increases"]
```

</details>

## The invariant, with the update order visible

For each target key c, deficit(c)=need(c)-have(c) for the live window. Also missing=sum(max(deficit(c),0)). Initially have is zero, so the target frequency map and target length establish both facts.

On insertion, one deficit decreases by one. Its positive part decreases only if its old value was positive. On removal, one deficit increases by one. The shrink loop starts with missing zero, so every required deficit is nonpositive. Its positive part increases only when the old value was exactly zero. This is why the removal test can use before==0 here. It would not be a general update rule for arbitrary invalid-window removals.

Irrelevant characters have no required count and do not enter the map. Their removal is free for validity, though the pointer still advances. At all times missing==0 is equivalent to covering every required copy.

This is an exact excerpt of [MinimumWindows.java](../05-strings/src/main/java/atlas/strings/MinimumWindows.java), with its Range record, imports and requirements helper supplied by that file. The excerpt is not advertised as a standalone class.

## Template implementation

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

Every expansion preserves the invariant. While valid, the current range is a real candidate. The method records it before removing left, then repeats until validity breaks. The main lesson proves why these visited candidates suffice for a global minimum. A strict length improvement retains the earliest equal-length answer because future candidates have no earlier start.

## Cost and useful variants

For source length m, target length n and k distinct target units, map work is expected O(m+n), with O(k) live state. A fixed verified alphabet can replace the map with an array. That changes storage constants and removes hashing, not the window proof. An array indexed by 128 is not a drop-in replacement for this wider UTF-16 library.

Another representation keeps need and have separately and tracks how many distinct requirements are satisfied. Then the initial scalar is the number of distinct keys, and it changes only on threshold crossings. That representation is valid, but mixing its distinct-key scalar with the current missing-copy updates is a bug.

For a stream, the right boundary can arrive incrementally. Removing the left item still requires remembering which item is leaving, and returning the substring requires retained text or recoverable offsets. Streaming does not make that storage disappear.

## Failure conditions and alternatives

Do not apply this exact state to ordered matching, exact frequencies, negative-weight target sums or noncontiguous subsequences. A multiset forgets order. Exact frequencies can be broken by expansion. Negative numeric values break the usual sum-window monotonicity even if a similar pair of pointers appears plausible.

Use a fixed-size anagram window for equal-length permutations. Use a longest-valid window when the constraint is at most k distinct values. Use a restarting baseline when the input is tiny and clarity matters more than repeated work. Use subsequence matching or a different minimum-window subsequence algorithm if relative order is required.

[Practice](../problem-sets/minimum-window-practice.md) separates the full Hard window from the Easy counting prerequisite. [The comparison](../comparisons/minimum-cover-vs-distinct-window.md) explains when to shrink while valid and when to shrink while invalid.
