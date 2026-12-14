# One pair is not every pair

![Diagram: two sum storage alternatives](../08-hashing/diagrams/two-sum-storage-alternatives.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose one method<br/>Independent alternatives below"]
 B["Earlier-index scan<br/>Quadratic time; constant state"]
 C["Prefix complement map<br/>Expected linear time; index state"]
 D["Sorted value/index copy<br/>n log n time; linear owned space"]
 E["Already sorted input<br/>Two pointers; constant state"]

 A ~~~ B ~~~ C ~~~ D ~~~ E
```

</details>

[Two Sum](../08-hashing/notes/05-two-sum.md) | [Complement Lookup](../patterns/two-sum-complement-lookup.md) | [Repository](../README.md)

The same input can support several valid questions. On [2,3,3,4] with target 6, there are two original-index pairs: (0,3) and (1,2). Their values are (2,4) and (3,3). A library returning one pair must say which witness it chooses, or explicitly permit any witness. A counting API must count both. A unique-value-pair API must define equality at the value level instead of the index level.

## Scan versus remember

The earlier-index baseline tests each earlier position directly. It is useful when a small input makes the quadratic bound acceptable, when constant extra space matters, or when I need an oracle that does not depend on hashing. Increasing right first, then left, selects the earliest second index and earliest first index.

The complement map removes the repeated search. It keeps one first index per value, asks for target-current and stops at the first allowed match. This preserves the baseline's tie policy because putIfAbsent never replaces an earlier occurrence. The map does not store all earlier indices, so it cannot enumerate all witnesses without changing its state representation. Expected linear time is purchased with up to linear extra map space.

A set is enough for existence, but not original indices. A map of frequencies is useful for multiplicity, but counts do not identify which earlier index should be returned. Choosing the container follows the answer contract, not the familiar name of the problem.

## Sorted copy versus already sorted input

Sorting value/index records keeps original positions recoverable. A two-pointer scan can then eliminate one boundary per failed comparison. This costs O(n log n) time and O(n) owned storage, including sorting workspace of the same order. It is an alternative to hashing, not an optimization stage that should follow it.

The sorted-boundary scan may choose a different witness from the prefix map. On the example above it finds values 2 and 4, while the prefix method first finds 3 and 3. Calling one result wrong would be a test bug unless both methods promised the same tie policy. Compare existence and pair validity for the sorted method, not exact witness identity.

If the problem already supplies sorted input, the copy and sort are unnecessary. Problem 167 requires constant extra space and one-based output positions. Problem 1 supplies unsorted input and wants original indices. Treating those contracts as interchangeable loses either the memory bound or the correct coordinates.

## Arithmetic and mutation

All three library methods add or subtract after widening to long. Sorting's comparator uses comparingInt rather than subtracting values. An overflowing comparator can violate ordering, while an overflowing sum can produce a false answer. Both errors can survive tests containing only small positive values.

The library never sorts the caller's array. Its Pair record stores two immutable indices; later caller mutation does not change the record. It does change the values currently found at those positions, so a saved index answer describes the input state at the time of the call.

## Choice checklist

Does the question ask for existence, one witness, every witness or a count? Are original indices needed? Is the input already sorted? Is extra memory allowed? Can the arithmetic exceed int range? Is any valid answer accepted, or is output order specified? Those answers decide the representation and validation. The later Count Pairs With Given Sum source row remains separate work.
