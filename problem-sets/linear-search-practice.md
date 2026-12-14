# Linear search practice: positions, ranks and membership

[Linear search](../06-searching-algorithms/notes/01-linear-search.md) · [Searching](../06-searching-algorithms/README.md) · [Repository](../README.md)

Both selected problems are Easy and free in the official metadata checked on 24 November 2026. Their full statements, Java signatures and constraints were checked against the native official response. These are local implementations and tests, not online acceptance claims. No personal solve history is implied. Medium and Hard slots are intentionally not padded with loosely related problems.

## 2089. Find Target Indices After Sorting Array

[Official problem](https://leetcode.com/problems/find-target-indices-after-sorting-array/). Easy. Concepts: sequential traversal, frequency summary and sorted ranks. Return all target indices after non-decreasing sorting, in increasing index order. The published domain is `1 <= nums.length <= 100` and `1 <= nums[i], target <= 100`.

Hints: first distinguish the original coordinates from the sorted ones. Next try sorting a copy and collecting matches. Finally ask what determines only the equal block's beginning and length.

The [separate rank explanation](../worked-examples/linear-search-sorted-ranks.md) develops both approaches. Count smaller values as `less` and target values as `equal`. Emit `[less, less+equal)`. Every smaller value precedes the equal block, and every larger value follows it, so the interval contains exactly the required positions. In `[1,2,5,2,3]`, target `2` gives `less=1`, `equal=2`, hence `[1,2]`. Targets `3` and `5` give `[3]` and `[4]`. Missing target `4` gives `[]`.

[Standalone Java solution](../06-searching-algorithms/judge/linear-target-indices/Solution.java). It compiles alone with the official method signature. [The checked wrapper](../06-searching-algorithms/src/main/java/atlas/searching/LinearSearchJudge.java) rejects values outside the published domain, while [the generic library](../06-searching-algorithms/src/main/java/atlas/searching/LinearSearch.java) accepts any integer and empty input. The standalone solution assumes official inputs and returns its own mutable list. The generic methods return immutable snapshots. Neither mutates the input.

The scan and emission take `Theta(n+k+1)` time and `O(k)` allocated list space for `k` outputs. Counters are constant space. The copied-sort baseline costs `O(n log n+n+k)` time and `O(n+k)` allocated space. Tests compare counting with independently sorted copies, including missing and repeated values and integer extremes in the generic domain.

## 2942. Find Words Containing Character

[Official problem](https://leetcode.com/problems/find-words-containing-character/). Easy. Concepts: outer sequential traversal, inner membership scan, local early exit. Return word indices containing character `x`; any order is allowed. The official domain is `1..50` words, each `1..50` lowercase English letters, and lowercase English `x`.

Hints: scan each word independently. Ask whether a second occurrence in the same word should add another index. Stop that word's character loop after its first match, then continue with the next word.

The [separate nested trace](../worked-examples/linear-search-prefix-and-stop.md) explains the exits. The outer loop processes words in increasing index order. The inner loop rejects character positions until it finds the target or exhausts the word. At a match, append the word index and break only the inner loop. Thus every qualifying word is added once and no nonqualifying word is added. Increasing output order is permitted even though not required.

`["leet","code"]`, `'e'` gives `[0,1]`. `["abc","bcd","aaaa","cbc"]`, `'a'` gives `[0,2]`; the four copies in `"aaaa"` still contribute only word index `2`. Target `'z'` gives `[]`.

[Standalone Java solution](../06-searching-algorithms/judge/linear-word-membership/Solution.java). The official signature returns `List<Integer>` even though the statement calls the answer an array. The standalone assumes official inputs. The checked wrapper validates the complete domain; the generic method permits empty strings and arrays but rejects null elements. Its `char` target is a UTF-16 unit, not a grapheme. That distinction does not affect lowercase-English official inputs.

For `w` words and total code-unit length `L`, membership plus generic reference validation is `O(w+L)` worst-case time. The output and temporary construction allocate `O(k)` for `k` matching words. When every nonempty word matches its first character, membership is `O(w)`; the outer loop cannot stop because later words may match too. When every target is absent, every code unit is tested.

![Diagram: Sequential search reasoning](diagrams/linear-search-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read the requested coordinate system"] --> B["2089: positions after sorting"]
 B --> C["Count less and equal; emit sorted interval"]
 A --> D["2942: positions of matching words"]
 D --> E["Scan each word; stop its first match"]
 C --> F["Verify increasing answer and unchanged input"]
 E --> G["Verify one answer per matching word"]
```

</details>

## Local checks and further questions

Run `mvn -pl 06-searching-algorithms -am test` from the repository root. The tests include six published examples, a missing sorted target, official maximum sizes, domain rejection, exhaustive original-index arrays, sorted-rank oracles and binary-word membership. The isolated standalone adapters are checked separately from the Maven wrappers before publication.

Why does a count of equal values alone not identify their sorted positions? Why must the word solution break an inner loop rather than return? What changes if the request needs the character positions instead of word positions? Can a hash set answer original first indices without storing them? Write those contracts before proposing a faster data structure.

For comparison, a problem that explicitly requires logarithmic lookup cannot be solved to specification by a linear scan just because it produces correct values. That is a pattern-selection boundary, not a reason to claim the later binary-search material is finished.
