# Pair sum: order and identity change the choice

Take [1,9,2,6] with target eight. We need two different original positions. Positions two and three hold two and six, so the answer exists. The input is not sorted. I use this example to test the reason behind a pointer move, not just whether a loop looks familiar.


![Diagram: pair order counterexample](diagrams/pair-order-counterexample.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Unsorted 1, 9, 2, 6; target 8"] --> B["Blind endpoints: 1 plus 6 is 7, move left"]
 B --> C["9 plus 6 is 15, drop the 6"]
 C --> D["But 2 plus 6 is the valid pair now lost"]
 D --> E["Earlier-value map reads 1, 9, 2, then finds needed 2 at index 2"]
 E --> F["Return original positions 2 and 3"]
 F --> G["A helpful-looking direction is not a discard proof"]
```

</details>

[Editable diagram source](diagrams/pair-order-counterexample.mmd).

## The tempting wrong scan

A blind endpoint scan starts at positions zero and three: 1+6=7, below eight, so it moves left. Now 9+6=15, above eight, so it drops the right endpoint six. That endpoint was part of the only answer with two. Continuing cannot recover it.

The failure is not that the pointer moved in an unhelpful numeric direction. Dropping six did reduce the current sum. The failure is that the comparison did not bound every other partner of six. Position two holds a value smaller than nine, contrary to the ordered-range premise. One improved current sum is not a proof that discarded candidates were impossible.

The checked PairSums.inSorted API rejects this array rather than return a plausible wrong absence. It checks all adjacent pairs before searching, so an early equality would not hide an invalid suffix.

## Earlier-value lookup preserves the question

At index zero, value one needs seven. No earlier value exists, so store 1 at zero. At index one, value nine needs minus one, absent, so store 9 at one. At index two, value two needs six, absent, so store 2 at two. At index three, value six needs two, found at original position two. Return (2,3).

Every map entry belongs to an earlier position and every requested complement comes directly from the target equality. Thus the answer has distinct positions and the input order can remain arbitrary. The map uses expected linear time under proper dispersion and up to linear memory. This is the right tradeoff when original positions matter and that storage is allowed.

## Sorting needs retained identity

A sorted value copy is [1,2,6,9]. The endpoint scan first sees ten and drops nine, then seven and drops one, then eight and matches sorted coordinates (1,2). Those coordinates do not identify the original answer. Original positions one and two hold nine and two, which sum to eleven.

Decorated sorting instead gives [(1,0),(2,2),(6,3),(9,1)]. The matching decorated entries contain original positions two and three. Report (2,3), not their sorted coordinates. The caller's input is unchanged because decoration happens in a new array. Its O(n log n) sort and O(n) storage are real preparation costs.

## Change only the contract

If sorted input and constant extra space are promised, the map no longer fits the space requirement and decorated sorting is unnecessary. Use the checked inward walk and account for validation. If the required output is values rather than positions, identity recovery is less important, but the distinct-position rule still matters. If the request is for a contiguous range, neither individual-element lookup nor an arbitrary-pair walk answers it.

If multiple pairs are allowed, the first map hit may differ from nested enumeration. On [1,2,3,4], target five, the map returns (1,2) before seeing the pair (0,3). That is valid for any-pair existence, but not for a globally smallest-first-index rule. Output semantics can change the algorithm even when the arithmetic equation stays the same.

## Check the implementation

Run `mvn -pl 04-arrays -am test` and `java -cp 04-arrays/target/classes atlas.arrays.PairSumsDemo` from the root. The [full PairSums source](../04-arrays/src/main/java/atlas/arrays/PairSums.java) implements all four approaches with explicit contracts. Its tests validate every returned pair against an independent BigInteger sum oracle and check the no-answer result. The [source note](../04-arrays/notes/15-pair-sum.md) contains exact output and all numeric arguments.

## Recognition recap

First name the output: two original positions, any valid pair, exact sum, distinct indices. Then ask whether order supports eliminating an endpoint. If not, look for a complement among earlier values or create sorted order with identity preserved. Finally account for memory, preparation, overflow and ties. Choosing a familiar pattern before those checks is what made the blind scan fail.

[Two-pointer pattern](../patterns/two-pointers.md) | [Complement lookup](../patterns/earlier-value-complement.md) | [Comparison](../comparisons/pair-two-pointers-vs-hashmap.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
