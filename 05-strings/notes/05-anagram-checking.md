# Anagram Checking

[Strings](../README.md) | [Repository root](../../README.md)

## Topic introduction

Two sequences are anagrams when every value occurs equally often in both. Their positions may differ. I need multiplicity, not just membership. `aab` and `abb` contain the same distinct letters but are not anagrams.

Source 05.05 names Frequency Array, HashMap and Sorting. Each approach gets its own guide below. This row compares one pair. It does not complete the next Group Anagrams row, which must assign many strings to groups and choose a reusable key.

## Why this concept exists

A direct baseline pairs each position in the first sequence with one equal, unused position in the second. It works because every occurrence gets a different partner. However, repeated searches do the same work many times. Counting aggregates interchangeable occurrences. Sorting instead arranges equal values together so that equal multisets have one canonical sequence.

## Prerequisites and exact API contracts

Read [String Traversal](01-string-traversal.md), [arrays](../../04-arrays/README.md), [map counting](../../patterns/anagram-hashmap-counts.md) and [sorted copies](../../patterns/anagram-sorted-copies.md). Know that Java String indices refer to UTF-16 units, while a surrogate pair can represent one decoded value.

`lowercaseFrequency(first, second)` accepts only a..z. Both complete alphabets are checked before a length-based false result, so a hidden invalid character still rejects. Nonlowercase input throws IllegalArgumentException. Both empty strings return true as a library extension. Either null reference throws NullPointerException.

`unitMap` and `unitSorting` compare exact UTF-16 char multisets. `codePointMap` and `codePointSorting` compare Java-decoded values. Unpaired surrogates remain individual numeric values in the decoded contract. No method normalizes text, folds case, discards spaces or segments user-perceived characters. Input strings are immutable and unchanged. Every result is a boolean, not a rearranged string or a permutation witness.

A supplementary symbol followed by reversed surrogate units gives a useful counterexample: both strings have the same char multiset, but one is a decoded pair and the other contains two separate surrogate values. The [contract comparison](../../comparisons/anagram-contracts.md) makes this distinction explicit.

## Core explanation and visual working

