# Strings

[Repository root](../README.md)

## Topic introduction

A string problem starts with a choice of unit and alphabet. Java's UTF-16 positions, decoded code points and user-perceived characters are not interchangeable. I start with a direct scan before adding frequency state, two pointers, windows or matching algorithms. The source order and technique wording stay unchanged below. Rows 05.01 through 05.24 are locally reviewed.

## Source-ordered learning path

1. [String Traversal](notes/01-string-traversal.md). Locally reviewed teaching and code. Techniques preserved from source: Linear Scan, Character Processing.

2. [String Reversal](notes/02-string-reversal.md). Locally reviewed teaching and code. Techniques preserved from source: Two Pointers, Stack.

3. [Palindrome Checking](notes/03-palindrome-checking.md). Locally reviewed teaching and code. Techniques preserved from source: Two Pointers.

4. [Longest Palindromic Substring](notes/04-longest-palindromic-substring.md). Locally reviewed teaching and code. Techniques preserved from source: Expand Around Centre, Manacher's Algorithm.

5. [Anagram Checking](notes/05-anagram-checking.md). Locally reviewed teaching and code. Techniques preserved from source: Frequency Array, HashMap, Sorting.

6. [Group Anagrams](notes/06-group-anagrams.md). Locally reviewed teaching and code. Techniques preserved from source: HashMap + Sorted String / Frequency Signature.

7. [Character Frequency](notes/07-character-frequency.md). Locally reviewed teaching and code. Techniques preserved from source: Counting Array, HashMap.

8. [First Non-Repeating Character](notes/08-first-non-repeating-character.md). Locally reviewed teaching and code. Techniques preserved from source: Frequency Counting + Second Pass.

9. [Remove Duplicate Characters](notes/09-remove-duplicate-characters.md). Locally reviewed teaching and code. Techniques preserved from source: HashSet, Boolean Frequency Array.

10. [Longest Substring Without Repeating Characters](notes/10-longest-substring-without-repeating-characters.md). Locally reviewed teaching and code. Techniques preserved from source: Sliding Window + HashSet/HashMap.

11. [Longest Repeating Character Replacement](notes/11-longest-repeating-character-replacement.md). Locally reviewed teaching and code. Techniques preserved from source: Sliding Window + Frequency Counting.

12. [Substring Search](notes/12-substring-search.md). Locally reviewed teaching and code. Techniques preserved from source: Brute Force, KMP, Z Algorithm, Rabin-Karp.

13. [Subsequence Checking](notes/13-subsequence-checking.md). Locally reviewed teaching and code. Techniques preserved from source: Two Pointers.

14. [Longest Common Subsequence](notes/14-longest-common-subsequence.md). Locally reviewed teaching and code. Techniques preserved from source: Dynamic Programming.

15. [Longest Common Prefix](notes/15-longest-common-prefix.md). Locally reviewed teaching and code. Techniques preserved from source: Vertical Scanning, Sorting, Trie.

16. [String Compression](notes/16-string-compression.md). Locally reviewed teaching and code. Techniques preserved from source: Two Pointers, Run-Length Encoding.

17. [Valid Parentheses](notes/17-valid-parentheses.md). Locally reviewed teaching and code. Techniques preserved from source: Stack.

18. [String to Integer Conversion](notes/18-string-to-integer-conversion.md). Locally reviewed teaching and code. Techniques preserved from source: Parsing, State Tracking, Overflow Handling.

19. [String Rotation](notes/19-string-rotation.md). Locally reviewed teaching and code. Techniques preserved from source: Concatenation + Substring Search.

20. [Minimum Window Substring](notes/20-minimum-window-substring.md). Locally reviewed teaching and code. Techniques preserved from source: Variable Sliding Window + Frequency Map.

21. [Lexicographical Problems](notes/21-lexicographical-problems.md). Locally reviewed teaching and code. Techniques preserved from source: Character Comparison, Sorting, Greedy.

