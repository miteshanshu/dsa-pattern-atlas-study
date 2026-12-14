# Longest Substring Without Repeating Characters

[Strings](../README.md) | [Repository root](../../README.md)

## Recognition starts with contiguity

A substring keeps adjacent positions. I need one longest contiguous range whose characters are all different. Removing repeated characters from the whole string is a different problem: `pwwkew` has longest valid substring `wke`, length 3, although removing later duplicates leaves `pwke`, length 4. That fourth character cannot be joined across a gap.

The source maps this row to Sliding Window + HashSet/HashMap. Both structures work, but they remember different things. A set remembers what is inside the live range. A last-seen map remembers where each character was most recently observed, including positions outside the current range.

## Visual repair

![Diagram: 10 longest substring without repeating characters](../diagrams/10-longest-substring-without-repeating-characters.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Start with empty live set] --> B[Read incoming unit]
 B --> C[Remove left units until incoming absent]
 C --> D[Add incoming unit]
 D --> E[Record only a longer range]
 E --> F[Repeat for remaining input]
 F --> G[Return earliest best offsets]
```

</details>

[Editable source](../diagrams/10-longest-substring-without-repeating-characters.mmd).

## Contract before the loop

`UniqueWindows.bySet` and `byLastSeen` accept a non-null Java string. They return a half-open range `[start,end)` in UTF-16 offsets. The range has no repeated UTF-16 unit. Empty input returns `[0,0)`. A null reference throws `NullPointerException`. Equal maximum lengths retain the earliest start. The original string is unchanged. A range is returned rather than copied text, so result storage is constant.

This contract matters for non-BMP text. Two emoji can share a high surrogate. The string containing U+1F600 followed by U+1F601 has four UTF-16 units but only two decoded code points. Its longest distinct UTF-16 range has length 3 and can start inside a surrogate pair. That is intentional for the unit-based API, not a safe display boundary. `codePointLength` instead counts Java-decoded code points. It does not perform Unicode normalization or split grapheme clusters. A base letter followed by a combining accent counts as two code points.

Read character traversal and membership before this lesson. A set answers membership, not multiplicity. It works here because the loop restores an all-distinct range before adding the incoming unit.

## Start with candidate ranges

The independent `byPairChecks` reference enumerates every start and end. It compares every pair of positions in a candidate range. A candidate is valid exactly when no pair contains equal units. This is a direct statement of the requirement and makes a useful test oracle.

There are O(n²) ranges and at most O(n²) pair checks per range, giving O(n⁴) worst-case time under a growing alphabet and O(1) auxiliary storage. Java's UTF-16 alphabet is bounded, which can limit the practical length of distinct ranges, but I do not use that bound to advertise this brute-force method as fast. Short tests keep it affordable. A more practical brute force could grow a fresh set from each start in expected O(n²) time, but that repeats work already done by the previous start.

## Set window: remove until the incoming unit is absent

[Dedicated set guide](../../patterns/distinct-window-set.md).

```java
    public static Range bySet(String text) {
        Objects.requireNonNull(text, "text");
        Set<Character> live = new HashSet<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            while (live.contains(incoming)) live.remove(text.charAt(left++));
            live.add(incoming);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

Maintain the live range `[left,right)` before reading position `right`. Its units are all distinct, and the set contains exactly those units. If the incoming unit already exists, remove the current leftmost unit and advance left. Repeat, because one removal might not remove the conflicting occurrence.

After the conflict leaves, add the incoming unit. The range ending at `right` is now distinct. It also starts as early as any distinct range ending there can start. Any earlier start would include the previous occurrence of the incoming unit, or would already have been invalid before this step.

The right pointer advances once per input unit. Each unit enters the set once and leaves at most once. Nested loops do not imply quadratic scanning here: left never moves backwards. HashSet operations give expected O(n) total time. The live set uses O(min(n,U)) storage, where U is the number of possible units. Hash behavior is an assumption behind the expected bound, not a guarantee of constant cost for every operation.

## Last-seen map: jump past the conflicting position

[Dedicated last-seen guide](../../patterns/last-seen-window-jump.md).

```java
    public static Range byLastSeen(String text) {
        Objects.requireNonNull(text, "text");
        Map<Character, Integer> last = new HashMap<>();
        int left = 0, bestStart = 0, bestLength = 0;
        for (int right = 0; right < text.length(); right++) {
            Integer previous = last.put(text.charAt(right), right);
            // A repeat outside the live window must not move left backwards.
            if (previous != null) left = Math.max(left, previous + 1);
            if (right - left + 1 > bestLength) {
                bestStart = left;
                bestLength = right - left + 1;
            }
        }
        return new Range(bestStart, bestStart + bestLength);
    }
```

For each incoming unit at `right`, look up its previous position, then store `right`. If that position is inside the live range, the new start must be one after it. If it is outside, it should do nothing.

The update is `left = max(left, previous + 1)`. The maximum is necessary. For `abba`, after reading the second `b`, left is 2. The last `a` was at 0, so assigning left to 1 would move backwards and admit the two `b` units again. Keeping left at 2 gives the valid suffix `ba`.

The map retains historical keys. It is not the same representation as the set of live units. Its storage is O(min(n,U)) for all units seen so far, even if the current range is tiny. Each position performs a bounded number of expected constant-time map operations, so total expected time is O(n). The returned range uses O(1) storage.

## Trace the stale-position trap

| Read position | Repair | Live range and earliest best |
| --- | --- | --- |
| 0, a | No previous a; left 0 | Live a, best a |
| 1, b | No previous b; left 0 | Live ab, best ab |
| 2, b | Previous b at 1; left 2 | Live b, best ab |
| 3, a | Previous a at 0 is stale; left stays 2 | Live ba, best ab |

Only a strictly longer range replaces the best. Replacing on equal length would choose the last tied answer, contradicting the earliest-start contract. Both are reasonable problem contracts, but the implementation and tests must agree on one.

## Why this repair rule works, and where it does not

Distinctness is preserved when a prefix is removed. Once an incoming repeat is removed from the live range, the remaining suffix can be extended safely. This one-way repair property is the reason a sliding window applies. The word "substring" alone is not enough.

For a subsequence, skipped positions are allowed and a contiguous window no longer models the answer. For a shortest covering substring, repeated occurrences can be required, so a plain set loses needed counts. For a target sum with negative values, shrinking after a large sum does not have the same monotone repair guarantee. Choose the invariant first, then the data structure.

## Practice and implementation

[Medium LeetCode 3](../../problem-sets/longest-distinct-substring.md) asks for length only. The separate page has verified current problem details, progressive hints, an original solution and an ordinary judge assembly. Easy and Hard labels are not invented for the same objective. The [worked trace](../../worked-examples/unique-window-abba.md) and [comparison](../../comparisons/set-window-vs-last-seen.md) expand the failure cases.

[UniqueWindows.java](../src/main/java/atlas/strings/UniqueWindows.java), [demo](../src/main/java/atlas/strings/UniqueWindowDemo.java), [adapter](../src/main/java/atlas/strings/UniqueWindowJudge.java) and [tests](../src/test/java/atlas/strings/UniqueWindowsTest.java) compile outside Markdown. Run `mvn -pl 05-strings -am test`. The demo prints `abc 3`, `b 1`, `wke 3` and `ab 2`. No example execution is described as an online acceptance.

The pair-check reference validates candidates independently of both optimized methods. Exhaustive ternary inputs, random arbitrary units, decoded-range oracles, nulls, empty input, tie order and large stress inputs exercise the contracts. The decoded length method is separately tested because unit-based correctness does not prove code-point correctness.

## Revision and interview questions

Why does this window apply? Distinctness survives prefix removal, and a repeated incoming value determines how far to repair. Why not a global seen set? Old occurrences can leave the range and become harmless. Why does max matter? An old map position outside the range cannot undo a newer left constraint. Why strict improvement? It keeps the earliest tied maximum.

Why is the set method expected linear despite nesting? Each position enters once and leaves at most once. Does HashMap membership equal live membership? No, historical keys stay, and positions decide whether they matter. Can I return substring text? Use the final range once, accepting output storage and the selected encoding contract. What does code-point length fail to model? Normalization equivalence and grapheme clusters.
