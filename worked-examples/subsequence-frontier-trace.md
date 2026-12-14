# Trace subsequence frontiers and witnesses

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Inputs and meaning

I use candidate `aab` and text `aaababb`. A witness must contain three strictly increasing text indices whose units spell the candidate. The method returns the earliest greedy witness [0,1,3], not a substring boundary. It does not modify either input.

## Actual state changes

| Text position and unit | Needed | Change |
| --- | --- | --- |
| 0, a | a | Save 0; matched = 1 |
| 1, a | a | Save 1; matched = 2 |
| 2, a | b | Skip text only |
| 3, b | b | Save 3; matched = 3 |

The loop stops before indices 4, 5 and 6. Completion is already known. Returning earlier does not mean those positions do not exist; they simply cannot change a true existence answer.

## Diagram

![Diagram: subsequence frontier trace](../05-strings/diagrams/subsequence-frontier-trace.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["candidate aab; text aaababb"] --> B["Text 0 a: record position 0"]
 B --> C["Text 1 a: record position 1"]
 C --> D["Text 2 a: skip; need b"]
 D --> E["Text 3 b: record position 3"]
 E --> F["Return fresh witness 0, 1, 3"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-frontier-trace.mmd).

## Runnable witness method

```java
    public static int[] embedding(String candidate, String text) {
        Objects.requireNonNull(candidate, "candidate");
        Objects.requireNonNull(text, "text");
        int[] positions = new int[candidate.length()];
        int matched = 0;
        for (int scanned = 0; scanned < text.length() && matched < candidate.length(); scanned++) {
            if (candidate.charAt(matched) == text.charAt(scanned)) positions[matched++] = scanned;
        }
        return matched == candidate.length() ? positions : null;
    }
```

This exact method is compiled in [Subsequences](../05-strings/src/main/java/atlas/strings/Subsequences.java). The owning class supplies Objects and its other APIs. The returned int array is fresh on every call. A failed search returns null instead of a partially filled array that might look like a valid witness. Empty candidate returns an empty array.

## Failure trace

Candidate `aec`, text `abcde`. a matches at 0. b, c and d do not equal the next required e, so they are skipped. e matches at 4. The text is exhausted with matched = 2 < 3. Returning [0,4,0] would be wrong: the third cell is merely an unfilled default, not a usable match. The library returns null.

## The repeated-letter trap

Candidate `aa`, text `a`. At text position zero, one candidate a is consumed. The text pointer must move before another comparison. The second a has no text position, so the answer is false. A while loop that repeatedly advances candidate while staying on the same matching text unit would incorrectly accept every all-a candidate from one a.

The waiting-bucket extension has the same trap in a different form. With `a` and `aa` queued for a, processing the queue until empty would pull the requeued `aa` state again immediately. Snapshotting the queue length means only the states waiting before this text position can use it. Newly requeued states wait for a later position.

## Bounds and complexity

The scan consumes at most n text positions. The returned array allocates m cells, including on eventual failure, so the witness helper costs O(n+m) time and O(m) output/allocation space. Its O(m) memory is not attributed to the boolean method, which uses only two integer frontiers. Input strings remain shared immutable values.

## Checks and revision

Tests compare the witness existence result with deletion-mask enumeration for all 7905 selected binary candidate/text pairs. Every successful witness is checked for correct units and increasing indices. Explicit earliest examples, repeated letters, empty output, null rejection and returned-array independence are separate checks.

Why does [1,2,5] also spell `aab`? Its positions increase and match, but it starts later than greedy. Why is [0,1,1] invalid? One text position appears twice. Why does the scan skip text index 2? It contains a when the next mandatory unit is b. [The proof](../explanations/subsequence-earliest-match-proof.md) explains why that skip is forced.

[Lesson](../05-strings/notes/13-subsequence-checking.md) | [Comparison](../comparisons/subsequence-scan-vs-index.md) | [Practice](../problem-sets/subsequence-checking-practice.md)