22. [String Transformation](notes/22-string-transformation.md). Locally reviewed teaching and code. Techniques preserved from source: Greedy, Two Pointers, Dynamic Programming.

23. [String Segmentation](notes/23-string-segmentation.md). Locally reviewed teaching and code. Techniques preserved from source: Word Break DP, Trie.

24. [Edit Distance](notes/24-edit-distance.md). Locally reviewed teaching and code. Techniques preserved from source: 2 D Dynamic Programming.

## Current teaching and runnable code

[Linear scan](../patterns/string-linear-scan.md), [character processing](../patterns/string-character-processing.md), [worked prefix states](../worked-examples/string-units-and-prefix-state.md), [unit/contract comparison](../comparisons/string-traversal-units.md), and [verified practice](../problem-sets/string-traversal-and-processing.md).

[StringTraversal](src/main/java/atlas/strings/StringTraversal.java) counts units or decoded values, converts only ASCII uppercase letters and validates English last-word inputs. [The demo](src/main/java/atlas/strings/StringTraversalDemo.java) prints 2,1, hello!, 4 on separate lines. [Tests](src/test/java/atlas/strings/StringTraversalTest.java) include exhaustive and seeded checks. [709 assembly](judge/string-traversal-709/Solution.java) and [58 assembly](judge/string-traversal-58/Solution.java) compile independently.

From the repository root, use `mvn -pl 05-strings -am test`. With Java 17 available, compile a judge file with `javac -d /tmp/string-709 05-strings/judge/string-traversal-709/Solution.java`. No online acceptance is claimed.

## Pattern recognition and revision

Use one scan when a small state describes the processed prefix. State the unit before the predicate. Prove bounds and progress separately from the result invariant. Count the output buffer in a conversion's space cost. Keep later source rows separate even when a prerequisite appears here.


## Reversal approaches

[String Reversal](notes/02-string-reversal.md) compares [symmetric destinations](../patterns/string-reversal-two-pointers.md) with [stack order](../patterns/stack-reversal-order.md). [Contract comparison](../comparisons/string-reversal-contracts.md), [boundary traces](../worked-examples/string-reversal-boundaries.md) and [practice344](../problem-sets/string-reversal.md) separate unit mutation, decoded-value outputs, workspace and malformed-surrogate behavior. The [compiled class](src/main/java/atlas/strings/StringReversal.java), [demo](src/main/java/atlas/strings/StringReversalDemo.java), [tests](src/test/java/atlas/strings/StringReversalTest.java) and [ordinary assembly](judge/string-reversal-344/Solution.java) are independent of the notes. Run `mvn -pl 05-strings -am test`. Only 05.02 adds coverage; later rows stay planned.


## Palindrome checking approaches

[Palindrome Checking](notes/03-palindrome-checking.md) retires matched outer positions with [two-pointer frontiers](../patterns/palindrome-matched-frontiers.md). Its [contract comparison](../comparisons/palindrome-contracts.md), [boundary traces](../worked-examples/palindrome-boundaries.md) and [verified practice](../problem-sets/palindrome-checking.md) separate raw UTF-16 units, Java-decoded values, printable-ASCII filtering and at most one unit deletion. The existing [Two Pointers guide](../patterns/two-pointers-boundaries.md) remains mapped; this guide adds a focused proof.

[Palindromes](src/main/java/atlas/strings/Palindromes.java), [adapters](src/main/java/atlas/strings/PalindromeJudges.java), [demo](src/main/java/atlas/strings/PalindromeDemo.java) and [tests](src/test/java/atlas/strings/PalindromesTest.java) compile independently of the prose. Run `mvn -pl 05-strings -am test`. The standalone [125 assembly](judge/valid-palindrome-125/Solution.java) and [680 assembly](judge/valid-palindrome-ii-680/Solution.java) pass all six official examples locally. No online acceptance is claimed. Five editable Mermaid diagrams and matching PNG images are embedded beside their explanations. Only 05.03 adds coverage here. Longest Palindromic Substring and later rows remain planned. Earlier checkpoint paragraphs describe their own historical scope.


