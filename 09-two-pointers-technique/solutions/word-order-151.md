# 151, reverse word order and restore each word

## Official contract

[Reverse Words in a String](https://leetcode.com/problems/reverse-words-in-a-string/) is Medium 151. The current official input has 1..10000 characters, English letters, digits and literal spaces. At least one word exists. Return the words in reverse order, separated by exactly one space, with no leading/trailing spaces. Each word's internal character order stays unchanged.

This is not whole-string reversal. For the sky is blue, reversing all units gives eulb si yks eht, which fails. Reverse each word as well to obtain blue is sky the. The mutable-language constant-space follow-up does not make this Java String method constant-space; the String input is immutable and the code allocates a working char array plus returned String.

## Two correct linear approaches

A buffered baseline scans from the end, skips spaces, finds each word and appends its original units forward. Add a separator only before a later output word. This uses linear output storage. The [library](../src/main/java/atlas/twopointers/ReversalSelection.java) includes wordsByBackwardScan so its result can be compared with the reversal composition under the same literal-space contract.

The native method below reverses its working array, restores each word interval, then copies restored words down into a single-space-separated prefix. It saves no list of words. Its scalar state is constant, but the whole String workflow still has O(n) storage. The optimization is removal of per-word token containers, not a false change from linear to constant total storage or an unsupported speed claim.

![Diagram: 151, reverse word order and restore each word](../diagrams/word-order-151.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["red then blue<br/>Outer and repeated spaces allowed"] --> B["Reverse complete working buffer<br/>eulb then der"]
 B --> C["Restore each source word<br/>blue then red"]
 C --> D["Copy words to committed prefix<br/>One separator, no outer spaces"]
 D --> E["Return blue red<br/>Ignore physical stale suffix"]
```

</details>

[Editable source](../diagrams/word-order-151.mmd).

## Complete native Java 17

```java
class Solution {
    public String reverseWords(String s) {
        java.util.Objects.requireNonNull(s, "s");
        char[] items = s.toCharArray();
        reverse(items, 0, items.length);
        int read = 0;
        int write = 0;
        while (read < items.length) {
            while (read < items.length && items[read] == ' ') read++;
            if (read == items.length) break;
            int start = read;
            while (read < items.length && items[read] != ' ') read++;
            reverse(items, start, read);
            if (write != 0) items[write++] = ' ';
            for (int at = start; at < read; at++) items[write++] = items[at];
        }
        return new String(items, 0, write);
    }

    private void reverse(char[] items, int from, int to) {
        for (int left = from, right = to - 1; left < right; left++, right--) {
            char saved = items[left];
            items[left] = items[right];
            items[right] = saved;
        }
    }
}
```

[Exact packaged adapter](../src/main/java/atlas/twopointers/adapters/reversal/Words151.java) participates in [JUnit](../src/test/java/atlas/twopointers/ReversalPracticeTest.java). Ordinary Solution needs no platform node class. Compile it separately from other native classes. Empty/all-space strings are local extensions; official input guarantees a word. Only literal spaces are separators, so tabs/newlines are not silently normalized by a broader regex.

## Trace normalization without erasing unread data

For two leading spaces, hello, one space, world, two trailing spaces, the whole reversed buffer has two leading spaces, dlrow, one space, olleh, two trailing spaces. Skip the leading spaces. Restore dlrow to world in its source interval, then copy it to prefix 0..4. Skip the source separator. Restore olleh to hello. Write one separator at 5, then hello at 6..10. Construct only the first 11 units: world hello.

For a good followed by three spaces then example, the restored words are emitted example,good,a with one output space each. Original spacing is not preserved because the official output explicitly normalizes it. The stale suffix of the working buffer is not part of the result.

## Correctness and progress

Whole reversal reverses word order and each word's internal units. Reversing each maximal non-space interval restores exactly that word's original sequence. Outer spaces and repeated separators remain spaces until compaction; they do not become word content.

Before a word is handled, earlier output holds the required words in order with one separator each. No earlier write has reached the next source word. For the first word write starts 0 and its source starts at or after0. For later words, at least one source space was consumed, so write+1 is no farther right than the next source start. After inserting one separator, copying forward targets only the current or an earlier source position. The unread suffix survives. Restore the entire current word before those copies because its old interval must still be available for reversal.

Each scan either consumes spaces or a nonempty word; read advances and never retreats. Each word's restoration/copy loops cover disjoint word intervals. Returning only [0,write) proves the normalized output, not merely a correct prefix followed by unspecified data.

## Complexity and checks

Whole reversal is linear. The total restored word lengths and copied word lengths are each at most n. Scanning spaces/words is linear too. Thus time O(n+1), not quadratic because loops are nested in the source text. Working char array O(n), returned String up to O(n), scalar state O(1). If an existing mutable char buffer is supplied instead, the library wordsInPlace returns the meaningful length with O(1) auxiliary state; that is a different owner contract.

Standalone native checks pass all three official examples, 30000 seeded official-domain random strings against a token-list oracle, and maximum official length 10000. Library tests additionally preserve exact units inside words, including surrogate fixtures, under the explicit literal-space policy. No Unicode segmentation or online acceptance claim follows.

Do not return new String(items) without the prefix length. Do not reverse only the words but leave word order unchanged. Do not overwrite a source word before restoring it. Do not copy assumptions from the single-space mutable word-array variant into this repeated-space String problem. [The comparison](../comparisons/reversal-placement-versus-elimination.md) keeps those contracts separate.

[Hints](../problem-sets/reversal-selection-practice.md) | [Source note](../notes/08-reverse-array-string.md) | [Chapter](../README.md) | [Root](../../README.md)
