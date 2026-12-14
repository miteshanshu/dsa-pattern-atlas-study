# Choose what the count table must retain

Counting starts with the information the answer needs. Presence, multiplicity, order and positions are not the same requirement. A faster container cannot recover information that was never stored.

[Hashing](../README.md) | [Main note](../notes/03-frequency-counting.md) | [Practice](../problem-sets/frequency-counting-practice.md)

![Diagram: frequency-representation-choices](../diagrams/frequency-representation-choices.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Independent choices"]
 space
 B["Set: presence only<br/>Counts: multiplicity"]
 space
 C["Sparse map: observed keys<br/>Dense array: declared domain"]
 space
 D["Sorted copy: ordered runs<br/>Position lists: retain locations"]
```

</details>

## Set versus multiset

A set maps every positive count to the same present state. `[a,a,b]` and `[a,b,b]` become the same set. That is enough for membership but cannot validate duplicate demand. A frequency table distinguishes those inputs. It still maps `[a,b,a]` and `[a,a,b]` to the same histogram, so sequence reconstruction needs more information.

## Sparse counts

A HashMap stores observed keys and counts. It fits large signed keys, words and other stable equality classes. Under suitable hashing and bounded key work, updates are expected constant time with growth spread over the sequence. A hostile collision distribution changes that picture. Output order is not promised. Traversal and snapshots cost retained capacity plus distinct size. Deleting all entries need not shrink the table.

The library's generic snapshot detaches structure but not key objects. Keeping a mutable key stable is the caller's responsibility. A map from keys to lists retains positions, but costs occurrence storage rather than just one number per key.

## Dense counts

A frequency array needs a small validated domain and a safe offset. It spends O(U) storage and initialization even when there is only one distinct key. Updates use constant algorithmic indexing work. Scanning for output costs O(U). Slots can enumerate ascending numeric keys, but a character domain must match the stated alphabet and text unit.

Use the dense choice when its range fits the memory budget and direct scanning is useful. Use sparse counts when most potential keys are absent or cannot be assigned a small direct index. Input length alone does not settle this choice.

## Repeated scans and sorting

Repeated scans make the count definition visible and form an independent oracle. The provided reference makes n squared equality comparisons. Sorting a copy costs O(n log n), then counts equal adjacent runs in O(n). It is useful when ordered keys are already required. Sorting the caller's input changes ownership behavior. These methods are alternatives to hashing, not required stages before it.

## Counting versus selection

A mode requires scanning counts or maintaining extra ranking state. Top-k needs buckets, a heap or another selection method. A minimum covering window needs moving boundaries and a missing-demand invariant. The frequency map is one part of those solutions. Tie behavior and output order must come from the problem contract, not the order a HashMap happens to return today.

For anagrams, count equality is enough. For top-k, retain counts and rank them. For a minimum window, retain deficits and track coverage. For an index-returning question, retain positions too. The [practice route](../problem-sets/frequency-counting-practice.md) works through the first three without crediting later source rows.