## Longest Palindromic Substring approaches

[Longest Palindromic Substring](notes/04-longest-palindromic-substring.md) covers centre expansion and clipped mirror radii. The [selection guide](../patterns/manacher-selection.md), [contract comparison](../comparisons/longest-palindrome-contracts.md), [radius trace](../worked-examples/longest-palindrome-radii.md) and [verified practice](../problem-sets/longest-palindrome-practice.md) distinguish odd/even centres, unit/point equality, earliest ties and half-open original offsets.

[LongestPalindromes](src/main/java/atlas/strings/LongestPalindromes.java), [adapter](src/main/java/atlas/strings/LongestPalindromeJudge.java), [demo](src/main/java/atlas/strings/LongestPalindromeDemo.java) and [tests](src/test/java/atlas/strings/LongestPalindromesTest.java) compile independently of the prose. Run `mvn -pl 05-strings -am test`. One ordinary [5 assembly](judge/longest-palindromic-substring/Solution.java) passes both official examples locally. No online acceptance is claimed. Five distinct editable/static diagrams accompany this row. Only 05.04 adds coverage. Anagram Checking and later rows remain planned. Earlier checkpoint paragraphs describe their own historical scope.


## Anagram checking approaches

[Anagram Checking](notes/05-anagram-checking.md) compares multiplicities, not positions. Separate [frequency-array](../patterns/anagram-frequency-array.md), [HashMap](../patterns/anagram-hashmap-counts.md) and [sorting](../patterns/anagram-sorted-copies.md) guides cover the three exact source techniques. The [contract comparison](../comparisons/anagram-contracts.md), [worked counts](../worked-examples/anagram-balances.md) and [practice242](../problem-sets/anagram-checking.md) distinguish lowercase validation, UTF-16 units and Java-decoded values. No normalization or grapheme equivalence is assumed.

[Anagrams](src/main/java/atlas/strings/Anagrams.java), [adapter](src/main/java/atlas/strings/AnagramJudge.java), [demo](src/main/java/atlas/strings/AnagramDemo.java) and [tests](src/test/java/atlas/strings/AnagramsTest.java) compile independently of prose. Run `mvn -pl 05-strings -am test`. The ordinary [242 assembly](judge/valid-anagram/Solution.java) passes both official examples locally. Seven distinct editable/static diagrams accompany this row. Only 05.05 adds coverage. Group Anagrams and later rows remain planned. Earlier checkpoint paragraphs describe their historical scope.


## Group Anagrams approaches

[Group Anagrams](notes/06-group-anagrams.md) builds a reusable class key, then appends every original occurrence to its bucket. Separate [sorted-key](../patterns/group-anagrams-sorted-keys.md) and [frequency-key](../patterns/group-anagrams-frequency-keys.md) guides cover both choices in the exact source mapping. The [comparison](../comparisons/group-anagram-keys.md), [bucket trace](../worked-examples/group-anagram-buckets.md) and [practice 49](../problem-sets/group-anagrams.md) distinguish immutable keys, hash collisions, duplicate occurrences, first-seen order and UTF-16/decoded-value equality.

[AnagramGroups](src/main/java/atlas/strings/AnagramGroups.java), [adapter](src/main/java/atlas/strings/AnagramGroupJudge.java), [demo](src/main/java/atlas/strings/AnagramGroupDemo.java) and [tests](src/test/java/atlas/strings/AnagramGroupsTest.java) compile independently of prose. Run `mvn -pl 05-strings -am test`. The ordinary [49 assembly](judge/group-anagrams/Solution.java) passes all three official examples locally. Six distinct editable/static diagrams accompany this row. Only 05.06 adds coverage. Character Frequency and later rows remain planned. Earlier checkpoint paragraphs describe their historical scope.


## Character Frequency approaches

