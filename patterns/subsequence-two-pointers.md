# Two pointers for order-preserving subsequence matching

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Central idea and recognition clues

Keep a frontier in each of two sequences. The candidate pointer describes how much has already been matched; the text pointer identifies the next available position. The clue is an order-preserving yes/no question with deletions allowed from the text. Adjacency is not required. No sorted order is assumed.

## Preconditions and why it works

Each match consumes one text position at most once. All candidate units have equal value to the existence objective, so the earliest feasible next match leaves at least as much remaining text as any later choice. Inductively it stays no later than every successful embedding. The [full proof](../explanations/subsequence-earliest-match-proof.md) also gives the loop invariant.

Do not confuse this with [sorted endpoint elimination](two-pointers.md) or [mirror reversal](string-reversal-two-pointers.md). They use the same number of variables but different reasons for moving them. A source-row-specific mapping preserves the earlier guides unchanged.

## Template implementation

```java
    public static boolean isSubsequence(String candidate, String text) {
        Objects.requireNonNull(candidate, "candidate");
        Objects.requireNonNull(text, "text");
        int matched = 0;
        for (int scanned = 0; scanned < text.length() && matched < candidate.length(); scanned++) {
            if (candidate.charAt(matched) == text.charAt(scanned)) matched++;
        }
        return matched == candidate.length();
    }
```

This exact template is in [Subsequences](../05-strings/src/main/java/atlas/strings/Subsequences.java). Use the owning class and Objects import. It accepts non-null arbitrary UTF-16 units, not only lowercase practice strings. Empty candidate succeeds and null input is rejected.

## Worked example and dry run

Candidate `abb`, text `abaxb`. Match a at 0, b at 1, skip a and x, then match b at 4. The matched frontier goes 0, 1, 2, 2, 2, 3. Candidate `bab` against `abb` fails: choosing b at 1 leaves no later a. Moving backward to reuse a at 0 would break the problem contract.

## Pattern-specific diagram

![Diagram: subsequence two pointers](../05-strings/diagrams/subsequence-two-pointers.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["matched prefix starts empty"] --> B["Read the next text unit"]
 B --> C["On equality: advance matched once"]
 C --> D["On mismatch: keep matched unchanged"]
 D --> E["Always consume this text position once"]
 E --> F["Stop when candidate complete or text exhausted"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-two-pointers.mmd).

## Complexity

At most n text positions are consumed, so O(n) worst-case time and O(1) auxiliary space. Candidate length does not multiply the scan. Empty candidate terminates in O(1). Returning witness positions adds O(m) output and allocation cost.

## Variants, mistakes and failure conditions

A witness stores each matched text index. A fixed-text index finds the next occurrence by binary search, but it still uses the same earliest-feasible rule. A known batch can share one text scan through waiting queues. [Compare those access patterns](../comparisons/subsequence-scan-vs-index.md).

Greedy existence does not count embeddings. Candidate `aa` has three distinct embeddings in text `aaa`, while greedy produces only one. It does not solve weighted matching or longest common subsequence optimization. Matching equal frequency multisets is also insufficient because order matters. Advancing candidate on mismatch, forgetting its end check or consuming one text position twice breaks the invariant.

## Alternatives and practice

Deletion enumeration is a correct small-input oracle. Boolean dynamic programming independently checks existence but stores unnecessary states for this contract. Longest common subsequence needs a different optimization recurrence and remains a later source row. [Easy 392 and Medium 792](../problem-sets/subsequence-checking-practice.md) have original explanations and tested solutions. [Substring search](../05-strings/notes/12-substring-search.md) is the alternative when adjacency is mandatory.

[Subsequence lesson](../05-strings/notes/13-subsequence-checking.md) | [Waiting buckets](subsequence-waiting-buckets.md)
