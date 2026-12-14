# Earlier XOR frequency contract

[Hashing](../README.md) | [Main note](../notes/09-subarray-xor-equals-k.md) | [Repository](../../README.md)

![Diagram: Earlier XOR frequency contract](../diagrams/earlier-xor-frequency-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Before the step<br/>Map counts strictly earlier boundaries"] --> B["Read the next value<br/>Extend prefix XOR"]
 B --> C["Query prefix XOR target<br/>Add its earlier frequency"]
 C --> D["Record this prefix once<br/>It becomes earlier next time"]
 D --> E["Invariant restored<br/>No current boundary matched itself"]
```

</details>

The state is a count of earlier prefix boundaries, grouped by their XOR word. A new prefix does not need every earlier boundary stored separately. It needs how many of them have one required value. That is the compression which removes the inner loop.

## Recognition and preconditions

Look for nonempty contiguous ranges, a fixed exact XOR target and a counting objective. Inputs are fixed-width integers. There is no positivity precondition. There is no assumption that values are sorted or small enough to index an array. XOR must be the actual combining operation, or a separately proved reduction must lead to it.

For boundary prefixes P, a range [s,t) has XOR P[t] XOR P[s]. Therefore P[s] must equal P[t] XOR target. Prefix frequencies are sufficient because the answer counts every compatible start once. They would not recover the start positions or maximize length.

## The state before one step

Before processing boundary t, every boundary from zero through t-1 has been inserted exactly once. The map has no future boundary and no current boundary. Initially it has only zero with frequency one. That is the empty prefix, not an empty answer range.

The step has four parts: extend the prefix, query the partner frequency, add it, then record the new prefix. The query sees exactly the allowed starts. Recording moves the invariant forward by one boundary.

## Template implementation

This method is copied mechanically from the compiled class, not a separate untested pseudocode variant. The surrounding class imports HashMap, Map and Objects. Every int key is legal. The array is not changed.

```java
public static long byEarlierFrequencies(int[] values, int target) {
        Objects.requireNonNull(values, "values");
        Map<Integer, Long> earlier = new HashMap<>();
        earlier.put(0, 1L);
        int prefix = 0;
        long answer = 0;
        for (int value : values) {
            prefix ^= value;
            // Query strictly earlier boundaries. Inserting first counts empties for target zero.
            answer += earlier.getOrDefault(prefix ^ target, 0L);
            earlier.put(prefix, earlier.getOrDefault(prefix, 0L) + 1L);
        }
        return answer;
    }
```

## A small trace that exposes the payload

Take `[7,7,7]` with target 7. Prefixes are 0,7,0,7. The first element pairs with the seeded zero boundary and adds one. The next prefix is zero and needs seven, which occurred once, so it adds one. The last prefix is seven and needs zero, which now occurred twice, so it adds two. Total four ranges match: three single elements and the full range.

A set would add only one on the last step and return three. An earliest-position map would also forget the second zero boundary. Counting is about multiplicity, not just whether a compatible state exists.

## Why the order matters

On `[0,0]`, target zero, the first query sees one zero boundary and adds one. Recording makes the frequency two. The second query adds two and recording makes it three. The answer is three, not six. Updating first would add two then three, returning five. The extra two are the current boundary paired with itself at each step.

For nonzero target, inserting first may appear harmless because the current prefix is not its own XOR-target partner. That does not justify a template which fails when target is zero. Use the invariant rather than an accidental special case.

## Complexity and variants

There are n steps and at most n+1 map entries. Expected time is O(n) under the Java HashMap dispersion assumption. Auxiliary space is O(n). The direct running-XOR baseline uses O(n squared) time and O(1) extra space. A prefix array with pair enumeration remains quadratic even though each range lookup is constant time.

For an existence question, a set is enough. For a longest-range question, keep the earliest boundary per key. For all ranges, keep all earlier starts and account for potentially quadratic output. For several independent targets, running this scan for each target costs O(qn) expected time; one frequency lookup cannot answer arbitrary future targets for free.

When a problem explicitly bounds a parity mask to ten digits, a 1024-entry array can replace the map. Arbitrary int input has 2^32 possible states, so a tiny direct table changes the contract.

## Mistakes and failure conditions

Do not add a special prefix-equals-target branch while also seeding zero. Do not decrement frequencies as though this were a sliding window. Do not use subtraction to find the XOR partner. Do not turn every key into its absolute value; that merges different bit patterns and fails on MIN_VALUE. Do not claim unconditional constant-time hash operations.

AND and OR have no cancellation inverse. A map using prefix OR XOR target has no range proof. Numeric comparisons do not give valid pointer movement for XOR. On `[2,3]`, target 1, throwing away 2 because it is greater than 1 loses the only matching range.

## Practice and related patterns

Try the [worked boundary ledger](../worked-examples/xor-boundary-frequency-ledger.md), then the [practice route](../problem-sets/subarray-xor-practice.md). Medium 2588 supplies a legal-operation proof before this zero-target template applies. Hard 1542 changes the objective and must keep earliest positions instead. Compare [ordered prefix sum frequencies](ordered-prefix-frequency-contract.md) and [earliest-boundary dominance](first-occurrence-dominance.md).

For revision, state exactly what the seed counts, which boundaries are eligible at query time, and why adding a whole frequency cannot count one range twice.
