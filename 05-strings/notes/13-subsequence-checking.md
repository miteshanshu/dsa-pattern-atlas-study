# Subsequence Checking

[Strings](../README.md) | [Repository root](../../README.md)

## Match order without requiring a continuous block

A subsequence keeps some text positions in their original order. It may skip positions between matches. `ace` fits `abcde` at indices 0, 2 and 4. `aec` does not fit because c would have to come after e. A substring needs adjacent positions, so the earlier [substring-search lesson](12-substring-search.md) answers a different question.

I keep one pointer in the candidate and one in the text. A matching text unit advances both. A nonmatching one advances only the text pointer. Once the candidate is exhausted, later text cannot change success. If the text ends first, the unmatched candidate suffix cannot be supplied.

## Prerequisites and exact contract

Read [string traversal](01-string-traversal.md), [array boundaries](../../04-arrays/README.md) and [complexity](../../02-time-and-space-complexity/README.md). The dedicated [same-direction matching guide](../../patterns/subsequence-two-pointers.md) uses a different invariant from sorted pair elimination.

The reusable library accepts any non-null Java String and compares UTF-16 code units. Empty candidate is true, even against empty text. Nonempty candidate against empty text is false. No sorting, case folding, normalization or mutation occurs. A code-unit subsequence may select a single half of a surrogate pair. It is not a claim about whole Unicode code points or visible grapheme clusters. The official practice strings are lowercase English, where that distinction disappears. Null arguments throw NullPointerException before any result.

## Visual scan

![Diagram: 13 subsequence checking](../diagrams/13-subsequence-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Candidate ace; text abcde"] --> B["Match a at text position 0"]
 B --> C["Skip b; still need c"]
 C --> D["Match c at position 2"]
 D --> E["Skip d; match e at 4"]
 E --> F["All candidate units matched in order"]
```

</details>

[Editable source](../diagrams/13-subsequence-checking.mmd).

## First try selecting positions

Enumerate every keep/delete choice for the n text positions, build the retained sequence, and compare it with the m-unit candidate. Every subsequence comes from one such choice, so this is correct. There are 2^n choices and O(n+m) work per materialized comparison, with O(n+m) temporary storage. The test oracle uses this deliberately slow method only for small texts. Recursively trying every possible match position also repeats branches. Neither is needed for one existence question.

## Earliest matches leave the most room

Suppose a successful embedding uses positions p0, p1 and so on. The greedy first position g0 is the earliest match, so g0 <= p0. If gj <= pj, the next feasible solution position pj+1 is later than gj too. Greedy chooses its next match no later than pj+1. Induction shows every greedy match is no later than its corresponding successful match. Therefore greedy cannot run out of space if any embedding exists. The [proof and failure cases](../../explanations/subsequence-earliest-match-proof.md) separate this existence argument from counting or optimization problems.

## Runnable Java

This exact method belongs to [Subsequences](../src/main/java/atlas/strings/Subsequences.java). It needs its owning class and imports.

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

The text index never moves backward and each iteration consumes one text unit. The matched index advances only on equality. Test the candidate bound before charAt, especially when the candidate is empty.

## Dry run

| Text position and unit | Next needed | Result |
| --- | --- | --- |
| 0, a | a | Match, 1 unit done |
| 1, b | c | Skip, still 1 done |
| 2, c | c | Match, 2 done |
| 3, d | e | Skip, still 2 done |
| 4, e | e | Match, all 3 done |

For candidate `aa` against text `a`, the one equality advances matched only to 1. The same text position cannot be used again. For `aec`, a matches at 0 and e at 4, leaving no position for c.

## Witnesses and repeated candidates

The [worked trace](../../worked-examples/subsequence-frontier-trace.md) uses embedding(candidate,text), which returns the earliest increasing int positions or null on failure. An empty candidate returns a new empty array. Returned arrays do not alias later calls. Existence alone needs no output array.

For many candidates against one unchanged text, [position-list indexing](../../comparisons/subsequence-scan-vs-index.md) avoids scanning all text for every candidate. For one batch known upfront, a [waiting-bucket guide](../../patterns/subsequence-waiting-buckets.md) advances each word only when its next letter arrives. These are follow-up extensions, not extra PDF source rows marked complete.

## Complexity and limits

With candidate length m and text length n, the boolean scan uses O(n) worst-case time and O(1) auxiliary space. Empty candidate or text can terminate immediately. Successful scans may stop before n, but adversarial failure can consume all n even when m is small. The witness allocates m positions, so its time is O(n+m) and returned space O(m). Neither method finds a longest common subsequence, a contiguous window or the number of embeddings.

## Edge cases and mistakes

Repeated letters require distinct increasing positions. Do not increment the candidate pointer on a mismatch. Do not reset it after skipped text as if matching a substring. Do not sort either input. Character counts alone lose order, as `ba` against `ab` shows. Do not reverse the two method arguments. Empty input is not a reason to index position zero before checking the bound.

## Practice

The [practice guide](../../problem-sets/subsequence-checking-practice.md) contains verified Easy 392 Is Subsequence and Medium 792 Number of Matching Subsequences. It gives increasing hints, original solutions and ordinary Java 17 judge files. No online acceptance is claimed. A Hard problem is not added merely to fill a label.

## Revision and interview questions

State the consumed text prefix and the matched candidate prefix. Equality consumes one unit from each; mismatch consumes only text. Earliest positions dominate later choices for unweighted existence.

Why does choosing the first available match never hurt? What changes if I need the number of embeddings? Why does `aa` need two text positions? How would I answer a billion candidate queries against fixed text? Why can a Java code-unit match split a surrogate pair? The [proof](../../explanations/subsequence-earliest-match-proof.md) and [comparison](../../comparisons/subsequence-scan-vs-index.md) answer these separately.

## Run and related concepts

From the repository root run `mvn -pl 05-strings -am test`, then `java -cp 05-strings/target/classes atlas.strings.SubsequenceDemo`. The demo prints `true`, `[0, 2, 4]`, `false` and `3`. [Tests](../src/test/java/atlas/strings/SubsequencesTest.java) use deletion masks and an independent Boolean dynamic-programming oracle. Longest Common Subsequence remains a later, unfinished source row. [String reversal](02-string-reversal.md) uses mirror positions, not this earliest-match proof.
