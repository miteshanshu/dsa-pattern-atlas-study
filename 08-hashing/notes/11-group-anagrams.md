# Group Anagrams: Canonical Hashing

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Group Anagrams: Canonical Hashing](../diagrams/11-group-anagrams.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose lowercase-letter multiplicity as equality"] --> B["Build the complete 26-count signature"]
 B --> C["Numeric hash locates candidate keys"]
 C --> D["Full equals compares every count"]
 D --> E["Append this original index exactly once"]
 E --> F["Return stable groups, preserving duplicate occurrences"]
```

</details>

## Find the equality rule first

The input asks for groups, not one yes/no comparison. I need a way for a new word to find every earlier word in its class without comparing it with every earlier word. A canonical key gives that class a reusable identity.

For anagrams, order inside a word does not matter. Multiplicity does. `aab` and `aba` belong together. `abb` does not, even though all three use the same letter set. The map is the lookup mechanism. The complete key decides equality. A numeric hash code alone is not that key.

Source 08.11 maps Group Anagrams to Canonical Hashing. Earlier [Strings 05.06](../../05-strings/notes/06-group-anagrams.md) already teaches sorted and frequency word grouping with compiled Java. Those implementations remain unchanged. This occurrence focuses on the proof behind the key, collisions, object equality, immutable signatures and preserving original positions. The new `CanonicalBuckets` library returns groups of input indices, so repeated equal strings remain visibly separate occurrences. It does not claim the earlier implementation as new work.

## Prerequisites and precise contract

Read [HashMap Basics](01-hashmap-basics.md), [Frequency Counting](03-frequency-counting.md) and [anagram checking](../../05-strings/notes/05-anagram-checking.md). Know that a map compares full keys for equality and uses hashes to avoid comparing every key.

The new library accepts a nonnull `String[]` of nonnull words containing only `a` through `z`. Empty words and an empty array are valid. Other characters cause `IllegalArgumentException`; nulls cause `NullPointerException`. Every method validates the whole input before grouping. This is a lowercase contract, not a Unicode normalization policy.

The output is an immutable outer list of immutable index lists. Groups follow the first occurrence of their class. Indices inside each group increase in input order. Every input position appears exactly once. The input array and its Strings are not changed. Changing the array after the call does not alter the saved indices. Those indices describe the input at call time; they do not freeze the caller's future array contents. Use the earlier String-returning library when the result must retain original String references instead.

## What makes a key canonical?

Let `u ~ v` mean equal lowercase-letter multiplicities. A correct key `K` needs both directions:

1. If `u ~ v`, then `K(u).equals(K(v))`. Otherwise one class can split into multiple buckets.
2. If `K(u).equals(K(v))`, then `u ~ v`. Otherwise different classes can merge.

Sorting a copied word satisfies both. Equal multisets sort to the same ordered sequence. Conversely, an identical sorted sequence lists each letter the same number of times. A 26-entry count vector also satisfies both because its entry at position `c-'a'` is exactly that letter's multiplicity.

A presence mask fails the second direction: it maps `aab` and `abb` to the same set. A naive decimal encoding fails it too. Counts `(1,11)` and `(11,1)` both become `111` if the boundaries are dropped. A delimited String encoding works, as does the private count-vector value object used here.

## Keep full equality after hashing

`Signature` owns a fresh 26-entry array. It never exposes that array, and `counts()` returns a clone. It caches `Arrays.hashCode(counts)` and defines equality using `Arrays.equals`. Equal vectors therefore have equal hashes. Unequal vectors may still have equal hashes; the map uses full equality to keep them separate.

There is a concrete collision in this exact implementation. The signature for `a` and the signature for 31 copies of `b` have the same `Arrays.hashCode`. In the polynomial hash, the coefficient for the `a` position is 31 times the next coefficient. One `a` and 31 copies of `b` therefore contribute the same number, including Java's integer arithmetic. Their vectors are unequal, so the library still creates two groups. This is tested directly. It is not merely a hypothetical warning about collisions.

A raw `int[]` is a legal map key, but ordinary arrays inherit identity equality. Two fresh equal-content arrays are different keys. A wrapper that compares contents fixes that only if it also supplies a matching hash and prevents later mutation. A Java record containing an array does not automatically turn the array's equality into content equality.

## Start with a direct baseline

`byRepresentatives` keeps one representative index per existing class. For each new word, it searches the groups until it finds an anagram representative. To compare two words, it consumes one unused matching character position for every character. This is independent of sorting and frequency signatures.

The representative is enough because anagram equality is transitive. If the new word matches the representative, it matches the class. If it matches none, it starts a new class. On tiny inputs this is a useful executable baseline. On many distinct long words, repeated representative comparisons are the cost to remove.

For N words of maximum length L, a safe bound is `O(N^2 * (1+L^2))`, including empty words. A pair comparison can scan L positions for each of L characters. There can be N representatives for each new word. Temporary matching storage is `O(L)` and returned indices/list containers use `O(N+G)`, where G is the number of groups.

## Replace representative search with one lookup

`byCounts` builds the full key once per word and looks it up in an insertion-ordered `LinkedHashMap`. `computeIfAbsent` creates a list only for a new class. Appending the original index records this occurrence without copying or rearranging the word.

After processing positions below i, the invariant is: each processed index appears exactly once in its canonical class, no unprocessed index appears, group order follows first arrival and member order follows index order. It holds for zero words. Processing i builds its exact class key, finds or creates only that class and appends i. The two-way key theorem rules out splitting or merging classes. Thus the invariant is preserved. The finite loop terminates at N, and freezing the lists preserves the partition.

`bySortedLetters` uses the same grouping invariant with a sorted-copy String key. It is a useful alternative when comparing key construction costs. All three methods have the same lowercase contract and output order, so their results can be compared directly.

## Trace actual positions

For `["eat","tea","tan","ate","","","bat"]`, the first key creates `[0]`. The second has the same counts, giving `[0,1]`. `tan` starts `[2]`. `ate` extends the first group to `[0,1,3]`. The two empty words create and extend `[4,5]`. `bat` starts `[6]`.

All three methods print `[[0, 1, 3], [2], [4, 5], [6]]`. The [complete ledger](../worked-examples/canonical-bucket-ledger.md) tracks keys, hashes, lookup and group identity separately. Do not confuse the order of groups with the sorted order used only inside a key.

## Count key work, output and scratch separately

Let T be total input characters, N the number of words, G the number of classes and L the maximum length. Under ordinary well-dispersed hashing, `byCounts` takes `O(T+26N+N)` time, including validation, vector creation, hashing, equality and output freezing. The 26-key cost remains even for empty words. Retained keys use `O(26G)` integers. Returned indices and list containers use `O(N+G)` space; the transient vector is `O(26)`. Freezing temporarily overlaps mutable and immutable list storage but does not change that asymptotic bound.

For sorted keys, expected time is `O(N + sum(length_i * log(length_i+1)))`, including validation, copying, hashing and output. Retained representative keys use at most T characters, plus `O(L)` temporary key/sort storage and `O(N+G)` output. Existing input Strings are neither copied into output nor modified. Hash-table expected bounds are assumptions about distribution, not a universal constant-time guarantee against adversarial collisions.

The [comparison](../comparisons/canonical-key-and-hash-code.md) keeps semantic collisions separate from numeric hash collisions. The former are a wrong key. The latter are normal and must be handled by equality.

## When to recognise it, and when not to

Look for many objects grouped by a property that ignores some representation detail. State what is ignored and what is retained. Anagrams ignore letter order but retain multiplicity. That makes a complete frequency signature appropriate.

Do not use the same signature for a different question without a new proof. Puzzle 1178 cares about allowed letter presence and one required letter, not exact multiplicities. Two different anagram classes can legitimately share its presence mask. Prefix-state counting and pair complement lookup also use maps, but they do not need this same equivalence relation. A map is a container, not a proof that every problem is canonical grouping.

For arbitrary text, choose whether the values are UTF-16 units, decoded values, normalized sequences or grapheme clusters before constructing keys. The earlier String library exposes separate unit and decoded-value methods and performs no implicit normalization. Silently lowercasing or normalizing would change the equality rule.

## Edge cases, checks and revision

Keep repeated words and empty words as repeated indices. Do not turn the group into a set. Do not return sorted keys instead of original positions. Do not sort the input array while promising original indices. Do not use only `hashCode()` as a key, expose internal count arrays or mutate a map key after insertion. Use int counts, not char counts, for long words.

The demo also prints `true`, then `false`, for hash equality and full equality of the real collision pair. Its final groups are `[[0, 2], [1]]`. The new tests check 19608 exhaustive lists, seeded independent-oracle cases, hash collisions, detached signature arrays, immutable results, repeated calls and counts beyond 65535. These checks are local, not an online acceptance claim.

Run `mvn -pl 08-hashing -am clean verify` from the repository root with Java 17. Then run `java -cp 08-hashing/target/classes atlas.hashing.CanonicalBucketsDemo`. Follow the [practice route](../problem-sets/canonical-anagram-practice.md) for pair equality, grouping and the contrasting presence query.

For revision, explain both directions of the key theorem, then the loop invariant. Why can a hash collide without corrupting grouping? Why is a presence set wrong for anagrams but useful for 1178? Why does a raw array split equal classes? Which output contract is mutable, and which returns immutable indices? What remains in memory after a word has been processed?

The [canonical partition pattern](../patterns/canonical-equivalence-partition.md) gives the reusable design and compiled template.

## Compiled Java

```java
package atlas.hashing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Stable groups of original indices for lowercase-English anagram equivalence. */
public final class CanonicalBuckets {
    private CanonicalBuckets() { }

    /** The full immutable vector is the key. The numeric hash only locates candidates. */
    public static final class Signature {
        private final int[] counts;
        private final int hash;

        private Signature(String word) {
            counts = new int[26];
            for (int i = 0; i < word.length(); i++) counts[word.charAt(i) - 'a']++;
            hash = Arrays.hashCode(counts);
        }

        public static Signature of(String word) {
            validateWord(word);
            return new Signature(word);
        }

        public int[] counts() { return counts.clone(); }
        @Override public int hashCode() { return hash; }
        @Override public boolean equals(Object other) {
            return other instanceof Signature signature && Arrays.equals(counts, signature.counts);
        }
    }

    public static List<List<Integer>> byCounts(String[] words) {
        validate(words);
        Map<Signature, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            Signature key = new Signature(words[i]);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(i);
        }
        return freeze(new ArrayList<>(groups.values()));
    }

    public static List<List<Integer>> bySortedLetters(String[] words) {
        validate(words);
        Map<String, List<Integer>> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            char[] copy = words[i].toCharArray();
            Arrays.sort(copy);
            String key = new String(copy);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(i);
        }
        return freeze(new ArrayList<>(groups.values()));
    }

    /** Independent direct matching baseline. Each occurrence consumes one unused position. */
    public static List<List<Integer>> byRepresentatives(String[] words) {
        validate(words);
        List<List<Integer>> groups = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            List<Integer> destination = null;
            for (List<Integer> group : groups) {
                if (sameLetters(words[i], words[group.get(0)])) {
                    destination = group;
                    break;
                }
            }
            if (destination == null) {
                destination = new ArrayList<>();
                groups.add(destination);
            }
            destination.add(i);
        }
        return freeze(groups);
    }

    private static boolean sameLetters(String first, String second) {
        if (first.length() != second.length()) return false;
        boolean[] used = new boolean[second.length()];
        for (int i = 0; i < first.length(); i++) {
            int j = 0;
            while (j < second.length() && (used[j] || first.charAt(i) != second.charAt(j))) j++;
            if (j == second.length()) return false;
            used[j] = true;
        }
        return true;
    }

    private static List<List<Integer>> freeze(List<List<Integer>> groups) {
        List<List<Integer>> result = new ArrayList<>(groups.size());
        for (List<Integer> group : groups) result.add(List.copyOf(group));
        return List.copyOf(result);
    }

    private static void validate(String[] words) {
        Objects.requireNonNull(words, "words");
        for (String word : words) validateWord(word);
    }

    private static void validateWord(String word) {
        Objects.requireNonNull(word, "word");
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                throw new IllegalArgumentException("Expected lowercase English letters");
            }
        }
    }
}
```