[Character Frequency](notes/07-character-frequency.md) builds exact multiplicity tables with a [counting array](../patterns/character-counting-array.md) or a [frequency map](../patterns/character-frequency-map.md). The [comparison](../comparisons/character-count-array-vs-map.md), [worked counts](../worked-examples/character-count-states.md) and [practice 383](../problem-sets/character-frequency.md) distinguish alphabet validation, result ownership, first-seen order, UTF-16 units and decoded values.

[CharacterFrequencies](src/main/java/atlas/strings/CharacterFrequencies.java), [adapter](src/main/java/atlas/strings/RansomNoteJudge.java), [demo](src/main/java/atlas/strings/CharacterFrequencyDemo.java) and [tests](src/test/java/atlas/strings/CharacterFrequenciesTest.java) compile independently of prose. Run `mvn -pl 05-strings -am test`. One ordinary [383 assembly](judge/ransom-note/Solution.java) passes all three official examples locally. Six distinct editable/static diagrams accompany this row. Only 05.07 adds coverage. First Non-Repeating Character and later rows remain planned. Earlier checkpoint paragraphs describe their historical scope.


## First Non-Repeating Character approaches

[First Non-Repeating Character](notes/08-first-non-repeating-character.md) separates global multiplicity from original occurrence order. The exact [Frequency Counting + Second Pass](../patterns/frequency-counting-second-pass.md) guide explains recognition and the two pass invariants. The [order comparison](../comparisons/unique-order-vs-frequency.md), [selection trace](../worked-examples/first-unique-trace.md) and [practice 387](../problem-sets/first-unique-character.md) show why prefix singletons, alphabet-order selection and suffix counts answer different questions.

[FirstUnique](src/main/java/atlas/strings/FirstUnique.java), [adapter](src/main/java/atlas/strings/FirstUniqueJudge.java), [demo](src/main/java/atlas/strings/FirstUniqueDemo.java) and [tests](src/test/java/atlas/strings/FirstUniqueTest.java) compile independently of prose. Run `mvn -pl 05-strings -am test`. The ordinary [387 assembly](judge/first-unique-character-in-a-string/Solution.java) passes all three official examples locally. Five distinct editable/static diagrams accompany this row. Only 05.08 adds coverage. Later rows remain planned. Earlier checkpoint paragraphs describe their historical scope.


## Remove Duplicate Characters approaches

[Remove Duplicate Characters](notes/09-remove-duplicate-characters.md) keeps the first occurrence of each value in input order. The existing [HashSet membership](../patterns/hash-set-membership.md) guide supplies the prefix invariant; the new [Boolean Frequency Array](../patterns/boolean-frequency-array.md) guide gives the direct-address template and domain checks. The [contract comparison](../comparisons/duplicate-removal-contracts.md), [trace](../worked-examples/stable-distinct-trace.md) and [Easy practice](../problem-sets/string-duplicates-removal.md) separate stable membership from counts, cancellation and smallest-subsequence objectives.

[StableDistinct](src/main/java/atlas/strings/StableDistinct.java), [adapter](src/main/java/atlas/strings/StableDistinctJudge.java), [demo](src/main/java/atlas/strings/StableDistinctDemo.java) and [tests](src/test/java/atlas/strings/StableDistinctTest.java) compile independently of prose. Run `mvn -pl 05-strings -am test`. The [ordinary judge assembly](judge/string-duplicates-removal/Solution.java) passed both current official examples locally. Five distinct editable/static diagrams accompany this row. Only 05.09 adds coverage. Later rows remain planned; earlier checkpoint counts describe their historical scope.


## Longest distinct substring approaches

[Longest Substring Without Repeating Characters](notes/10-longest-substring-without-repeating-characters.md) chooses a contiguous all-distinct range. [Set repair](../patterns/distinct-window-set.md) maintains exact live membership. [Last-seen jumps](../patterns/last-seen-window-jump.md) retain historical positions and never move left backwards. The [comparison](../comparisons/set-window-vs-last-seen.md), [abba trace](../worked-examples/unique-window-abba.md) and [Medium practice](../problem-sets/longest-distinct-substring.md) separate this objective from global deduplication, subsequences and covering windows.

