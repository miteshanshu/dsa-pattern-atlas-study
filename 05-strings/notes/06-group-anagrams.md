# Group Anagrams

[Strings](../README.md) | [Repository root](../../README.md)

## Topic introduction

Checking one pair answers a boolean question. Grouping many words needs something different. Each word must find the bucket for its whole anagram class. I do not want to compare it with every word already seen. I want one reusable description that ignores position but keeps every occurrence.

Source 05.06 maps Group Anagrams to HashMap plus Sorted String / Frequency Signature. Both key strategies get separate guides. This row does not complete the later Hashing chapter's Canonical Hashing row. That occurrence has its own source context and review.

## Why this concept exists

Suppose the input is eat, tea, tan, ate, nat, bat. The second word belongs with the first even though none of their positions match. A signature lets both words identify the same bucket. The map only locates that bucket. The signature decides what equality means.

The map's numeric hash is not the signature's full meaning. Different keys can have equal hash codes. Java still calls equality to distinguish them. Storing only a hash code would throw away information that grouping needs.

## Prerequisites and contracts

Read [Anagram Checking](05-anagram-checking.md), [map counts](../../patterns/anagram-hashmap-counts.md) and [sorted copies](../../patterns/anagram-sorted-copies.md). Know the difference between a Java String's UTF-16 units and its decoded code-point values. This library makes that distinction explicit.

All methods accept a nonnull String array with nonnull elements. Empty input produces no groups. Empty strings group together. Duplicate input occurrences stay in the result, even when they reference the same String object. The input array is not reordered or edited. Returned outer and inner lists are fresh and mutable; the immutable original Strings are shared safely.

`lowercaseFrequency` accepts only a..z and rejects anything else with IllegalArgumentException. It validates the complete input before constructing groups. `sortedUnits` and `pairwiseUnits` compare exact UTF-16 unit multisets. `sortedCodePoints` compares Java-decoded value multisets. Null input or a null element throws NullPointerException. No method folds case, ignores punctuation, normalizes accents or segments graphemes.

All four methods give a stronger order guarantee than the official problem requires. Groups appear in order of their first input occurrence. Members retain input order within a group. The map methods use LinkedHashMap for that guarantee. Do not replace it with HashMap while retaining the same documentation.

## Core explanation

An anagram relation is an equivalence relation under a fixed value definition. Every word matches itself, matching is symmetric, and matching through a third word implies matching each other. Therefore the input can be partitioned into disjoint classes. A canonical key must satisfy both directions of one claim. Equal multisets produce equal keys, and equal keys imply equal multisets.

Sorting copies gives one ordered arrangement for a multiset. Frequency counts give one vector indexed by a fixed alphabet. Both discard original positions, but neither discards multiplicity. A set of letters is not enough. aab and abb have equal presence sets but need different buckets.

