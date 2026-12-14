# A kept prefix, a zero suffix, and two stable groups

## Similar loops, different promises

[Run retention](../notes/06-remove-duplicates.md) returns a logical length. The physical tail can be ignored. [Zero restoration](../notes/07-move-zeroes.md) keeps the same array length and must put zero in every remaining slot. Stable partition of arbitrary records must preserve both groups' original identities and relative order. These are three different postconditions, even if a writer index appears in each program.

When I choose a template, I first ask what happens to rejected items. Can they disappear from the logical result? Must their count be represented by zeros? Or must the actual records survive? Filling a suffix with a constant only answers the second question. It cannot reconstruct arbitrary rejected objects.

![Diagram: A kept prefix, a zero suffix, and two stable groups](../diagrams/zero-restoration-versus-stable-partition.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart LR
 A["Logical filter"] --> B["Prefix only<br/>Tail unspecified"]
 C["Move zeroes"] --> D["Keep nonzeros<br/>Zero suffix"]
 E["Stable partition"] --> F["Keep identities<br/>Both group orders"]
```

</details>

[Editable source](../diagrams/zero-restoration-versus-stable-partition.mmd).

## Why a zero gap gives a special shortcut

Same-direction swapping appends each current nonzero at the first processed zero. The accepted subsequence stays stable. Rejected primitive zeros are indistinguishable, so their identities do not matter. General forward partition can preserve accepted records while changing rejected records' order. Consider [badA, goodX, badB, goodY]. Moving goodX to the front by exchange and goodY next can finish [goodX, goodY, badB, badA]. It satisfies class partition but reverses the bad records. It is not a stable partition of both groups.

For primitive zeros this loss is unobservable. For records representing cancelled jobs, transactions or rows, it can be an invalid result. Do not generalize a proof from int equality to record identity without changing the contract and tests.

## When a buffer is the right tradeoff

[Medium 2161](../solutions/stable-pivot-2161.md) requires original order within both the less-than and greater-than groups. The original three-pass buffer solution appends each group in original scan order. It takes linear time andnresult slots, leaves input unchanged, and returns a fresh array. There is no constant-extra-space requirement in that official task. Equal pivot ints are indistinguishable. Numeric sorting would destroy within-group order, so it is not an equivalent baseline.

An insertion/rotation stable partition is a valid constant-space baseline: extract the next required class member and shift intervening records. Its worst time can be quadratic. More advanced divide-and-rotate stable partition is a separate algorithm with its own cost and proof. It is not implemented or claimed here. A buffer may be preferable when stable identity is required and storage is allowed.

## Writer direction follows output growth

In contraction, each processed input produces at most one output item. This supports write<=read. In [Duplicate Zeros](../solutions/duplicate-zero-1089.md), one zero emits two output cells. Forward writing can pass the reader and overwrite unread input. Constructing the virtual result from the back protects that input. A fixed output length truncates the virtual suffix; it does not make forward expansion safe.

An output offset also matters. An overlapping destination that starts after the input can make even equal-length copying require reverse travel. The whole-array API in this row starts at index 0, so no offset contract is silently assumed. [The older range API](../../04-arrays/notes/07-move-zeroes.md) separately validates its half-open bounds.

## Choose using the promise

Use logical-prefix filtering when the tail is explicitly unspecified. Use overwrite/fill or zero-gap swaps when the full tail must be zero. Use stable output buffers or a separately proved stable-partition method when both arbitrary groups must survive. Use reverse construction when emitting more cells can overtake unread input. Use cyclic placement only when values identify target slots and stable order is irrelevant. Merely seeing two increasing integers does not settle the choice.

Which algorithm preserves a tagged zero's identity? None of these int APIs represents it. Does the caller require in-place mutation or merely a returned result? Official 283 requires mutation; official 2161 allows returned storage. Why is a sorted result invalid for 2161? Original order inside the less/greater groups is part of the answer. [Practice](../problem-sets/zero-restoration-practice.md) | [Chapter](../README.md) | [Root](../../README.md)
