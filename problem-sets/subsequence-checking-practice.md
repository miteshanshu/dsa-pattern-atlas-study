# Subsequence checking practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Contracts before choosing a method

These are real official LeetCode problems, checked 24 November 2026. The statements, examples, constraints, metadata and Java signatures were checked at their official pages. Solutions and explanations below are original. Standalone files are compiled separately because each judge expects a class named Solution. No online acceptance or personal solve history is claimed.

## Practice map

![Diagram: subsequence checking practice](../05-strings/diagrams/subsequence-checking-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["392: one fixed candidate"] --> B["Two forward frontiers"]
 B --> C["792: known batch of words"]
 C --> D["Wait by next letter; freeze each generation"]
 D --> E["Duplicates count separately"]
 E --> F["Local examples passed; no online acceptance claim"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-checking-practice.mmd).

## Easy, 392 Is Subsequence

[Official statement](https://leetcode.com/problems/is-subsequence/). The signature is `boolean isSubsequence(String s, String t)`. The candidate s has length 0 through 100, text t length 0 through 10000, and both contain lowercase English letters. Return whether s can be formed by deleting t positions while retaining order. Empty s is valid.

Pattern fit: one candidate, order matters, gaps allowed. The [two-pointer guide](../patterns/subsequence-two-pointers.md) applies without sorting. A brute-force keep/delete enumeration is correct but exponential in t length. The earliest greedy match leaves the most remaining text.

### Increasing hints

1. A mismatch does not invalidate earlier matches because text positions may be skipped.
2. Track only the next candidate position needed and the current text position.
3. Move the candidate pointer only on equality; succeed when it reaches s.length().

### Original standalone solution

```java
class Solution {
    public boolean isSubsequence(String s, String t) {
        int matched = 0;
        for (int scanned = 0; scanned < t.length() && matched < s.length(); scanned++) {
            if (s.charAt(matched) == t.charAt(scanned)) matched++;
        }
        return matched == s.length();
    }
}
```

[Ordinary source](../05-strings/judge/is-subsequence/Solution.java). The loop consumes each t position once at most and never indexes s after it is complete. Time is O(|t|) worst case and auxiliary space O(1). Official examples are (`abc`,`ahbgdc`) true and (`axc`,`ahbgdc`) false. A separate empty/repeated-letter test distinguishes `aa` against `a` from `a` against `aa`.

The follow-up fixes t and supplies very many future s strings. [Position lists with binary search](../comparisons/subsequence-scan-vs-index.md) reuse t without rescanning it for every query. The immutable index is compiled and tested in the library, not silently substituted into the simple ordinary solution.

## Medium, 792 Number of Matching Subsequences

[Official statement](https://leetcode.com/problems/number-of-matching-subsequences/). The signature is `int numMatchingSubseq(String s, String[] words)`. Text length is 1 through 50000, there are 1 through 5000 words, and each word length is 1 through 50. All letters are lowercase English. Count words[i] occurrences that are subsequences of s, not distinct strings and not the total number of embeddings.

Repeated individual scans cost O(w*n) worst-case time. Each word has its own next-needed pointer. Grouping those frontiers by needed letter means one text scan can advance them all. Read the [waiting-bucket proof](../patterns/subsequence-waiting-buckets.md) before the queue loop.

### Increasing hints

1. A word waiting for b has no work to do when an a arrives.
2. Put incomplete word states in 26 queues keyed by their next character.
3. Freeze the matching queue size before processing one text character. Requeued same-letter states must wait for a later character.

### Original standalone solution

```java
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

class Solution {
    private record Waiting(String word, int next) {}
    public int numMatchingSubseq(String s, String[] words) {
        List<ArrayDeque<Waiting>> buckets = new ArrayList<>(26);
        for (int i = 0; i < 26; i++) buckets.add(new ArrayDeque<>());
        for (String word : words) buckets.get(word.charAt(0) - 'a').addLast(new Waiting(word, 0));
        int completed = 0;
        for (int i = 0; i < s.length(); i++) {
            ArrayDeque<Waiting> ready = buckets.get(s.charAt(i) - 'a');
            int generationSize = ready.size();
            for (int j = 0; j < generationSize; j++) {
                Waiting state = ready.removeFirst();
                int next = state.next() + 1;
                if (next == state.word().length()) completed++;
                else buckets.get(state.word().charAt(next) - 'a')
                    .addLast(new Waiting(state.word(), next));
            }
        }
        return completed;
    }
}
```

[Ordinary source](../05-strings/judge/number-of-matching-subsequences/Solution.java). The record is supported by Java 17. This ordinary version relies on the official nonempty lowercase input guarantee; the reusable helper validates and separately supports empty words.

Let L be the total word lengths, n the text length, w the number of words. Each word unit advances at most once and each text position selects one queue. Time is O(n+L+w+26) and maximum live auxiliary space O(w+26), excluding input strings. O(L) records can be allocated over the full run, but only one per incomplete word is live in queues at a time. The count cannot exceed w, so int is sufficient.

### Examples and dry run

For `abcde` and [`a`,`bb`,`acd`,`ace`], a completes the first word and advances two others; b advances bb once; c advances acd and ace; d completes acd; e completes ace. bb still needs another b. Answer 3.

For `dsahjpjauf` and [`ahjpjau`,`ja`,`ahbwzgqnuk`,`tnmlanowax`], the first two words fit and the others do not, so answer 2. Text `a` with [`aa`] is a useful additional regression: it must return zero, not advance the same state twice on one text position.

## Validation and revision

All four official examples passed locally through ordinary separately compiled assemblies. The reusable helpers are also exercised by fifteen JUnit methods. The small exhaustive oracle enumerates retained text positions rather than copying the greedy code. Random UTF-16 existence checks use a Boolean table. The lowercase batch is compared against the deletion oracle over all binary texts through length seven and all binary words through length five. Official-size stress, duplicate occurrences, empty library words and invalid/null checks are separate.

No Hard problem is forced into this narrow lesson. Later Longest Common Subsequence is an optimization problem and remains unfinished in the source inventory. [The lesson](../05-strings/notes/13-subsequence-checking.md), [trace](../worked-examples/subsequence-frontier-trace.md) and [comparison](../comparisons/subsequence-scan-vs-index.md) explain the boundaries of these solutions.