![Diagram: 05 anagram checking](../diagrams/05-anagram-checking.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define equality: units or decoded values"] --> B["Count every first-input value"]
 B --> C["Consume second-input values one at a time"]
 C --> D["If a count is missing: return false"]
 D --> E["Otherwise decrement; remove exhausted keys"]
 E --> F["After all values: empty map means equal multisets"]
```

</details>

[Editable source](../diagrams/05-anagram-checking.mmd).

For `aab` and `aba`, counting the first gives a:2 and b:1. Consume a from the second, leaving a:1,b:1. Consume b and remove its exhausted key. Consume a and remove that key. An empty map means every occurrence found exactly one partner.

For `aab` and `abb`, the final b has no count left. It cannot be paired with an a, so false is final. Do not silently insert a negative count and then forget to inspect it. The [worked states](../../worked-examples/anagram-balances.md) show both this map and the signed-array variant.

## Brute-force approach

Convert both sequences into the chosen unit. For each first-input value, scan the second sequence for an equal unused position. Mark the partner used. If none exists, return false. After equal lengths and one successful match per first position, every second position is used exactly once, so true is correct. Repeated values need separate used marks.

For n values, the scans can examine 1+2+...+n positions, so time is O(n squared). The used array needs O(n) space. Decoding into arrays adds O(n) storage too. This is a useful independent test oracle, not the final implementation.

## Optimized approaches and why they work

### Frequency Array

A known 26-letter alphabet lets a numeric index replace a hash lookup. Increment the first letter's count and decrement the second letter's count at each position. After i paired positions, each slot equals the difference between that letter's occurrences in the two processed prefixes. This invariant holds initially at zero and is preserved by both updates. All final slots are zero exactly when every letter count agrees.

A temporary negative count is not a reason to reject in this simultaneous-prefix version. `ab` versus `ba` has a negative b balance after the first pair but is a valid anagram. Inspect after all positions. Read the [frequency-array guide](../../patterns/anagram-frequency-array.md).

### HashMap

Build positive counts from the entire first sequence. While consuming the second sequence, the map records unmatched first-input occurrences. Missing a key means the current occurrence has no available partner. Remove a key when its last occurrence is used. With equal unit lengths and a complete successful pass, the map is empty. Checking emptiness also makes the invariant visible in code.

Because the first string was counted completely before consumption, an unavailable count is final here. This differs from the simultaneous signed-array method. HashMap iteration order is irrelevant: the algorithm performs key lookups, not order-sensitive iteration. Read the [multiset-map guide](../../patterns/anagram-hashmap-counts.md).

### Sorting

Copy both sequences under the same equality contract. Sort each copy numerically, then compare every position. If the original counts match, each run has the same value and length in both sorted arrays. Conversely, identical sorted arrays contain identical counts. Sorting loses positions, which is allowed for anagrams but wrong for palindrome or subsequence checks. Read the [sorting guide](../../patterns/anagram-sorted-copies.md).

The decoded methods may reject unequal UTF-16 lengths before decoding. Equal multisets of decoded values must have equal unit lengths, since every decoded value always contributes one or two units. Equal unit lengths alone do not prove equal decoded lengths or counts. Both methods still perform the full multiset comparison.

## Java 17 implementation

The compiled class is separate from this note. It matches the following source exactly.

```java
package atlas.strings;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** Multiset equality. No normalization, case folding or ignored punctuation. */
public final class Anagrams {
    private Anagrams() { }

    /** Lowercase English only; validate both complete inputs before length rejection. */
    public static boolean lowercaseFrequency(String first, String second) {
        requireBoth(first, second);
        validateLowercase(first);
        validateLowercase(second);
        if (first.length() != second.length()) return false;
        int[] balance = new int[26];
        for (int i = 0; i < first.length(); i++) {
            balance[first.charAt(i) - 'a']++;
            balance[second.charAt(i) - 'a']--;
        }
        for (int value : balance) if (value != 0) return false;
        return true;
    }

    /** Exact UTF-16 units; unpaired surrogates are ordinary unit values. */
    public static boolean unitMap(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        Map<Integer, Integer> balance = new HashMap<>();
        for (int i = 0; i < first.length(); i++) add(balance, (int) first.charAt(i));
        for (int i = 0; i < second.length(); i++) {
            if (!consume(balance, (int) second.charAt(i))) return false;
        }
        return balance.isEmpty();
    }

    /** Sort copied char arrays, not the immutable String objects. */
    public static boolean unitSorting(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        char[] a = first.toCharArray();
        char[] b = second.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    /** Java-decoded values, not user-perceived characters or normalized text. */
    public static boolean codePointMap(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        Map<Integer, Integer> balance = new HashMap<>();
        for (int i = 0; i < first.length();) {
            int value = first.codePointAt(i);
            add(balance, value);
            i += Character.charCount(value);
        }
        for (int i = 0; i < second.length();) {
            int value = second.codePointAt(i);
            if (!consume(balance, value)) return false;
            i += Character.charCount(value);
        }
        return balance.isEmpty();
    }

    /** Independent sorted-copy alternative for Java-decoded values. */
    public static boolean codePointSorting(String first, String second) {
        requireBoth(first, second);
        if (first.length() != second.length()) return false;
        int[] a = first.codePoints().toArray();
        int[] b = second.codePoints().toArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    private static void requireBoth(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
    }

    private static void validateLowercase(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) < 'a' || text.charAt(i) > 'z') {
                throw new IllegalArgumentException("expected lowercase English letters");
            }
        }
    }

    private static void add(Map<Integer, Integer> balance, int value) {
        balance.put(value, balance.getOrDefault(value, 0) + 1);
    }

    private static boolean consume(Map<Integer, Integer> balance, int value) {
        Integer count = balance.get(value);
        if (count == null) return false;
        if (count == 1) balance.remove(value);
        else balance.put(value, count - 1);
        return true;
    }
}
```

Run `mvn -pl 05-strings -am test` from the root. After compilation, run `java -cp 05-strings/target/classes atlas.strings.AnagramDemo`. It prints true, false, true and false on separate lines. The final pair demonstrates why unit and decoded equality must not be mixed.

## Complexity and storage

Let n and m be UTF-16 lengths and u the number of distinct first-input values. Lowercase validation visits both whole strings, including unequal lengths. The frequency pass is linear and the final scan has 26 slots. Total time is O(n+m+26); auxiliary space is O(26), constant for this fixed alphabet.

The map methods visit at most n+m units and store up to u keys. Expected time is O(n+m) under well-dispersed hashes; it is not an unconditional constant-time lookup promise. Boxed integers, map nodes and table capacity belong to the O(u) auxiliary cost. Raw char keys are bounded by 65536 possible units; decoded keys also have a finite domain. Keeping u explicit describes actual stored diversity better than calling every finite alphabet free.

The sorting methods allocate both copies. For equal lengths, Java 17 primitive-array sorting documents O(n log n) performance. Total auxiliary storage is O(n+m), including copies and any internal sorting workspace. The decoded variant first creates code-point arrays, whose lengths are at most the unit lengths. Empty input and unequal-length shortcuts are handled before sorting.

Counters never exceed the String length, which is an int. The signed frequency difference stays within [-n,n]. No multiplication, sum of character codes, prime product or overflow-prone fingerprint is used as proof of equality.

## Pattern recognition and failure conditions

Use a count comparison when order is irrelevant but repeated occurrences matter. A fixed small alphabet favors an array; a broad or sparse value domain favors keyed counts. Sorting is a clear alternative when copied arrays and O(n log n) time fit. A presence set, total sum or XOR is insufficient: different multisets can share each signature. `ad` and `bc` even share the same character-code sum.

A sliding window answers a different question, such as whether some substring is a permutation. This pair-check lesson does not search all windows. Grouping many strings also needs a stable reusable signature and collision-safe key design, which stays in the next source row.

## Edge cases and common mistakes

- Empty/empty is true in the library, although official 242 requires nonempty inputs.
- Equal strings are anagrams of themselves; a rearrangement need not change positions.
- Unequal valid lengths reject; an invalid lowercase alphabet still throws before that shortcut.
- Repeated values require counts. A set cannot distinguish aab from abb.
- Spaces, punctuation, case and combining marks remain meaningful under exact equality.
- Sorting char copies and counting decoded values solve different contracts on surrogate-sensitive inputs.
- Never sort only one side or mutate a shared char buffer while claiming immutable-input behavior.
- Unicode normalization is a separate policy, not something a HashMap supplies automatically.

## Verified practice

[Valid Anagram, 242](../../problem-sets/anagram-checking.md) is Easy and uses the exact lowercase contract. It includes increasing hints, original reasoning and an ordinary standalone Java solution. Its Unicode follow-up motivates the two explicit general-input contracts here. No online acceptance is claimed. No unrelated Medium or Hard problem is added to fill a difficulty bucket.

## Revision notes and interview questions

Name the equality unit, then prove equal multiplicities. Explain why a negative signed-prefix count is temporary but a missing prebuilt-map count is final. Count sorting copies as auxiliary memory. Why is a set insufficient? Why can unequal unit lengths reject decoded anagrams? Can equal unit multisets decode differently? What would normalization change? Why does map order not matter?

## Related concepts

[Palindrome Checking](03-palindrome-checking.md) preserves mirrored order. [String Reversal](02-string-reversal.md) rearranges positions. [The contract comparison](../../comparisons/anagram-contracts.md), [worked states](../../worked-examples/anagram-balances.md) and [practice](../../problem-sets/anagram-checking.md) connect all three approaches. Later Group Anagrams and Character Frequency source rows remain planned.
