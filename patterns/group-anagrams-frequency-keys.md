# Group Anagrams with frequency keys

[Main lesson](../05-strings/notes/06-group-anagrams.md) | [Root](../README.md)

## Central idea and preconditions

For lowercase English, every word has 26 possible counters. Counter 0 belongs to a, counter 1 to b and so on. The complete vector describes the multiset without sorting. Grouping becomes lookup by vector content.

The alphabet promise is load-bearing. An uppercase letter is not a different valid index in this vector. It is invalid input for this API. `lowercaseFrequency` validates every word first. Empty Strings are valid and map to 26 zero counters.

![Diagram: group frequency keys](../05-strings/diagrams/group-frequency-keys.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["abb: count a=1, b=2"] --> B["Create private 26-count vector"]
 B --> C["Cache hash; never mutate the vector"]
 C --> D["Hash selects candidates, equals compares all counts"]
 D --> E["Same counts join the same bucket"]
 D --> F["Different counts remain separate even on hash collision"]
```

</details>

[Editable source](../05-strings/diagrams/group-frequency-keys.mmd).

## Proof and template

The counter for a value equals exactly its number of appearances after scanning a word. Every scanned character increments one corresponding counter. Thus anagrams produce equal vectors. Equal vectors also imply equal multiplicities for every allowed value, so their words can be rearranged into each other. These are the two directions needed for exact grouping.

The template is to validate the alphabet, construct a fresh immutable vector key, find or create the associated bucket, and append the original word. The compiled [AnagramGroups class](../05-strings/src/main/java/atlas/strings/AnagramGroups.java) uses a private FrequencyKey wrapper. Its array never escapes, is populated only in the constructor, and is not changed afterwards. hashCode is cached. equals uses Arrays.equals over all 26 counters.

An ordinary int array does not have this content equality automatically. Two separately allocated vectors with equal numbers are different Object keys. Conversely, reusing one mutable array can make a stored key unreachable after its hash changes. Privacy and nonmutation are correctness requirements, not optional cleanup.

This method is copied exactly from the compiled class. Its private helper and imports remain in that class.

## Template implementation

```java
    public static List<List<String>> lowercaseFrequency(String[] words) {
        requireWords(words);
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) < 'a' || word.charAt(i) > 'z') {
                    throw new IllegalArgumentException("Expected lowercase English");
                }
            }
        }
        Map<FrequencyKey, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            FrequencyKey key = new FrequencyKey(word);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
```

## Detailed dry run

For abb, a's count goes 0 to 1 and b's goes 0 to 1 to 2. All other positions remain 0. For bab, b goes 0 to 1, a goes 0 to 1, then b becomes 2. The vectors are identical, so bab joins abb. For aab, a becomes 2 and b becomes 1. That vector differs even though its presence set is the same.

During grouping, the map begins empty. abb creates one key and bucket. bab constructs another key object with the same vector content. Its hash selects candidate entries and equals finds the existing key. The new key is not retained as a second entry. The original bab String is appended to the existing list.

## Complexity

Let N be the number of words, T their total characters and G the number of groups. Validation costs O(T). Constructing vectors scans T characters and initializes 26 counters for each of N words. Hashing and equality each inspect a fixed 26 positions. Under ordinary hash dispersion the total is O(T+26N), including empty words. With 26 fixed this is O(T+N), not merely O(T).

Stored keys use O(26G), output references and bucket objects use O(N+G), and one temporary key uses O(26). These are distinct from the input Strings, whose text is not copied into result members. There is no N-by-L table. Counters are int values; there is no overflow-prone prime product or single numeric checksum pretending to be a complete signature.

## Encoding choices and mistakes

A delimiter-separated count String can also be correct. Joining raw decimal counts without boundaries is not. The count prefix 1,11 and 11,1 both become 111 under naive concatenation. Fixed 26 positions do not repair missing digit boundaries. Use delimiters, fixed-width fields large enough for the contract, or a content-equality vector wrapper as here.

Equal hashes are not proof of equal vectors. Returning only an Arrays.hashCode value as the map key can merge different classes. The full key must survive for equality checks. Small char counters also fail beyond 65535 repetitions. These library counters handle long repeated words without such wraparound.

## Recognition, alternatives and failure conditions

Choose this strategy when the alphabet is small, known and stable, and order of characters is irrelevant but multiplicity matters. Choose [sorted keys](group-anagrams-sorted-keys.md) when inputs are general units or decoded values and a compact fixed alphabet is unavailable. Do not allocate a 26-slot vector and call it Unicode support.

A variable sliding window also maintains counts, but solves a different question. It adds and removes characters at moving range boundaries. Group Anagrams constructs one complete immutable key per independent word; no range slides. Pairwise comparison avoids retained keys for tiny data but may repeat comparisons against every existing group.

Variants can store only counts per class, indices, or one representative. Preserve the same key theorem and state which output occurrences can be discarded. The ordinary 49 problem needs every member occurrence. The [practice guide](../problem-sets/group-anagrams.md) and [worked trace](../worked-examples/group-anagram-buckets.md) test that requirement. Revision question: why should the vector remain immutable even after its hash has been cached? Because equality must remain consistent with the cached hash and with the class the bucket represents.
