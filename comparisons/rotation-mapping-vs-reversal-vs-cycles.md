# Rotation mapping, reversal and cycles

These techniques share a positional goal, but they do not carry the same proof or object contract. I first ask whether I must preserve the original, physically mutate it or only answer a boolean question. That removes several plausible-looking but wrong implementations before any complexity comparison.

## The common postcondition

Right rotation of a length-m sequence by normalized distance s sends original index i to (i+s) modulo m. It preserves every occurrence and the cyclic order. Equal payloads do not merge. Sorting, reversal of the whole sequence and reverse traversal have different postconditions.

The bounded range APIs use local positions for that permutation and absolute validated indices for the original array. Outside slots stay unchanged. The fresh method returns only the requested interval, while the mutators keep the original object and its length. The [source note](../04-arrays/notes/06-array-rotation.md) defines these details before the alternatives.

![Diagram: rotation mapping vs reversal vs cycles](diagrams/rotation-mapping-vs-reversal-vs-cycles.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Choose the required output contract<br/>These are alternatives, not steps to run together"] --> B["Independent fresh range<br/>Modular placement reads unchanged input<br/>Linear returned storage"]
 B -. "Or caller-visible mutation" .-> C["Three reversals<br/>Exchange adjacent blocks<br/>Restore each block's internal order<br/>Constant workspace"]
 C -. "Alternative mutation proof" .-> D["Destination cycles<br/>Save the displaced original<br/>Finish every gcd class<br/>Constant workspace"]
 D -. "Different question" .-> E["Only recognize sorted rotation<br/>Count strict circular drops<br/>Do not rearrange input"]
```

</details>

[Editable source](diagrams/rotation-mapping-vs-reversal-vs-cycles.mmd).


## Repeated steps versus destination placement

Repeated single-right shifts are a direct baseline. Each step saves the last payload and moves earlier slots backward through the range. Repeating a constant-space operation does not make the whole method linear: s rounds over m positions take Theta(1+m*s), quadratic in the worst normalized distance. It is reasonable for tracing or tiny shifts, not the default for arbitrary large input.

[Modular Indexing](../patterns/modular-indexing.md) places each original directly into a fresh destination array. Unique destination residues prove complete coverage. Reads remain safe because writes target another object. This removes repeated movement and takes Theta(m+1) time, constant scalar state and m returned slots. If required mutation instead uses a buffer followed by copyback, those slots are auxiliary storage and the copyback is another linear pass.

## Reversal versus cyclic replacement

[Reversal Algorithm](../patterns/reversal-algorithm.md) views a right rotation as A|B becoming B|A. It proves a composition of three mirror operations, restoring order within both blocks. For a nonzero shift it is linear time and constant workspace. Its helper performs multiple reads/writes per position across the reversals, but fewer writes alone is not a measured speed guarantee.

[Cyclic Replacement](../patterns/cyclic-replacement.md) views the same answer as a destination permutation. One carried original follows each route. Before every write it saves the displaced original. For nonzero s, gcd(m,s) disjoint routes each contain m/gcd(m,s) positions, giving exactly m destination writes. The implementation is iterative and uses scalar state rather than a visited array. Its proof and failure modes are more involved than the three-block identity.

Both methods are linear for a nonzero shift and constant-space in place. Choosing cycles does not asymptotically improve reversal. The meaningful differences are destination writes, access order, proof complexity and implementation risk. No new benchmark was run to rank elapsed time, and an old academic timing table is not a current Java 17 performance claim.

## A concrete choice on the same input

For [1,2,3,4,5] right two, repeated steps first produce [5,1,2,3,4] then [4,5,1,2,3]. Fresh placement sends source indices to 2,3,4,0,1 in a separate result. Core reversal first reverses [1,2,3], then [4,5], then all five. Cyclic replacement has one route because gcd(5,2)=1. Each ends with the same payload order but reaches it through different intermediate states.

For six positions and right two, cycles split into even and odd routes. A one-route implementation is incomplete even if its first three writes are locally correct. That difference does not appear on the five-position coprime example, so both belong in tests. Zero shift is a no-op for the mutators, while the fresh API still copies its result.

## Recognition is another question

[Check if Array Is Sorted and Rotated](../problem-sets/check-if-array-is-sorted-and-rotated.md), Easy 1752, needs no constructed rotation. Count strict drops around the complete ring, including last-to-first. At most one drop permits a cut producing nondecreasing order. Duplicates make zero strict drops possible; demanding exactly one is wrong.

Its official note uses a positive left source lookup. [Rotate Array](../problem-sets/rotate-array.md), Medium 189, instead requests a particular nonnegative right distance and caller-visible mutation. Existence of some rotation is direction-independent, but an exact requested result is not. A local rebind to a new array cannot satisfy the latter void API.

## Failure conditions and revision

No approach repairs a wrong direction, illegal range or overwritten original automatically. Validate before writes, normalize signed long distances without negation, widen local index addition before remainder and distinguish local output slots from absolute source positions. A modulo expression with colliding destinations is not a permutation and does not justify cyclic replacement.

Choose the fresh method when input preservation and independent output are required. Choose reversal for a straightforward in-place block exchange proof. Choose cycles when direct destination placement and its full coverage proof are useful. Use repeated steps as a traceable baseline with honest repeated-work cost. Use circular order breaks when the requested output is only recognition.

Can two methods both be linear while one allocates? Yes. Does constant workspace imply no repeated work? No. Does one cycle prove all positions are done? Only with a coprime shift/length proof. Is a view a replacement for mutation? No, it changes the contract. Is a boolean sorted-rotation check a rotation implementation? No, it preserves the input and answers another question.

[Source note](../04-arrays/notes/06-array-rotation.md) | [Root](../README.md) | [Recognition](../PATTERN-RECOGNITION.md)
