# Canonical Bucket Ledger

[Hashing](../README.md) | [Repository root](../../README.md)

![Diagram: Canonical Bucket Ledger](../diagrams/canonical-bucket-ledger.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["eat at 0: create count class A"] --> B["tea at 1: append to A"]
 B --> C["tan at 2: create class B"]
 C --> D["ate at 3: append to A"]
 D --> E["empty at 4,5: class C with two indices"]
 E --> F["bat at 6: create class D"]
 F --> G["A=[0,1,3]; B=[2]; C=[4,5]; D=[6]"]
```

</details>

## Freeze input meaning

Use `["eat","tea","tan","ate","","","bat"]`. Indices refer to the original array at the time of the call. The count signature is a 26-coordinate vector in a to z order. The table shows only nonzero coordinates for readability; the actual key includes all 26 positions.

| Input | Counts | Lookup | Members |
|---|---|---|---|
|0: eat|a 1,e 1,t 1|new A|[0]|
|1: tea|a 1,e 1,t 1|key A|[0,1]|
|2: tan|a 1,n 1,t 1|new B|[2]|
|3: ate|a 1,e 1,t 1|key A|[0,1,3]|
|4: empty|none|new C|[4]|
|5: empty|none|key C|[4,5]|
|6: bat|a 1,b 1,t 1|new D|[6]|

The final output is `[[0, 1, 3], [2], [4, 5], [6]]`. There are four groups but seven occurrences. A set of input words would already have lost one empty occurrence. Sorted-letter keys give the same grouping with aet, ant, the empty key and abt. Sorting those keys does not require sorting the output groups.

## Separate numeric hash from bucket identity

Now use a three-word input: `a`, 31 copies of `b`, then `a` again. This is a separate example. This is not the next step of the seven-word trace. Let Ka be the full vector for a and Kb be the full vector for 31 b characters. `Ka.hashCode()==Kb.hashCode()` is true, but `Ka.equals(Kb)` is false.

The first index creates class A. The second visits a colliding hash candidate, fails full equality and creates class B. The third equals Ka and appends to A. The result is `[[0, 2], [1]]`. A map keyed only by the int would incorrectly produce one group. The collision is deterministic in this exact vector hash, not a probability statement.

## Snapshot state versus caller state

After grouping ab and ba, the output contains their indices 0 and 1. Changing the caller's first array element does not rewrite the immutable index list. It does mean looking up word[0] later sees the caller's new value. This API snapshots the grouping decisions and original positions, not the future array contents. The older String-returning API retains immutable original String references instead.

Similarly, mutating the array returned by `Signature.counts()` does not alter the signature. It is a copy. This separation keeps equality and cached hash stable for map membership.

## Exact executable output

Run `java -cp 08-hashing/target/classes atlas.hashing.CanonicalBucketsDemo` after building. The first three lines are the same stable partition, one for each method. The next two lines are true and false for numeric-hash equality and full-key equality. The last line is the collision-safe two-group result. The exact demo source is compiled separately from this note.

For each row, ask which class changed, which information the key discarded and which information it retained. No class may lose an earlier occurrence. Read the [main proof](../notes/11-group-anagrams.md) and [collision comparison](../comparisons/canonical-key-and-hash-code.md) before replacing the key with a shorter summary.
