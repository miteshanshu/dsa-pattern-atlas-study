# Longest Common Prefix Practice

[Strings](../05-strings/README.md) | [Repository root](../README.md)

## Easy, LeetCode 14 Longest Common Prefix

[Official problem](https://leetcode.com/problems/longest-common-prefix/) asks for the longest prefix shared by all input strings. Current constraints allow 1 through 200 strings, each length 0 through 200, with lowercase English letters in nonempty words. The ordinary judge uses `String longestCommonPrefix(String[] strs)`. Both published examples are checked locally: `[flower, flow, flight]` returns `fl`; `[dog, racecar, car]` returns the empty string.

This practises [vertical scanning](../patterns/common-prefix-vertical-scanning.md), with [sorting](../patterns/common-prefix-sorted-extremes.md) and [trie](../patterns/common-prefix-trie-chain.md) as separately explained alternatives. It does not require general subsequence DP. The common beginning must include every position before its end.

## Hints that reveal one step at a time

First, ask whether an answer can be longer than the shortest input. It cannot, because the answer must be a prefix of that word too.

Next, consider a position c. If one word is missing c or differs there, any answer including c fails. There is no reason to inspect later positions.

Finally, take the first word as the reference. Check every other word at each column, testing length before `charAt`. Return the first-word slice before the failed column, or the whole first word if every reference position passes.

![Diagram: Longest Common Prefix Practice](../05-strings/diagrams/longest-common-prefix-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Easy 14: one prefix for all words"] --> B["Validate the official lowercase contract"]
 B --> C["Accept a column only if every word matches"]
 C --> D["A missing or unequal unit ends the answer"]
 D --> E["Return slice before the failed column"]
```

</details>

[Editable source](../05-strings/diagrams/longest-common-prefix-practice.mmd).

## Original ordinary-judge solution

The official nonempty input contract makes `strs[0]` safe. This [standalone assembly](../05-strings/judge/longest-common-prefix/Solution.java) is separately compiled without the repository library. The reusable [library](../05-strings/src/main/java/atlas/strings/CommonPrefixes.java) additionally validates nulls and defines an empty-array result.

```java
class Solution {
    public String longestCommonPrefix(String[] strs) {
        for (int column = 0; column < strs[0].length(); column++) {
            char expected = strs[0].charAt(column);
            for (int row = 1; row < strs.length; row++) {
                if (column == strs[row].length() || strs[row].charAt(column) != expected)
                    return strs[0].substring(0, column);
            }
        }
        return strs[0];
    }
}
```

Before column c, every earlier column agrees across every word. A failing check proves that c cannot be included. Therefore the returned prefix is shared and maximal. Reaching the first word's end proves maximality for the same reason: no prefix of that word is longer than it.

With N words and S total code units, actual successful reads plus stop checks take O(N+S) time as an upper bound. O(N(L+1)) is a simpler bound using maximum length L. Extra working space is O(1) excluding the O(p) returned substring. We account for O(p) returned storage separately from the scan state.

## Boundaries worth checking

An empty string ends the answer immediately. A single string is its own answer. Duplicates preserve their whole value. `[ab, a]` must not read the shorter word at position 1. `[flower, flight, flow]` catches the error of comparing only the first and last unsorted words. `[flow, flower]` catches a missing trie terminal stop.

There is no Medium or Hard problem included merely to fill a category. The verified practice scope here is Easy 14. A harder design exercise is a dictionary supporting insertions, removals and repeated all-word prefix queries. It needs terminal multiplicities and subtree counts, which this one-shot implementation does not supply and does not claim to complete.

Run `mvn -pl 05-strings -am test`. The suite uses an independent `startsWith` candidate oracle, exhaustive binary triples, random code units and order permutations, null and ownership checks, official-sized cases and a 20000-unit trie chain. Local examples and tests do not claim online acceptance or a personal solve history.
