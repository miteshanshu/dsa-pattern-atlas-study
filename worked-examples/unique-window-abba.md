# The repeat outside the window

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Input and contract

Use `abba`. Return the earliest longest all-distinct substring as half-open UTF-16 offsets. Both `ab` and `ba` have length two, but the earliest contract chooses offsets `[0,2)`.

![Diagram: unique window abba trace](../05-strings/diagrams/unique-window-abba-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[a: left 0 length 1] --> B[ab: left 0 length 2]
 B --> C[Second b: previous 1]
 C --> D[Set left to 2]
 D --> E[Final a: previous 0]
 E --> F[Keep left at max of 2 and 1]
 F --> G[ba ties earliest ab]
 G --> H[Return offsets 0 to 2]
```

</details>

[Editable source](../05-strings/diagrams/unique-window-abba-trace.mmd).

## Last-position state after each read

At right 0, a has no previous position. Store a at 0. Left stays 0, length is 1, and best becomes `[0,1)`.

At right 1, b has no previous position. Store b at 1. Left stays 0, length is 2, and best becomes `[0,2)`.

At right 2, b previously occurred at 1. Store b at 2. Its previous copy is live, so left becomes max(0,2), which is 2. The live range is the single b at position 2. The earlier best stays.

At right 3, a previously occurred at 0. Store a at 3. Its previous position is outside `[2,3)`, so left becomes max(2,1), which remains 2. The live range is `ba`. Length 2 ties best, so strict comparison retains `[0,2)`.

Notice the map still held a at 0 before this last read. That was not a bug. The map is historical position state, not a set of live values. Comparing its saved position with left is what makes it safe.

## The same reads with a set

After a, the live set is {a}. After b, it is {a,b}. The second b conflicts. Remove the left a, then remove the old b. Left is now 2 and the set is empty. Add the new b. The last a is absent from the set, so no removal is needed. Add it and get {b,a}. The same earliest result survives.

The set removes two positions at one right endpoint. Total removals across the whole input are still bounded by the number of positions. No removed position can return as an index, although the same character value can enter later at a new position.

## Counterexamples worth tracing

With `dvdf`, clearing all state at the second d loses the suffix v that can remain. Correct repair leaves `vd`, then extends to `vdf`, length 3. With `pwwkew`, the output length is 3, not the stable-deduplicated length 4. A subsequence can skip a repeated w; a substring cannot skip it and reconnect the pieces.

With two different supplementary emoji sharing a high surrogate, the unit-based range can start inside a pair. Its unit length is not a count of displayed characters. The decoded variant returns length two for those two emoji. A combining letter-plus-accent still counts as two code points, so decoded equality is not grapheme equality either.

## Checks linked to the reasoning

[UniqueWindowsTest](../05-strings/src/test/java/atlas/strings/UniqueWindowsTest.java) compares exact earliest ranges with an independent every-pair candidate oracle over all ternary strings through length eight. The optimized methods do not compute the expected result for one another. A separate decoded-range oracle checks the code-point variant on generated strings, including malformed surrogate adjacency after construction. Official examples are local checks, not an online acceptance claim.

[Set guide](../patterns/distinct-window-set.md), [map guide](../patterns/last-seen-window-jump.md), [comparison](../comparisons/set-window-vs-last-seen.md) and [main note](../05-strings/notes/10-longest-substring-without-repeating-characters.md) connect the trace to the templates and proof.