[UniqueWindows](src/main/java/atlas/strings/UniqueWindows.java), [adapter](src/main/java/atlas/strings/UniqueWindowJudge.java), [demo](src/main/java/atlas/strings/UniqueWindowDemo.java) and [tests](src/test/java/atlas/strings/UniqueWindowsTest.java) compile independently. Run `mvn -pl 05-strings -am test`. The [ordinary judge assembly](judge/longest-substring-without-repeating-characters/Solution.java) passed all three current official examples locally. Six distinct editable/static diagrams accompany this row. Only 05.10 adds coverage. Later rows remain planned and earlier checkpoint counts describe historical scope.


## Replacement frequency windows

[Longest Repeating Character Replacement](notes/11-longest-repeating-character-replacement.md) derives minimum edits from width minus live maximum. The [pattern guide](../patterns/replacement-frequency-window.md), [exact versus historical comparison](../comparisons/exact-vs-historical-window-maximum.md), [stale-state trace](../worked-examples/replacement-stale-maximum-trace.md), [practice](../problem-sets/replacement-window-practice.md) and [exact template](../templates/replacement-window-template.md) keep a valid returned witness separate from a length-only bound.

[Implementation](src/main/java/atlas/strings/ReplacementWindows.java), [adapter](src/main/java/atlas/strings/ReplacementWindowJudge.java), [demo](src/main/java/atlas/strings/ReplacementWindowDemo.java), [tests](src/test/java/atlas/strings/ReplacementWindowsTest.java) and [ordinary judge](judge/longest-repeating-character-replacement/Solution.java) are separate runnable sources. Run `mvn -pl 05-strings -am test`. Six distinct editable/static diagrams accompany this row. Only 05.11 adds coverage. Later rows remain planned and earlier counts describe historical scope.


## Exact substring search

[Substring Search](notes/12-substring-search.md) compares direct enumeration, border reuse, Z boxes and verified rolling hashes. Four dedicated [brute-force](../patterns/substring-brute-force.md), [KMP](../patterns/kmp-border-search.md), [Z](../patterns/z-box-substring-search.md) and [Rabin-Karp](../patterns/verified-rabin-karp.md) guides explain their proofs and costs. The [worked trace](../worked-examples/substring-border-and-hash-trace.md), [comparison](../comparisons/substring-search-choices.md) and [practice](../problem-sets/substring-search-practice.md) include Easy 28, Medium 686 and Hard 214 with original tested solutions.

[Search library](src/main/java/atlas/strings/SubstringSearch.java), [reductions](src/main/java/atlas/strings/SubstringReductions.java), [adapter](src/main/java/atlas/strings/SubstringSearchJudge.java), [demo](src/main/java/atlas/strings/SubstringSearchDemo.java) and independent tests are runnable with `mvn -pl 05-strings -am test`. Eight distinct editable/static diagrams accompany this row. Only 05.12 adds coverage. Later rows remain planned and earlier counts describe historical scope.


## Subsequence checking

[Subsequence Checking](notes/13-subsequence-checking.md) keeps order while allowing skipped positions. The [two-pointer guide](../patterns/subsequence-two-pointers.md), [earliest-match proof](../explanations/subsequence-earliest-match-proof.md), [position-index comparison](../comparisons/subsequence-scan-vs-index.md), [worked witness trace](../worked-examples/subsequence-frontier-trace.md) and [waiting buckets](../patterns/subsequence-waiting-buckets.md) explain single, online and batch queries. [Practice](../problem-sets/subsequence-checking-practice.md) contains original Java 17 solutions for Easy 392 and Medium 792. Seven distinct editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.13 adds coverage. Earlier teaching stays unchanged. Later rows remain planned.


## Longest common subsequence

