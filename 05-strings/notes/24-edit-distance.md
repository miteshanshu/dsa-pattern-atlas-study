# Edit Distance

[Strings chapter](../README.md) | [Repository root](../../README.md)

![Diagram: Three legal final operations over prefix states](../../05-strings/diagrams/24-edit-distance.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[State i,j: convert source prefix i to target prefix j] --> B{Either prefix empty?}
 B -->|yes| C[Insert j or delete i characters]
 B -->|no| E{Last characters equal?}
 E -->|yes| F[Keep: diagonal cost]
 E -->|no| G[One plus minimum]
 G --> H[Replace: diagonal]
 G --> I[Delete: above]
 G --> J[Insert: left]
```

</details>

## Count edits, not mismatched positions

I want to turn one string into another using the fewest single-character insertions, deletions and replacements. Every operation costs one. Keeping an equal character costs zero. This exact operation set defines Levenshtein distance. A different operation set is a different problem, even when the title still says string transformation.

For `cat` to `cut`, replacing `a` with `u` costs one. For `cat` to `at`, deleting the first character costs one, even though comparing equal positions reports several mismatches. Insertion and deletion shift later positions. That is why counting unequal positions is not enough.

Read [Longest Common Subsequence](14-longest-common-subsequence.md) for prefix states and [String Transformation](22-string-transformation.md) for operation-specific reasoning. [String Segmentation](23-string-segmentation.md) uses one boundary because its dictionary is fixed. Here the remaining work depends on positions in two strings, so the source mapping is **2D Dynamic Programming**. Its [detailed pattern](../../patterns/edit-distance-prefix-dp.md) derives the table separately.

## Begin with a recursive choice

Consider prefixes `a[0..i)` and `b[0..j)`. If one is empty, the only necessary work is inserting all `j` target characters or deleting all `i` source characters. Otherwise compare the last characters. Equal characters can be kept. Unequal characters leave three possible final operations. Replace the source character, delete it, or insert the target character.

A direct recursion explores each of these predecessors. Prefix lengths shrink on every call, so it terminates. But many branches ask for the same prefix pair. The library exposes this baseline as `distanceBrute`, only when the total input length is at most 12. A loose bound is `O(3^(m+n))` time and `O(m+n)` call stack. This bound is intentionally loose, not a claim that every call branches three ways. The size cap limits educational work, not Java's portable stack capacity.

## Define the state before writing the table

Let `dp[i][j]` be the minimum edits that convert the first `i` source characters into the first `j` target characters. Indices count characters, so source character `i-1` is the final character inside prefix `i`.

Set `dp[i][0]=i`, including `dp[0][0]=0`, and `dp[0][j]=j`. These cells are real answers. They are not sentinels or unreachable states. If the final characters agree, `dp[i][j]=dp[i-1][j-1]`. Otherwise use `1+min(dp[i-1][j-1], dp[i-1][j], dp[i][j-1])`.

The diagonal predecessor replaces the last source character with the last target character. Above deletes the last source character while keeping the same target prefix. Left inserts the last target character after converting the same source prefix to a shorter target prefix. The words above and left describe this particular table orientation. Swapping the axes changes the visual labels, not the mathematical problem.

## Why these choices are enough

An alignment pairs source and target characters, or pairs a character with a gap. A paired equal character is a free keep. A paired unequal character is a replacement. A source character against a gap is a deletion, and a target character against a gap is an insertion. Each alignment therefore describes a legal edit sequence with the same cost.

For unequal final characters, any optimal alignment ends with one of these three paid choices. Removing that final choice leaves the corresponding smaller prefix problem. If that smaller solution were not optimal, substituting a cheaper one would improve the whole solution. Taking the minimum of the three optimal predecessors is therefore both achievable and a lower bound on every valid alignment.

For equal final characters, there is an optimal alignment that pairs them. The standard prefix recurrence can also be written as the minimum of all three choices with diagonal cost zero. Insertion or deletion cannot beat this free diagonal: adding or removing one final character changes an edit distance by at most one, so the neighboring paid candidate is no cheaper. Thus keeping the matching pair is safe. This argument depends on ordinary unit costs, not arbitrary weighted operations.

Process rows from one to `m` and columns from one to `n`. Above and diagonal belong to an earlier row; left belongs to the current row but an earlier column. Every dependency is ready before the cell is written. Induction over this order proves that the final cell is the minimum full-string distance.

## Walk through cat and cut

The [full trace](../../worked-examples/edit-distance-prefix-trace.md) includes the complete table. The empty row is `0,1,2,3`. The `c` row is `1,0,1,2`. At source prefix `ca` and target prefix `cu`, the last characters differ. Diagonal is zero, above and left are one, so replacement gives one. The last `t` characters agree, carrying that one diagonally into the final cell.

An insertion example is `at` to `cat`. The empty source versus target `c` costs one. Keeping the later `a` and `t` leaves that insertion cost unchanged. A deletion example reverses the transformation. Empty to empty costs zero; empty to `abc` costs three. `a` to `b` costs one here, not the deletion-only answer of two.

## Runnable implementation and contract

[EditDistance](../src/main/java/atlas/strings/EditDistance.java) contains the bounded recursive baseline, full table, rolling row and minimum-cost alignment. [Demo](../src/main/java/atlas/strings/EditDistanceDemo.java), [JUnit tests](../src/test/java/atlas/strings/EditDistanceTest.java) and the [checked adapter](../src/main/java/atlas/strings/EditDistanceJudge.java) are compiled Java17 sources.

Both library inputs must be nonnull lowercase ASCII strings, each length `0..500`. Nulls fail with `NullPointerException`. Unsupported characters or excessive lengths fail with `IllegalArgumentException`. Both inputs are validated before an empty-input result is returned. Strings are not changed. The brute method also rejects total length above 12.

The library intentionally does not claim Unicode character support. Java `char` is a UTF-16 code unit, and many visible characters need multiple units or multiple code points. A Unicode-aware distance needs a clear unit and normalization policy. This lowercase contract avoids silently presenting code-unit edits as user-perceived character edits.

Run `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.EditDistanceDemo`. The [standalone judge solution](../judge/edit-distance/Solution.java) needs no project dependency. It uses the official problem's valid-input contract rather than adding library validation code.

## Reduce storage without losing the recurrence

Only the prior row and the newly computed left cell are needed for a distance value. In `distanceRolling`, `row[j]` initially holds the old above value, `row[j-1]` already holds the new left value, and a separate `diagonal` holds the old diagonal. Save above before replacing `row[j]`, then assign that saved value to diagonal for the next column.

Before a new row starts, save `row[0]` as the first diagonal and change `row[0]` to the new deletion boundary. Forgetting either action corrupts every later cell. The library puts the shorter string on the column axis because unit-cost distance is symmetric. This gives `O(min(m,n)+1)` auxiliary storage. Do not reuse that swap without checking symmetry for weighted insert/delete costs.

The [rolling-row guide](../../patterns/edit-distance-rolling-row.md) explains the overwrite invariant. Rolling rows retain the final value but discard the history needed by this batch's witness method. [The comparison](../../comparisons/edit-distance-vs-deletion-distance.md) explains when keeping the full table is the simpler choice.

## Recover one minimum alignment

`align` keeps the table and walks backward from `(m,n)`. Equal final characters emit KEEP. Otherwise it follows a predecessor whose value plus one equals the current cell. Ties prefer REPLACE, then DELETE, then INSERT. Reverse the collected steps to restore forward order.

Each step stores the consumed source character and produced target character, using an empty string for a gap. These are alignment columns, not indices into an already-mutated string. Concatenating all `before` fields must recreate the source. Concatenating all `after` fields must recreate the target. Counting non-KEEP steps must equal the distance. The tests verify all three properties and immutability of the returned list.

Each backward move decreases `i+j`, so it reaches the origin within `m+n` moves. Multiple minimum alignments can exist. This API returns one reproducible alignment; it does not promise a lexicographically smallest script. Its public record constructors check step shape and stated cost, not global optimality of arbitrary caller-created alignments. Optimality belongs to the result produced by `align`.

## Count time and space honestly

The full table allocates `(m+1)(n+1)` integers, including empty boundaries. Filling it takes `O((m+1)(n+1))` time, which includes the linear work when one input is empty. Validation reads `m+n` characters. Auxiliary space is `O((m+1)(n+1))`, with Java row-object overhead in addition to integer storage.

Rolling rows still compute every interior cell and have the same time bound. Their space is `O(min(m,n)+1)`. Alignment adds at most `m+n` step records and one-character strings; it still retains the full table. At the configured 500-character limit, the largest table has 251001 integer cells. No answer can exceed `max(m,n)`, so the arithmetic is safe in `int` under these bounds.

## Mistakes and useful boundaries

Do not add one when equal characters are kept. Do not leave the first row or column as zero. Do not confuse prefix length with last-character index. In a rolling row, saving the already-updated value as diagonal reads the wrong generation of state.

Adjacent transposition is not one of the allowed operations. `ab` to `ba` costs two, not one. Deletion-only distance does not allow the one-step replacement in `a` to `b`. Longest common substring is contiguous matching, not an edit metric. A greedy mismatch choice is unsafe because an insertion may align a long later suffix better than replacement.

For revision, I should be able to define the state without pointing at code, derive all three predecessors, explain the empty boundaries, identify every old/new value in a rolling row, and replay the witness without mutable indices. [Practice](../../problem-sets/edit-distance-practice.md) keeps the official statement and hints separate from the solution.

## Interview checks

**Why two positions?** A source prefix and a target prefix independently describe the remaining alignment. One index cannot generally capture both after insertions and deletions.

**Why not use LCS directly?** LCS gives deletion-only distance as `m+n-2L`, but replacement can be cheaper than one deletion plus one insertion. For `a` and `b`, those answers are one and two.

**Can rolling rows reconstruct this alignment?** Not with the simple implementation shown. It discards predecessors. Keep the full table for this method; linear-space reconstruction needs a separate divide-and-conquer derivation.

**Is the distance symmetric?** Yes for these unit-cost operations: reverse a legal edit sequence, exchanging insertion and deletion. Weighted or directed operations need their own proof.
