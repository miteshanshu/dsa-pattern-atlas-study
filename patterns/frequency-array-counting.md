# Frequency Array

A small declared key domain lets a slot hold each key's multiplicity. Direct indexing avoids hash lookup. The price is storage and initialization for the whole domain, including keys that never occur.

[Hashing](../08-hashing/README.md) | [Main note](../08-hashing/notes/03-frequency-counting.md) | [HashMap counting](hashmap-frequency-counting.md)

## Recognition and domain contract

Use this pattern for a bounded alphabet, small rating interval or another dense integer universe. The entire domain width must fit the memory budget. A short input containing both signed integer extremes still has a huge spanning domain. A million-slot limit is an implementation policy, not a universal definition of small.

Let minimum be -2 and slot count be six. Keys -2 through 3 are valid. Key -2 uses index zero, key 0 uses index two and key 3 uses index five. Compute `(long) key - min` before checking bounds. Subtracting in int first can overflow. An invalid key must not be allowed to wrap into a valid slot.

![Diagram: frequency-array-offset](../08-hashing/diagrams/frequency-array-offset.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Declared keys -2 through 3<br/>Six zeroed slots"] --> B["Read key 3<br/>Long offset is 3 minus -2"]
 B --> C["Offset 5 is valid<br/>Change only slot 5"]
 C --> D["Slot 5 now counts key 3<br/>Other slots stay unchanged"]
 D --> E["Scan all six slots for output<br/>Include only positive counts"]
```

</details>

## Template implementation and invariant

After i arrivals, slot j counts occurrences of key min+j in that prefix. All slots begin at zero. A checked index chooses exactly the arriving key's slot; increasing only that slot preserves the prefix invariant.

The [Dense class](../08-hashing/src/main/java/atlas/hashing/FrequencyCounting.java) keeps the array private. The core update is:

```java
            int i = index(key);
            long nextCount = Math.addExact(counts[i], copies);
            long nextTotal = Math.addExact(total, copies);
            if (counts[i] == 0) distinct++;
            counts[i] = nextCount;
            total = nextTotal;
```

The source first validates a positive copy amount. Index validation rejects keys outside the declared range, even for queries. Both overflow checks happen before state mutation. Array allocation and initialization belong to construction, not the ordinary update cost.

## Trace positive and zero counts

Add -2, then 3, then -2. Slot zero becomes one, slot five becomes one, then slot zero becomes two. Total is three and distinct is two. Removing both -2 copies zeros slot zero, changes total to one and distinct to one. Removing another copy is refused. The unused four slots still occupy storage.

The snapshot scans slots in ascending index order and emits only positive entries. That makes key order deterministic. It does not make snapshot creation constant time. Returning the backing array would let a caller break total and distinct metadata, so the implementation returns a copied immutable entry list instead.

## Count allocation, updates and output separately

Creating and zeroing U slots costs O(U) time and space. n updates then cost O(n). Scanning all slots costs O(U), with O(d) emitted entries. A fresh histogram therefore costs O(U+n), not O(n) when U varies. Each valid weighted operation uses constant algorithmic work, apart from runtime and allocation concerns outside the algorithmic model.

Our domain cap is one million long slots. The constructor also checks the upper endpoint using long arithmetic. The minimum signed key can be valid in a tiny domain; negative keys do not by themselves rule out arrays. Long counts are checked because long is still finite.

## Variants, mistakes and alternatives

A 26-slot array is correct only for a stated lowercase English alphabet. Java char units, Unicode code points and grapheme clusters are different units. Choose one explicitly. Never apply absolute value to a negative key: it merges opposite values and fails at the minimum signed integer.

Do not discard multiplicity by using booleans. Do not reset distinct without clearing counts. Do not decrement missing copies into negatives unless the problem deliberately maintains deficits. A key-indexed count array and a frequency-indexed bucket array have different meanings.

A map fits sparse or unknown keys. Sorting a copy gives key order with comparison costs. Coordinate compression is useful for known offline keys, but building and translating the compressed domain adds work. Counts alone still lose order and positions.

Use [Valid Anagram](https://leetcode.com/problems/valid-anagram/) for lowercase balances, [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) for count-indexed ranking buckets and [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) for signed deficits. Their [solutions](../08-hashing/problem-sets/frequency-counting-practice.md) explain why the invariants differ.