[Longest Common Subsequence](notes/14-longest-common-subsequence.md) chooses a best shared ordered sequence with gaps. The [prefix-pair DP guide](../patterns/prefix-pair-dynamic-programming.md), [memo/table/row comparison](../comparisons/lcs-memo-table-row.md), [table and witness trace](../worked-examples/lcs-prefix-table-trace.md) and [practice](../problem-sets/longest-common-subsequence-practice.md) explain state design, correctness, storage and deletion-only reductions. Five original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.14 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## Longest common prefix

[Longest Common Prefix](notes/15-longest-common-prefix.md) finds the beginning shared by every word. The [vertical scanning guide](../patterns/common-prefix-vertical-scanning.md), [scan/sort/trie comparison](../comparisons/common-prefix-scan-sort-trie.md), [three-approach trace](../worked-examples/common-prefix-three-approaches.md) and [practice](../problem-sets/longest-common-prefix-practice.md) explain column stopping, lexical extremes, trie branches and terminal flags. Seven original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.15 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## String compression

[String Compression](notes/16-string-compression.md) groups adjacent equal units. The [read/write invariant](../patterns/run-compression-read-write.md), [structured run guide](../patterns/structured-run-length-encoding.md), [boundary trace](../worked-examples/compression-read-write-trace.md), [contract comparison](../comparisons/run-compression-output-contracts.md) and [practice](../problem-sets/string-compression-practice.md) explain safe in-place writes, decimal counts and reconstruction limits. Six distinct editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.16 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## Valid parentheses

[Valid Parentheses](notes/17-valid-parentheses.md) uses ordered pending closing brackets. The [stack invariant](../patterns/bracket-obligation-stack.md), [crossed-pair trace](../worked-examples/bracket-stack-trace.md), [stack versus balance comparison](../comparisons/bracket-stack-vs-balance.md) and [practice](../problem-sets/valid-parentheses-practice.md) explain typed nesting, early failure and the single-type depth specialisation. Five distinct editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.17 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## Integer parsing

[String to Integer Conversion](notes/18-string-to-integer-conversion.md) separates an ASCII numeric-prefix grammar from the arithmetic policy. The [Parsing guide](../patterns/decimal-prefix-parsing.md), [State Tracking guide](../patterns/integer-parser-state-tracking.md) and [Overflow Handling guide](../patterns/decimal-overflow-handling.md) explain phased scans, first-digit handling and pre-operation signed bounds. The [boundary trace](../worked-examples/integer-parser-boundaries.md), [strict-parser comparison](../comparisons/prefix-parser-vs-java-integer.md) and [practice](../problem-sets/integer-parsing-practice.md) connect both original atoi implementations with int-only Reverse Integer. Seven distinct editable/static diagrams accompany the row. Run `mvn -pl 05-strings -am test`. Only 05.18 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## String rotation

[String Rotation](notes/19-string-rotation.md) keeps length and cyclic order separate from character counts. The [Concatenation + Substring Search guide](../patterns/rotation-concatenation-search.md) proves both directions of the doubled-window reduction. The [window trace](../worked-examples/string-rotation-windows.md), [search comparison](../comparisons/string-rotation-search-choices.md) and [practice](../problem-sets/string-rotation-practice.md) explain offset scans, concrete and virtual KMP, long endpoint arithmetic and nontrivial self-rotation for repeated blocks. [StringRotations](src/main/java/atlas/strings/StringRotations.java), its [checked adapter](src/main/java/atlas/strings/StringRotationJudge.java) and [demo](src/main/java/atlas/strings/StringRotationDemo.java) are independently runnable. Five original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.19 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## Minimum window substring

[Minimum Window Substring](notes/20-minimum-window-substring.md) minimizes a contiguous multiset cover. The [deficit pattern](../patterns/minimum-cover-deficit-window.md) proves missing-copy updates and the valid shrink loop. The [BANC trace](../worked-examples/minimum-window-banc.md), [window comparison](../comparisons/minimum-cover-vs-distinct-window.md) and [practice](../problem-sets/minimum-window-practice.md) separate multiplicity, validity direction and official contracts. [MinimumWindows](src/main/java/atlas/strings/MinimumWindows.java), the [checked adapter](src/main/java/atlas/strings/MinimumWindowJudge.java) and [demo](src/main/java/atlas/strings/MinimumWindowDemo.java) are independently runnable. Five original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.20 adds source coverage. Earlier teaching and code stay unchanged. Later rows remain planned.


