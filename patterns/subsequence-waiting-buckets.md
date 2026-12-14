# Share a text scan with waiting subsequence buckets

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Central idea and recognition

When many known words must be checked against one text, do not scan the whole text separately for each word. Keep each incomplete word in the queue for its next required letter. Each text character advances only the words that were already waiting for that letter. This is a batch organization of the same earliest-feasible subsequence frontier, not counting embeddings.

## Preconditions and typical problems

The implemented helper accepts lowercase English text and words. It rejects null or other units and leaves input unchanged. Empty words count once per array occurrence as an explicit library extension. Official Medium 792 requires nonempty lowercase words. Duplicate strings remain independent array entries; a set would undercount them.

## Why it works

After processing a text prefix, each incomplete word records the length of the longest prefix it can match there. It waits for the next required character. Other text letters cannot extend it. A matching letter extends it exactly once, just as the single-word scan does. The earliest-match proof establishes that this frontier cannot lose a possible embedding.

The difficult part is the same-letter requeue. A word such as `aa` waiting for a must move to the a queue again after its first match. That new state must not consume the very same text position. Freeze the old queue size before processing this character. Remove exactly that many states from the front; any newly added state sits behind them for a later text position.

## Template implementation

The record `Waiting(String word, int next)` stores a reference, not a copied suffix. Its next index is the next needed character. This exact method belongs to [MatchingSubsequences](../05-strings/src/main/java/atlas/strings/MatchingSubsequences.java), which supplies imports, the record and the lowercase validator.

```java
    public static int countLowercase(String text, String[] words) {
        requireLowercase(text);
        Objects.requireNonNull(words, "words");
        List<ArrayDeque<Waiting>> buckets = new ArrayList<>(26);
        for (int i = 0; i < 26; i++) buckets.add(new ArrayDeque<>());
        int completed = 0;
        for (String word : words) {
            requireLowercase(word);
            if (word.isEmpty()) completed++;
            else buckets.get(word.charAt(0) - 'a').addLast(new Waiting(word, 0));
        }
        for (int i = 0; i < text.length(); i++) {
            ArrayDeque<Waiting> ready = buckets.get(text.charAt(i) - 'a');
            // Freeze this generation: the current text position can match only once per word.
            int readyBeforeCurrentPosition = ready.size();
            for (int j = 0; j < readyBeforeCurrentPosition; j++) {
                Waiting state = ready.removeFirst();
                int next = state.next() + 1;
                if (next == state.word().length()) completed++;
                else buckets.get(state.word().charAt(next) - 'a')
                    .addLast(new Waiting(state.word(), next));
            }
        }
        return completed;
    }
```

## Worked example and dry run

Text `a`, words containing a, aa, an empty string and a. The empty word contributes 1 at initialization. The a queue contains three records and generation size freezes at 3. The first a finishes, aa advances once and requeues with next = 1, and the second a finishes. The requeued aa record is outside the frozen generation. The answer is 3, with aa still incomplete.

## Pattern-specific diagram

![Diagram: subsequence waiting buckets](../05-strings/diagrams/subsequence-waiting-buckets.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Words a, aa, empty, a; text a"] --> B["Empty word completes immediately"]
 B --> C["Three states wait in a bucket"]
 C --> D["Freeze generation size at 3"]
 D --> E["Two a words finish; aa waits for another a"]
 E --> F["Total complete is 3, not 4"]
```

</details>

[Editable source](../05-strings/diagrams/subsequence-waiting-buckets.mmd).

## Complexity and storage

Let n be text length, w the number of words and L their total length. Validation and initialization cost O(n+L+w+26). Each word character can advance once at most, so processing costs O(n+L). Total time is O(n+L+w+26). There are at most w live waiting records across 26 queues, giving O(w+26) auxiliary space beyond inputs. Completed records leave the queues. The total number of record allocations may be O(L), which is different from maximum live memory. The int result is at most words.length.

## Variants and alternatives

A [position index](../comparisons/subsequence-scan-vs-index.md) is preferable for online words arriving after the text scan. Direct scanning is simpler for one word. A generic character-to-queue map could support a larger alphabet, but this implemented helper deliberately checks lowercase instead of indexing arbitrary chars into 26 buckets. Duplicate aggregation can reduce work for repeated words, but is not needed for the stated bound and is not claimed here.

## Mistakes and failure conditions

Draining a queue until empty reuses a text position. Iterating a queue while modifying it can fail or process the wrong generation. Copying every remaining suffix repeatedly introduces extra character-copy work. Deduplicating without multiplicity changes the count. Counting empty strings through charAt(0) fails. This does not count multiple embeddings of one word, even when repeated text permits several.

## Practice and checks

[Medium 792](../problem-sets/subsequence-checking-practice.md) has an ordinary standalone Java 17 solution and both official examples. Exhaustive binary batches compare with keep/delete enumeration. Separate tests cover empty words, duplicate occurrences, invalid/null input, same-letter requeues and 5000 words against 50000 text letters. No online acceptance is claimed.

[Single-word guide](subsequence-two-pointers.md) | [Lesson](../05-strings/notes/13-subsequence-checking.md) | [Earliest proof](../explanations/subsequence-earliest-match-proof.md)