![Diagram: 06 group anagrams](../diagrams/06-group-anagrams.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Read eat, tea, tan, ate"] --> B["Build one canonical key per word"]
 B --> C["aet bucket receives eat, tea, ate"]
 B --> D["ant bucket receives tan"]
 C --> E["Return original words, not keys"]
 D --> E
```

</details>

[Editable source](../diagrams/06-group-anagrams.mmd).

## Step-by-step working and dry run

| Input index | Original | Sorted key | Action | Current bucket |
|---|---|---|---|---|
|0|eat|aet|create group 0|eat|
|1|tea|aet|append to group 0|eat,tea|
|2|tan|ant|create group 1|tan|
|3|ate|aet|append to group 0|eat,tea,ate|
|4|nat|ant|append to group 1|tan,nat|
|5|bat|abt|create group 2|bat|

A key is not an output word. Returning aet instead of eat loses the requested original data. Two empty strings both have an empty sorted key and an all-zero frequency key. They still produce two members in one group, not one member.

## Brute-force approach

Keep a list of existing groups. For each word, compare it with the first member of each group. The first member represents that whole class. To compare a pair without sorting or counting, mark unused matching positions in the second word. Each occurrence can be consumed once. Matching all positions proves multiset equality.

The baseline `pairwiseUnits` is useful for tiny input and as an independent check. For N words of at most L units, there can be N groups, N squared representative comparisons and L squared unit work per comparison. O(N²L²) is a safe worst-case upper bound. Mismatches and unequal lengths can stop earlier. The temporary used array costs O(L). Output references cost O(N+G), where G is the number of groups. It does not need stored canonical keys.

## Optimised approaches and correctness

[Sorted keys](../../patterns/group-anagrams-sorted-keys.md) sort a copied sequence and use its immutable representation as a map key. [Frequency keys](../../patterns/group-anagrams-frequency-keys.md) use a private fixed-size count vector. The [comparison](../../comparisons/group-anagram-keys.md) explains the alphabet, equality and storage tradeoffs.

After processing the first i words, each processed occurrence appears exactly once in the bucket with its key. Initially there are no occurrences. Processing the next word computes its key, creates its bucket only if absent, and appends exactly that occurrence. The key theorem makes that bucket precisely its class. No other bucket changes. This preserves the invariant. The loop processes N finite words, then map values contain every required group.

Ordering follows the same induction. LinkedHashMap inserts a key when its first occurrence arrives and does not reorder it on lookup. Appending to ArrayList preserves member arrival order. This is deterministic library behavior, not a property of an arbitrary hash map.

## Java implementation

The compiled [AnagramGroups class](../src/main/java/atlas/strings/AnagramGroups.java) contains both optimized strategies and the independent baseline. [The adapter](../src/main/java/atlas/strings/AnagramGroupJudge.java) has the ordinary judge signature. [The demo](../src/main/java/atlas/strings/AnagramGroupDemo.java) prints `[[eat, tea, ate], [tan, nat], [bat]]` followed by `[[, ], [a]]`. The latter is Java's list display of two empty Strings in one group and a in another.

Run `mvn -pl 05-strings -am test` from the root with Java 17. Sources are independent of this Markdown. The practice guide contains an independently compilable ordinary Solution class.

## Complexity analysis

Let T be total input units, N the number of words, G the number of groups and L the maximum word length. Under ordinary well-dispersed hashing, frequency grouping costs O(T+26N), including validation, key construction, hashing and equality. The 26 does not disappear when many words are empty. Output references cost O(N+G). Stored keys cost O(26G), with O(26) temporary key work for an unsuccessful lookup or another member.

Unit sorting costs O(N + sum length_i log(length_i+1)) expected time, including copied-key construction and lookup. Retained sorted keys cost at most O(T) units across group representatives, plus O(L) transient sorting/copy storage. Output references still cost O(N+G). Existing String contents are shared, not copied into result members.

Decoded-value sorting uses P total decoded values and maximum per-word length K. Encoding each sorted value as decimal digits plus a delimiter has a bounded number of characters per Java code-point value. Thus O(N + sum k_i log(k_i+1)) expected time and O(P) retained key characters are suitable bounds, plus transient O(K) arrays and output references. These bounds are for key construction plus ordinary map behavior. Hash-table performance is not an unconditional constant-time theorem for adversarial collisions.

## Recognition clues and failure conditions

The question asks for all objects grouped by a rearrangement-invariant property. That suggests canonical keys. It does not suggest a sliding window because no contiguous range is maintained. Two pointers may compare a sorted pair, but cannot by themselves locate the matching group among many classes.

Sorting the input array would change arrival order and is unnecessary. Sorting the letters inside the original words is impossible because Strings are immutable. Sort copies for keys and retain original members. If normalization is part of a future contract, apply the specified normalization before key construction and document the changed equality relation.

## Edge cases and common mistakes

Keep duplicates, including repeated empty strings. Do not use `int[]` directly as a normal map key unless a wrapper supplies content equality. Arrays inherit identity equality from Object. Do not reuse and mutate one vector after insertion. A key's hash and equality must stay stable while it is in the map.

Do not concatenate counts without separators. Counts 1,11 and 11,1 both form 111 when joined naively. Do not store only the hash code. Aa and BB are different Strings with the same String hash code, and both are valid raw-unit inputs. The actual map retains both full keys.

Large counts need integer counters, not char counters. A String length is bounded by Java's int-indexed representation, so an individual character count cannot exceed Integer.MAX_VALUE. No prime multiplication is used, avoiding overflow-based false matches. Lowercase validation happens before any index calculation.

## Practice, revision and interview questions

[49. Group Anagrams practice](../../problem-sets/group-anagrams.md) has the verified current statement, hints, an original solution and all three official examples checked locally. No online acceptance is claimed.

Why is comparing one representative per class correct? Because anagram equality is transitive. Why is a presence set insufficient? Because it loses multiplicity. Why does a hash collision not merge classes in the implementation? Because full key equality is checked. What changes if result order is arbitrary? HashMap becomes a valid ordering choice, but the documented stable-order guarantee must change.

The short revision is to choose value equality first, prove the key theorem in both directions, keep keys immutable, append every occurrence once and count key storage separately from output. Related material includes [anagram balances](../../worked-examples/anagram-balances.md), [group traces](../../worked-examples/group-anagram-buckets.md) and the two dedicated key guides.
