# Duplicate runs, pair identity and integer bounds

[Chapter](../README.md) | [Repository](../../README.md) | [Main lesson](../notes/20-pair-difference-problems.md)

![Diagram: difference-multiplicity-and-overflow](../diagrams/difference-multiplicity-and-overflow.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Two 1 s and two 2 s; target 1"] --> B["Choose one lower and one upper"]
 B --> C["2 times 2 equals 4 index pairs"]
 A --> D["Canonical values 1,2 reported once"]
 E["Four equal values; target 0"] --> F["4 times 3 divided by 2 equals 6"]
 F --> G["No self-pairs; no reverse duplicates"]
```

</details>

## Values and occurrences are different answers

On [1,1,2,2,3,3], target 1, the value pair(1,2) has two choices of 1 and two choices of 2. That makes four index pairs. Pair(2,3) makes four more. A unique-value query reports two; an occurrence query reports eight. Neither is an approximation of the other.

For positive target, matching run values differ. Choosing one of p lower occurrences and one of q upper occurrences gives p&#42;q distinct unordered index pairs. Sorting can reorder them, but each original unordered occurrence pair maps to one such choice. No division by two is needed: the smaller value identifies its side uniquely. Retire both runs only after recording this whole Cartesian product. A later lower value cannot need the retired upper value, since it would produce a smaller gap than the target.

At zero target, both values are the same run. Ordered choices m&#42;m include self-pairs and double each distinct pair. Removing m self-pairs then dividing by two gives m(m-1)/2. One copy contributes 0, two contribute 1, three contribute 3, four contribute 6. Factorial(m-1) happens to agree for a few tiny runs but already gives 24 rather than 10 at m 5. Tests that encode the wrong expected formula do not prove correctness.

## Widen before subtraction and multiplication

Integer.MAX_VALUE-Integer.MIN_VALUE has mathematical value 4,294,967,295. Int subtraction wraps before a later cast can help. The source uses (long)upper-lower. Both operands are then evaluated as long. In quadratic checks, abs((long)x-y) is safe because differences between ints cannot reach Long.MIN_VALUE.

The largest possible Java int-array pair count is n(n-1)/2 for n<=2,147,483,647. It is at most 2,305,843,005,992,468,481, within signed long. The product n(n-1) also fits long. A two-run product p&#42;q cannot exceed n&#42;n/4. The code casts one run length before multiplication, not after. Count methods therefore return long even when each input element is int.

A negative distance is rejected, not normalized. Long.MIN_VALUE cannot be negated safely. A target above the full int spread simply has zero exact pairs. At-most that large counts all pairs. Empty and singleton inputs still validate null/distance and then return zero counts. Rank is different: neither input has any valid rank.

## Output and ownership

The [core](../src/main/java/atlas/twopointers/PairDifferences.java) makes one sorted copy for each query. ValuePair contains two primitive values, not borrowed indices or arrays. distinctPairs returns List.copyOf, so callers cannot change list membership. Changing the caller array afterward cannot change a returned record. This does not make the original call atomic against concurrent external writes; callers keep input stable during a query.

A count-only query does not allocate a ValuePair for each result. Listing unique values adds O(u) output for u pairs. Listing all occurrence pairs could require O(n^2) output. The numeric trace is capped at 64 input items and does not copy a whole array per probe. Its O(n) row count is separate from the sorting copy.

The [worked ledger](../worked-examples/pair-difference-ledger.md) contrasts equality actions. Easy 2006 relies on positive bounded k and an int-safe answer; Medium 532 includes zero but counts unique values. The generalized core does not pretend their official contracts are identical.
