# Lexicographical practice

[Main guide](../05-strings/notes/21-lexicographical-problems.md) | [Feasible-prefix pattern](../patterns/lexicographical-feasible-prefix.md)

## Choose the operation before the algorithm

These official statements were checked on 24 November 2026. All three are free problem statements. Difficulty is the current statement metadata, not an estimate of how quickly anyone should solve them. No editorial or solution text was used to author the implementations.

![Diagram: lexicographical practice](../05-strings/diagrams/lexicographical-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["953: Verify word order
Ranks and prefix rule"] --> B["Test apple before app
Must reject"]
 B --> C["179: Rearrange numbers
Compare both pair outcomes"]
 C --> D["Test 12 with 121
Then test all zeros"]
 D --> E["316: Keep a subsequence
Recover larger letters later"]
 E --> F["Test an irreplaceable top
bbcaac gives bac"]
```

</details>

## 953. Verifying an Alien Dictionary

[Official statement](https://leetcode.com/problems/verifying-an-alien-dictionary/) · Easy · [Isolated Java](../05-strings/judge/lexicographical-alien-dictionary/Solution.java)

The signature is boolean isAlienSorted(String[] words, String order). There are 1 through 100 words, each length 1 through 20, and order has 26 lowercase English letters giving their alphabet order. Compare neighboring words under custom ranks, and reject a longer preceding word only when the shorter next word is its exact prefix.

The three official examples cover hello before leetcode under h-before-l, word/world/row failing under the supplied order, and apple before app failing under ordinary order. Add equal words, a one-word list and first/last alphabet ranks. The library additionally accepts empty words or sequence, but the [official adapter](../05-strings/src/main/java/atlas/strings/LexicographicalJudge.java) does not.

## 179. Largest Number

[Official statement](https://leetcode.com/problems/largest-number/) · Medium · [Isolated Java](../05-strings/judge/lexicographical-largest-number/Solution.java)

The signature is String largestNumber(int[] nums). There are 1 through 100 nonnegative integers, each at most one billion. The complete answer must be returned as a string. The official examples are [10,2] giving 210 and [3,30,34,5,9] giving 9534330.

Compare a+b against b+a, not their original magnitudes. Test [121,12], the tied pair [12,1212], duplicates, all zeros and the one-billion endpoint. State why adjacent swaps are safe and why the comparator cannot cycle. The library's wider nonnegative-int domain includes Integer.MAX_VALUE; the official adapter rejects that value because it exceeds the problem limit.

## 316. Remove Duplicate Letters

[Official statement](https://leetcode.com/problems/remove-duplicate-letters/) · Medium · [Isolated Java](../05-strings/judge/lexicographical-distinct-subsequence/Solution.java)

The signature is String removeDuplicateLetters(String s). Input length is 1 through 10000 and every unit is a lowercase English letter. Keep exactly one copy of each distinct letter, preserve relative order, and minimize the resulting sequence. The official examples are bcabc giving abc and cbacdcbc giving acdb. The statement notes it is the same task as 1081, so that duplicate statement is not counted as a separate practice problem here.

Test bbcaac giving bac: b cannot simply be deleted when no later copy is available. Also test one repeated letter, all distinct letters in reverse order and a long periodic alphabet. Sorting the distinct letters is not a valid baseline because it ignores subsequence feasibility. Enumerating small position subsets is a valid independent oracle.

## Run and inspect

From the repository root, use Java 17 and run mvn clean verify. Run atlas.strings.LexicographicalDemo with classpath 05-strings/target/classes after the build. It prints true, true, 9534330 and acdb on separate lines. Each isolated Solution.java is compiled in its own directory because all three intentionally use the platform's Solution class name.

These files were tested locally on official examples and boundary cases. They are not claims of an accepted online submission. The exact official statement content, metadata and Java signatures were preserved in the source evidence. Recheck the platform before a future submission if its contract changes.
