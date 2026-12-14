# HashMap Frequency Counting

The map value is the number of copies of its key. That is more information than membership, but less information than the original sequence. The representation works when repeated values matter and the domain is too large or too sparse for direct indexing.

[Hashing](../08-hashing/README.md) | [Main note](../08-hashing/notes/03-frequency-counting.md) | [Frequency Array](frequency-array-counting.md)

## Recognition and preconditions

Look for occurrences, copies, a histogram or equality of multisets. Sparse integer values, words and other stable equality classes fit a map. A small input does not imply a small numeric domain. The keys must keep stable equality and hashing while stored. Our Sparse implementation accepts null keys but never stores null count values.

The invariant is `count(x) = copies of x in the represented state`. For a prefix scan, the represented state is the processed prefix. For a changing multiset, it is the copies not yet removed. Do not mix those meanings with a map that stores an earliest index or a last position.

![Diagram: frequency-sparse-invariant](../08-hashing/diagrams/frequency-sparse-invariant.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Current count of key x is c<br/>Missing means zero"] --> B["Validate positive copies<br/>Check count and total sums"]
 B --> C["Replace only count of x<br/>Keep other keys unchanged"]
 C --> D["Total increases by copies<br/>New key changes distinct"]
 D --> E["Invariant restored<br/>Each key counts its copies"]
```

</details>

## Template implementation and invariant

For `[7,-4,7,7]`, update 7 to one, -4 to one, 7 to two, then 7 to three. The total reaches four. Distinct reaches two and stays there. At each step exactly the arriving key changes. The empty-prefix base case has all counts zero. Adding one copy preserves the invariant for that key and leaves every other key correct.

A useful Java template is `frequency.put(key, frequency.getOrDefault(key, 0L) + 1)`. This short form is suitable only after proving the count cannot overflow. The [compiled library](../08-hashing/src/main/java/atlas/hashing/FrequencyCounting.java) uses checked weighted additions instead:

```java
            long nextCount = Math.addExact(count(key), copies);
            long nextTotal = Math.addExact(total, copies);
            counts.put(key, nextCount);
            total = nextTotal;
```

The source validates copies as positive first. Computing both checked results before changing the map matters: total can overflow even when this one key's count fits. The ordinary failure contract excludes resource exhaustion and exceptions or mutation inside key methods. This is not a concurrent counter.

## Removal is a separate contract

If a key has three copies, removing two leaves one and distinct does not change. Removing four must be refused without changing total or count. Removing the final copy deletes the map entry. Now map size still equals the number of positive counts. Keeping zero entries would break that shortcut. Negative counts belong to a different signed-deficit invariant, not this multiset.

The returned snapshot copies the map structure and cannot be modified through its API. Generic key objects are not cloned. A mutable key can still damage lookup or change what an earlier snapshot displays. Detachment is not deep object isolation.

## Complexity and alternatives

With bounded-cost key methods and properly dispersed hashes, ordinary operations are expected constant time, with occasional table growth spread over updates. There is no worst-operation constant guarantee. Traversal and snapshot visit retained capacity plus distinct size. A drained HashMap need not shrink its capacity. Counting n values takes expected O(n) under those conditions, with storage proportional to retained capacity and distinct keys.

A small dense domain can justify a frequency array. Sorting a copy followed by run counting costs O(n log n), but gives ordered keys. Repeated scans are quadratic and useful as an independent reference. If positions matter, retain occurrence lists or another index. A histogram alone cannot reconstruct order.

## Variants and failure boundaries

Multiset equality compares every count, not only the key set. Window counts must remove outgoing copies. Prefix-state frequency counts derived states, but needs a separate query-before-insert proof and remains a later source row. A mode or top-k query still needs selection work; a map does not maintain a maximum automatically. Ties need an explicit rule, not hash iteration order.

Try [Valid Anagram](https://leetcode.com/problems/valid-anagram/) for count equality, [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) for ranking after counting and [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/) for changing demand. Their [practice route](../08-hashing/problem-sets/frequency-counting-practice.md) separates those extra invariants. These exercises do not complete later dedicated source rows.
