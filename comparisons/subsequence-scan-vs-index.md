# Subsequence scan, position index or waiting buckets

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Choose from the access pattern

All three methods enforce increasing text positions and compare equality. They differ in what is reused. A direct scan has no setup. A position index reuses one unchanged text across independent online requests. Waiting buckets share one text pass across a batch already available together. None of these counts all embeddings of a single word.

## Decision diagram

![Diagram: subsequence scan vs index](../05-strings/diagrams/subsequence-scan-vs-index.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["What is reused?"] --> B["One candidate: scan text directly"]
 B --> C["Many online candidates: index fixed text positions"]
 C --> D["One known lowercase batch: waiting buckets"]
 D --> E["Need adjacency: use substring search instead"]
 E --> F["Need counts of embeddings: different recurrence"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-scan-vs-index.mmd).

## One candidate

The direct [two-pointer scan](../patterns/subsequence-two-pointers.md) costs O(n) worst-case time and O(1) auxiliary space. It is usually the clearest choice for Easy 392. Repeated independent scans cost O(qn) in the worst case for q words. Early success helps particular inputs, not the bound.

## Many online requests against fixed text

[Subsequences.Index](../05-strings/src/main/java/atlas/strings/Subsequences.java) groups each UTF-16 unit's text positions in increasing arrays. A query starts with nextAllowed = 0. For each candidate unit it binary-searches the first occurrence >= nextAllowed. Missing unit or exhausted positions means false. After selecting position p it sets nextAllowed = p+1, so repeated letters cannot reuse p.

For text `ababa`, a has positions [0,2,4] and b [1,3]. Candidate `baa` selects b at 1, a at 2, a at 4. Candidate `baaa` fails on its third a. The same earliest-match induction proves the selected positions are safe. Every query has its own local cursor, so one query cannot consume another's positions.

Construction is O(n+U) expected time and O(n+U) space for U distinct code units using HashMap lookup. Temporary boxed lists and final int arrays coexist during construction but remain O(n+U). Query time is O(m times (1 + log(n+1))) expected including map lookup, with O(1) query workspace. The logarithm bounds binary searches in the occurrence arrays, not another full text scan. For empty fixed text, queries still have O(m) possible character checks in the general bound; an absent first unit returns immediately. The implementation exposes no mutable internal arrays. Rebuild if the source text changes.

A dense next-position table can give O(m) queries after O(n times alphabet-size) preprocessing and storage. For arbitrary UTF-16, multiplying by 65536 is often wasteful. That alternative is discussed here, not claimed as an implemented feature.

## A batch known upfront

[Waiting buckets](../patterns/subsequence-waiting-buckets.md) keep every incomplete word in the queue for its next required lowercase letter. Text `a` advances `a` once, but must not advance `aa` twice. Freezing each queue's pre-character size prevents one text position from being reused. Duplicated words remain separate occurrences and all contribute to the count.

Let w be the number of words and L their total length. Validating all lowercase input, initializing queues and advancing each word unit once costs O(n+L+w+26) time. There are at most w live waiting records, so O(w+26) auxiliary space beyond the input, even though up to O(L) short-lived records may be allocated over the run. No substring copies are made. Empty words count immediately in the library extension; official 792 words are nonempty.

## Preconditions and failure modes

The index supports arbitrary non-null UTF-16 units. The batch helper intentionally checks lowercase text and words before computing, and rejects null/other units. Both preserve input. A weighted best embedding, longest common subsequence or number of embeddings needs a different state/objective. Character counts cannot replace position order.

Repeated scans can be preferable when q is small or text changes. A fixed index does not support updates. Buckets cannot answer a new word after its text scan without rescanning or keeping an index. The [practice guide](../problem-sets/subsequence-checking-practice.md) uses the direct scan for 392 and generation-safe queues for 792. Later Longest Common Subsequence and string compression source rows remain unfinished.

[Lesson](../05-strings/notes/13-subsequence-checking.md) | [Earliest-match proof](../explanations/subsequence-earliest-match-proof.md)
