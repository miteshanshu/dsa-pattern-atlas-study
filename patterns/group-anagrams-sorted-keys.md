# Group Anagrams with sorted keys

[Main lesson](../05-strings/notes/06-group-anagrams.md) | [Root](../README.md)

## Central idea and recognition

A sorted sequence is a canonical description of a multiset. If the output asks for all rearrangement-equivalent words, build that description once per word and use it to find a bucket. The map handles repeated lookup. Sorting handles positional irrelevance.

This needs a consistent value definition and total order. `sortedUnits` orders copied Java char values. `sortedCodePoints` orders decoded int values. These are different contracts on malformed surrogate sequences. Neither is a substitute for locale-aware collation or normalized human text.

![Diagram: group sorted keys](../05-strings/diagrams/group-sorted-keys.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["tea: copy t e a"] --> B["Sort the copy: a e t"]
 B --> C["Immutable key aet"]
 C --> D["Find equal key in map"]
 D --> E["Append original tea to its bucket"]
 E --> F["Input text and input positions stay untouched"]
```

</details>

[Editable source](../05-strings/diagrams/group-sorted-keys.mmd).

## Why it works

Equal multisets have the same count of every value. Sorting places all occurrences of the smallest value first, then all of the next, and so on. Therefore both sorted sequences agree at every position. Conversely, identical sorted sequences have identical counts, and sorting preserves those counts. This proves both directions needed for a grouping key.

A hash is only a candidate locator. The full immutable String key remains in the map. A numeric hash collision does not weaken the key theorem because equals compares the full key, not only its hash.

## Template and implementation

For each word, copy the chosen value sequence, sort that copy, encode it without ambiguity, and append the original word to the bucket found by that key. The compiled implementations are `sortedUnits` and `sortedCodePoints` in [AnagramGroups](../05-strings/src/main/java/atlas/strings/AnagramGroups.java). They use LinkedHashMap to preserve first-group order and ArrayList to preserve member order.

For units, new String(sortedChars) is the full key. Even a key containing an unpaired surrogate is still a valid Java String value for exact equality. It is not presented as repaired or normalized text. For decoded values, the implementation uses decimal integers separated by #. The delimiter cannot appear inside a decimal code-point number. Therefore adjacent values cannot run together. It avoids reconstructing a String from potentially unpaired surrogate values, which could accidentally create a new surrogate pair and change later decoding semantics.

This method is copied exactly from the compiled class. Its private helper and imports remain in that class.

## Template implementation

```java
    public static List<List<String>> sortedUnits(String[] words) {
        requireWords(words);
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] units = word.toCharArray();
            Arrays.sort(units);
            String key = new String(units);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
```

## Worked example and dry run

For tea, the copied units begin t,e,a. Sorting produces a,e,t. The key aet already exists after eat was processed, so tea joins that bucket. The original String tea remains the output member. For tan, the key ant differs, so a second bucket is created. For ate, the copied key is again aet, and the first bucket gains its third member.

The map stores one key per distinct class, not one retained key for every duplicate. A duplicate still needs a temporary key to perform lookup. The input is not sorted and original positions need not be recovered afterwards.

## Complexity and alternatives

For N words with lengths k_i, expected time is O(N + sum k_i log(k_i+1)), including scanning, copied keys and ordinary hash lookup. Equality and hashing read keys and are not free. For a bounded code-point representation, the delimiter encoding stays linear in the number of decoded values. Worst-case map collision behavior must not be described as an unconditional O(1) per word.

Stored key contents use at most the total size of group representatives. O(T) is a simple upper bound for unit keys. Transient arrays and key copies can use O(L) for the largest word. Output references need O(N+G), separately from keys. The algorithm is not in-place and does not have constant auxiliary storage.

For lowercase English, [frequency keys](group-anagrams-frequency-keys.md) remove the per-word sort. For a huge unrestricted alphabet, sorting avoids a huge dense vector. A sparse count-map key is another possibility, but its immutable content equality needs care. A pairwise representative baseline is easier to inspect for tiny inputs but can repeat much more work.

## Mistakes, failure conditions and variants

Sorting only a hash, using a set of letters or dropping repeated words changes the answer. Sorting by case-insensitive collation silently changes equality. Returning key strings loses originals. Using HashMap while claiming stable first-group order makes an unsupported promise.

A useful variant returns original indices instead of Strings. The key theorem stays unchanged; each bucket stores input indices in arrival order. Another variant counts group sizes only. Then output storage shrinks, but the keys and lookup work remain.

The [practice guide](../problem-sets/group-anagrams.md) applies both key strategies to 49. The [comparison](../comparisons/group-anagram-keys.md) and [bucket trace](../worked-examples/group-anagram-buckets.md) show how to choose and test them. Revision question: can two different sorted sequences ever be anagrams? Not under the same exact value order and equality contract, because both would already be the unique ordered arrangement.