## Lexicographical problems

[Lexicographical Problems](notes/21-lexicographical-problems.md) covers Character Comparison, Sorting and Greedy without treating them as interchangeable. The [feasible-prefix pattern](../patterns/lexicographical-feasible-prefix.md), [pair-order proof](../worked-examples/concatenation-pair-order.md), [tool comparison](../comparisons/lexicographical-comparison-sorting-greedy.md) and [practice](../problem-sets/lexicographical-practice.md) explain UTF-16/custom ranks, prefix rules, a transitive concatenation comparator and recoverable greedy deletions. [Lexicographical](src/main/java/atlas/strings/Lexicographical.java), [checked adapter](src/main/java/atlas/strings/LexicographicalJudge.java) and [demo](src/main/java/atlas/strings/LexicographicalDemo.java) run independently. Five original editable/static diagrams accompany the row. Run `mvn -pl 05-strings -am test`. Only 05.21 adds source coverage. Earlier teaching remains unchanged. Later rows remain planned.


## String transformation

[String Transformation](notes/22-string-transformation.md) starts with legal operations. The [directional matching guide](../patterns/directional-token-transformation.md) proves ordered two-pointer reachability and a constructive greedy schedule. The [worked legal moves](../worked-examples/string-transformation-legal-moves.md), [deletion DP](../patterns/deletion-only-transformation.md), [contract comparison](../comparisons/string-transformation-matching-vs-dp.md) and [practice](../problem-sets/string-transformation-practice.md) separate reachability, witnesses and minimum deletion cost. [StringTransformation](src/main/java/atlas/strings/StringTransformation.java), [checked adapters](src/main/java/atlas/strings/StringTransformationJudge.java) and [demo](src/main/java/atlas/strings/StringTransformationDemo.java) run independently. Six original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.22 adds source coverage. Earlier teaching remains unchanged. Later rows remain planned.


## String segmentation

[String Segmentation](notes/23-string-segmentation.md) treats source boundaries as a forward graph. The [Word Break DP guide](../patterns/word-break-boundary-dp.md), [Trie edge guide](../patterns/segmentation-trie-edges.md), [boundary and witness trace](../worked-examples/segmentation-boundary-trace.md), [comparison](../comparisons/segmentation-dp-vs-trie.md) and [practice](../problem-sets/string-segmentation-practice.md) separate reachability from match generation and minimum uncovered cost. [StringSegmentation](src/main/java/atlas/strings/StringSegmentation.java), [checked adapters](src/main/java/atlas/strings/StringSegmentationJudge.java) and [demo](src/main/java/atlas/strings/StringSegmentationDemo.java) run independently. Six original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.23 adds source coverage. Earlier teaching remains unchanged. Later rows remain planned.


## Edit distance

[Edit Distance](notes/24-edit-distance.md) derives unit-cost insert/delete/replace alignment. The [2D prefix DP guide](../patterns/edit-distance-prefix-dp.md), [rolling-row guide](../patterns/edit-distance-rolling-row.md), [full trace](../worked-examples/edit-distance-prefix-trace.md), [operation comparison](../comparisons/edit-distance-vs-deletion-distance.md) and [verified practice](../problem-sets/edit-distance-practice.md) separate state derivation from storage compression. [EditDistance](src/main/java/atlas/strings/EditDistance.java), [adapter](src/main/java/atlas/strings/EditDistanceJudge.java) and [demo](src/main/java/atlas/strings/EditDistanceDemo.java) are runnable. Six original editable/static diagrams accompany this row. Run `mvn -pl 05-strings -am test`. Only 05.24 adds source coverage. Earlier teaching remains unchanged. The complete Strings chapter is now locally reviewed.
