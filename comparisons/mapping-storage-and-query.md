# Mapping Storage and Query Shape

[Repository](../README.md) | [HashMap note](../08-hashing/notes/01-hashmap-basics.md)

## Separate the logical map from its index

Every option below can represent unique-key associations. They differ in which query is cheap, what order they preserve and what memory they reserve. I choose from the workload instead of starting with HashMap by habit.

![Diagram: mapping-storage-and-query](../08-hashing/diagrams/mapping-storage-and-query.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
block-beta
 columns 1
 A["Alternative storage choices"]
 space
 B["Small dense integer universe<br/>Direct-address array"]
 space
 C["Sparse equality queries<br/>Hash-backed mapping"]
 space
 D["Ordered ranges or neighbors<br/>Sorted array or search tree"]
```

</details>

### Unsorted entry list

Exact lookup scans up to n entries. A distinct insertion first searches for an equal key, then appends, so it is O(n) overall. This is a useful tiny-map baseline and independent reference model.

### Sorted entry array

Exact lookup takes O(log n) comparisons. A new distinct insertion can shift O(n) entries. This fits mostly static data when compact storage and ordered searches matter.

### Balanced search tree

Exact lookup and insertion take O(log n) comparisons. The structure also supports sorted traversal, predecessor, successor and range queries. Those ordered operations are not supplied by a plain hash table.

### Direct-address array

Lookup and insertion are O(1) when a known bounded integer key is itself the index. Storage covers the whole key universe, including missing keys. This fits small dense integer domains, not arbitrary sparse strings.

### Separate chaining

Under suitable dispersion and bounded load, exact lookup is expected O(1). Insertion is amortized expected O(1) while geometric growth remains available. Collisions can make an individual operation linear. This fits repeated equality queries over a large sparse key space.

These costs assume constant-cost key operations. A string comparison or hash can depend on key length. A concrete library may add other policies, so do not present this as a complete complexity contract for every Java Map implementation.

## Work backward from the query

For an ID-to-record store, exact lookup may dominate and order may not matter. Chaining is a reasonable learning model. For the latest timestamp no greater than a query, a hash map alone is not enough. Map the outer name to a sorted version history or use a suitable ordered index. The [TimeMap solution](../08-hashing/solutions/map-time-981.md) shows the first choice.

For minimum and maximum counts under unit increments, repeatedly scanning a map wastes work. The [AllOne solution](../08-hashing/solutions/map-count-432.md) keeps count buckets in sorted linked order and maps each key to its own key node. Neighbor changes need only neighbor buckets. If arbitrary large count jumps were allowed, that local argument would no longer be enough.

For Two Sum, sorting can support two pointers, but the answer needs original positions. Sort value/index records or keep an index map. The [mapping solution](../08-hashing/solutions/map-two-sum-1.md) leaves the input untouched and searches only earlier indices. Sorting is an alternative, not a preparatory stage for that map scan.

## Memory and order are part of the choice

A direct-address array uses memory for the whole universe, including missing keys. An unsorted list uses memory for stored associations and reserved list capacity. A chained table uses bucket capacity plus stored nodes. Our table does not shrink, so its storage can remain large after removals. An ordered tree stores links and balancing metadata.

HashMap does not promise insertion order or sorted order. A snapshot of bucket order is diagnostic, not a stable output format. If a task asks for a deterministic key ordering, specify and implement that ordering separately or choose an appropriate ordered structure. Do not depend on one run's incidental bucket traversal.

## A concrete workload comparison

Suppose I load 100000 mappings once, then answer one million exact-key queries. Repeated linear scans may inspect many billions of candidates. A well-dispersed table spends capacity and node memory to avoid those scans. A sorted static array also gives logarithmic lookup and compact storage, so it deserves consideration if no mutations are needed.

Now suppose I store only four mappings and read each once. A linear scan may be simpler and entirely sufficient. Asymptotic lookup savings do not automatically justify a more complicated mutable structure for every small input.

If keys deliberately all hash alike, the chaining table reverts to long scans despite a low average load. Growing capacity cannot separate identical hashes. If the workload has strict tail-latency requirements, expected and amortized claims may not be the guarantee needed. The main note states those limits rather than promising that a hash table is always faster.

## Revision checks

State whether the query is equality, order, range, nearest predecessor, history or extrema. State whether data changes and whether original indices or insertion order matter. Then compare storage cost, key-operation cost and worst-case behavior. The data structure is a consequence of those requirements.
