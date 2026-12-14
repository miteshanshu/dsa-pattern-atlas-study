# Missing domains, checksums or placement?

## The question before the loop

Several missing-number methods take linear time and constant own state, yet they do not solve the same input contract. First write the expected universe, the permitted multiplicities, the required result and whether input may change. Those four facts choose the proof. A familiar XOR expression or a swap loop is not enough.

For n distinct received values from 0..n, exactly one expected value is absent. XOR and long sum can recover that one unmatched contribution without reordering input. Cyclic placement can also recover it, but changes the arrangement and needs a special rule for sentinel n, which has no home.

For n received values from 1..n with arbitrary repeats, several values may be absent. One sum or XOR residue does not preserve enough candidate-by-candidate information. A presence array records membership explicitly. A guarded cyclic method can store one representative at each present value's home in the caller's writable array. A final home scan reports all gaps.

## Shared features and different information

All methods use a known domain. None can identify an arbitrary missing integer from an unbounded universe without another promise. All need clear endpoint conventions. All can be explained by an invariant, but their invariants represent different information.

XOR retains parity of bit contributions. Under the exact single-gap distinct contract, every present value has an expected mate and cancels. Sum retains an arithmetic total. Under that same contract, every actual value removes its expected contribution once. Presence flags retain one membership fact per candidate. Placement retains one representative at each present value's home.

The summaries are smaller because the precondition makes the unknown answer small. They do not establish that the precondition is true. Range checking alone cannot prove uniqueness. A full read-only uniqueness wrapper in this checkpoint uses linear storage and says so. That validation choice is separate from the fast algorithm used after validation.

## Read-only one-gap choices

XOR is a good fit when the exact universe is 0..n, every actual value is distinct and one answer is wanted. Its default seed n plus each index i and input value supplies every expected and actual contribution. It takes linear time and constant scalar space. There is no arithmetic total, and caller input stays unchanged. The cost is explaining cancellation and the exact multiplicity promise rather than treating ^ as an unexplained trick.

Long sum fits the same one-gap contract and ownership requirement. Its invariant is expected total minus received prefix sum. It is often easier to derive from the statement. The code must promote before addition and multiplication, and the explanation must prove the chosen integer type holds the intended states. Our long-local n keeps the total exact for any int-representable array length.

Neither method is universally better. Both make a read-only linear pass after range validation. Both return one scalar. An interview explanation should choose the one whose proof is clear under the actual statement, not claim a measured performance winner without measurements. The separate guides show exact compiled templates and dry runs.

## Writable bounded-domain placement

Cyclic placement fits when values directly name legal homes and rearranging input is permitted. For 1..n the home is v-1. For 0..n the home is v when v<n, and n has no slot. This mapping must be written before any indirect array access.

A successful swap fixes a previously incorrect home. Correct homes remain correct. This bounds successful swaps by n, even when a cursor rechecks several incoming values. Equal residents advance in the repeated-input variant because another occurrence would add no new representation. Without that guard a duplicate can cause an endless equal swap.

Placement uses constant scalar workspace by changing caller storage. It is not read-only. Cloning before placement preserves the caller's values but adds linear auxiliary storage. Choosing that wrapper can be reasonable, but it no longer has the same space contract as the original in-place helper.

A partially processed cursor prefix need not be a final sorted prefix. A duplicate occurrence can already be represented elsewhere while its current slot is still a missing home. The proof counts permanent correct homes and preserved representatives. Importing a sorted-prefix invariant would make a valid trace appear wrong or justify an invalid early result.

## Explicit presence and several gaps

Boolean presence uses one flag for each candidate. Mark the home of every received value, then scan flags for candidates never seen. Repeated true writes do not change presence. This read-only approach takes linear time and linear auxiliary storage, plus the output list. It works for the repeated 1..n domain without pretending a single total lists all absent values.

The cyclic alternative stores those representatives in the input array instead of separate flags. It achieves constant auxiliary state but changes input. Both produce a fresh ascending returned list in this course. The official 448 follow-up permits excluding returned-list space from the auxiliary calculation. That does not mean the list, backing references and boxed values use no memory.

