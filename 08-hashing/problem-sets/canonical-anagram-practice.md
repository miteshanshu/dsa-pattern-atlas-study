# Canonical Anagram Practice Route

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Canonical Anagram Practice Route](../diagrams/canonical-anagram-practice.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Three independent practice contracts"]
 A ~~~ B["242 Easy: compare one pair's multiplicities"]
 B ~~~ C["49 Medium: partition every occurrence by full key"]
 C ~~~ D["1178 Hard: count compatible presence signatures"]
```

</details>

## Choose the relation, then the container

These current official titles, difficulties, full statements and Java starters were checked. They form a route from one-pair equality to grouping, then to a different relation that deliberately forgets counts. The third problem is not a harder spelling of Group Anagrams. Its predicate is different.

## Easy: Valid Anagram 242

[Official problem](https://leetcode.com/problems/valid-anagram/). Two lowercase strings of length 1 through 50000 must contain equal multiplicities. A 26-entry balance array is enough. The [solution](../solutions/canonical-anagram-242.md) reuses the existing unchanged native class and adapter. This occurrence adds no duplicate implementation.

Hint 1: order does not matter, but counts do. Hint 2: add one string's counts and subtract the other's. Hint 3: equal lengths and all-zero final balances prove equality. For the Unicode follow-up, first state the semantic units and normalization policy rather than silently expanding a 26-entry array.

## Medium: Group Anagrams 49

[Official problem](https://leetcode.com/problems/group-anagrams/). The input has 1 through 10000 lowercase strings, each length 0 through 100. Any result order is allowed. The [solution](../solutions/canonical-groups-49.md) reuses the earlier Strings native implementation unchanged. Its delimited frequency String is a full key, not an int digest.

Hint 1: comparing every pair repeats the same multiplicity work. Hint 2: each word needs one key shared exactly by its class. Hint 3: append the original word to the list for that key. Keep repeated words and empty strings as separate occurrences. The new index-returning teaching library has a different output type but illustrates the same partition invariant.

## Hard: Number of Valid Words for Each Puzzle 1178

[Official problem](https://leetcode.com/problems/number-of-valid-words-for-each-puzzle/). Every word must use only puzzle letters and include the puzzle's first letter. Words have length 4 through 50; each puzzle has seven distinct lowercase letters. Up to 100000 words and 10000 puzzles make a full word scan per puzzle unattractive.

Hint 1: repeated letters inside a word do not change validity. Hint 2: group words by a presence mask and retain a frequency per mask. Hint 3: fix the required letter and enumerate all 64 subsets of the other six letters, including the empty optional subset. The [separate solution](../solutions/puzzle-signatures-1178.md) proves both compression and query enumeration. This row does not claim to complete a later dedicated bitmask source entry.

## Validation and limitations

Use independent character matching/counting for small oracles. Check official examples, duplicate occurrences, empty words in 49, count-key boundaries, full-key hash collisions and repeated calls. For 1178, test required-letter exclusion, words with more than seven distinct letters, repeated words and the empty optional subset. Judge inputs meet each problem's constraints; the teaching library has its own validation and immutable-output contract.

No online acceptance or personal solved history is claimed. Build results and exact local case totals belong to the checkpoint evidence, not an invented badge. Read the [partition pattern](../patterns/canonical-equivalence-partition.md), [key comparison](../comparisons/canonical-key-and-hash-code.md) and [bucket ledger](../worked-examples/canonical-bucket-ledger.md) between attempts.