If the universe is sparse or not tied to array length, direct flags or homes may waste memory or be invalid. A set or map can be a different representation, with its own memory and hashing assumptions. This checkpoint does not quietly replace the implemented bounded-domain algorithm with a general hash-based one.

## Decision trace

![Diagram: missing domain selection](../patterns/diagrams/missing-domain-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["First write the fixed input contract<br/>Universe, multiplicities, output, mutation"] --> B["Case A: distinct 0 through n<br/>One absent value<br/>Read-only XOR or exact long sum"]
 B -. "Separate input contract" .-> C["Case B: repeated 1 through n<br/>All absent values<br/>Read-only presence storage"]
 C -. "Same Case B, different permission" .-> D["If input may be rearranged<br/>Guarded value-to-home placement<br/>Constant auxiliary state, plus result"]
 D -. "Outside both contracts" .-> E["Unknown universe or multiplicities<br/>Validate or derive another algorithm<br/>Do not apply a familiar formula blindly"]
```

</details>

[Editable diagram source](../patterns/diagrams/missing-domain-selection.mmd).

These boxes are a checklist, not a claim that the one-gap case transforms into the repeated case during execution. The input contract is fixed before running an algorithm. Mutation permission is not inferred from the presence of an array parameter.

## Counterexamples that change the choice

[0,0] has length two and passes a 0..n range check, but violates distinctness. XOR and sum each produce three. A checksum is not a validator. The checked wrapper rejects this input with explicit presence storage. A returned result inside the expected range would not remove the need for the multiplicity promise either.

[1,1] over 1..2 has missing list [2]. A cyclic swap that never checks whether home zero already contains one can loop forever. The repeated-input implementation advances because that value already has a representative. The zero-based single-gap code uses a different guard and exception contract; it cannot be copied unchanged merely because both methods swap.

[3,0,1] over 0..3 contains legal sentinel n=3. Using it as an index accesses past the end. A 0..n placement method must skip it before indirect access. The one-based home v-1 would mishandle zero, so range conventions cannot be mixed.

[4,3,2,7,8,2,3,1] asks for several missing values. Sum difference combines missing and extra contributions; XOR combines their parities. Neither is itself the list [5,6]. Presence or guarded placement retains the membership information the output requires.

## Complexity and final choice

For length n, scanning candidates is quadratic worst-case with constant working state. XOR and exact long sum are linear with constant own state under the distinct single-gap contract. Cyclic placement is linear with constant own state and caller mutation. Boolean presence is linear with linear auxiliary storage and read-only input. A list of k missing values adds O(k+1) output storage to methods that return it.

Ask what must survive the call. If original order and content matter, a read-only checksum or presence representation is a direct fit for its respective domain. If several gaps must be reported and input is writable, placement removes the separate presence array. If uniqueness is not trusted, validate explicitly and count its costs. Avoid claiming the fastest measured method when only asymptotic reasoning has been done.

## Practice and revision

[Missing Number](../problem-sets/missing-number.md) is verified Easy 268 and supplies the distinct 0..n examples. [Find All Numbers Disappeared in an Array](../problem-sets/find-all-numbers-disappeared-in-an-array.md) is verified Easy 448 and supplies the repeated 1..n contrast. Their full original solutions, increasing hints, proofs, tests and local ordinary-instance judge checks are separate. No online acceptance is claimed.

Why are checksum and presence methods not equivalent storage choices? One compresses into an aggregate while the other retains individual membership. Why can constant own workspace still change caller data? The array itself is being used as writable representation. Why does linear validation memory matter even if the later XOR loop is constant-space? The total workflow includes validation storage, not only the final helper.

[Missing Numbers](../04-arrays/notes/09-missing-numbers.md) | [Cyclic Sort](../patterns/cyclic-sort.md) | [XOR](../patterns/xor-cancellation.md) | [Mathematical Sum](../patterns/mathematical-sum.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Arrays](../04-arrays/README.md) | [Root](../README.md)
