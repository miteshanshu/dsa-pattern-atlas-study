# Pair and state encoding: prove what can be recovered

[Hashing](../README.md) | [Repository](../../README.md)

I use an encoding when I want one exact key to stand for a state with several fields. The first question is not whether the arithmetic looks mixed. It is whether two states that must remain different can ever get the same encoded value.

## Recognition and preconditions

A grid cell, ordered pair of indices or two bounded counters is a natural candidate. Write down each field's range. Decide whether order matters. An encoding must be injective over the domain actually accepted. A fingerprint is allowed to collide and needs an independent equality check; an exact encoding cannot discard information.

![Diagram: Pair and state encoding: prove what can be recovered](../diagrams/pair-state-encoding.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Signed int first: 32 bits] --> C[Upper 32-bit lane]
 B[Signed int second: 32 bits] --> D[Masked lower 32-bit lane]
 C --> E[Disjoint 64-bit key]
 D --> E
 E --> F[Decode each lane]
 F --> G[Recover both signed ints]
```

</details>

[Editable source](../diagrams/pair-state-encoding.mmd).

These two 32-bit lanes are independent, not consecutive arithmetic stages. The [full library](../notes/18-custom-hashing.md) contains the runnable methods and input contract.

## Fixed-width bit lanes

Every Java int has 32 bits. Widen first to long, shift first by 32 and OR the unsigned low 32 bits of second. The mask `0xffff_ffffL` is a long literal. Without the mask, a negative second sign-extends into the upper lane. Without the early cast, an int shift by 32 becomes a shift by 0.

For first=-2147483648 and second=-1, the high lane is 80000000 hex and the low lane is `ffffffff` hex. The combined bits are `80000000ffffffff`. Unsigned right shift by 32 then cast to int recovers first. Cast the whole long to int to recover second. The long itself is negative, which is harmless.

If `decode(encode(s))` equals s for every valid state, equal encodings cannot hide different states. Apply decode to both sides of an alleged collision and get the same original fields. This inverse proof is stronger than trying many random pairs, though the tests do both.

## Bounded mixed radix

For 0<=a<A and 0<=b<B, a*B+b has an inverse: integer quotient byB gives a, remainder gives b. This requires B>0 and a product that fits the chosen numeric type. A familiar decimal shortcut works for domino faces 1..9 only after sorting ends; it is not safe for arbitrary signed coordinates.

If B=10, (1,23) violates the digit bound and collides with (3,3). Negative fields also need a declared offset or different representation. Offsetting an arbitrary int by Integer.MIN_VALUE must happen in long, not overflowing int subtraction.

A state with three arbitrary int fields has 96 bits. It cannot fit injectively in one 64 bit long. Use a three-component record, a larger exact representation or prove tighter field bounds. Do not solve an information deficit by choosing a larger prime multiplier.

## Ordered and unordered are different problems

The ordered packed keys for (2,7) and (7,2) differ. An unordered pair first maps both to (2,7), then packs or stores the canonical pair. That is intentional many-to-one canonicalization over ordered inputs. It is injective only over unordered equivalence classes.

For a directed edge, reversing endpoints changes the state, so canonicalizing would corrupt reachability. A search memo might need position, direction and remaining fuel. Encoding only position is wrong even if its pair packing is perfect.

## Template implementation, packing

This excerpt is copied exactly from the tested `CompositeKeys` library. The [full class](../notes/18-custom-hashing.md) includes the surrounding declarations and imports.

```java
public static long pack(int first, int second) {
        return ((long) first << 32) | (second & 0xffff_ffffL);
    }
    public static Pair unpack(long bits) { return new Pair((int) (bits >>> 32), (int) bits); }
```

## Costs and alternatives

Packing and unpacking two int fields take O(1) fixed-width operations and one long of output. A boxed Long map still has object/entry overhead. It is not a primitive-memory map. A record keeps fields visible, supports type checking and avoids manual shifts. Both are exact; benchmark actual workloads before calling either faster.

A list of fields can be encoded as an unambiguous sequence with explicit lengths, but constructing and comparing that sequence costs its length. Delimiter strings need escaping or a delimiter excluded by domain. Hash-only integers lose exactness. [Compare these choices](../comparisons/records-packing-fingerprints.md).

## Failure checks and revision

Test Integer.MIN_VALUE, Integer.MAX_VALUE,-1,0,1, swapped fields and negative low lanes. Check decoding, not only hash values. Verify shift operand types. Prove products safe before multiplication. Remember that HashMap may hash an exact long key into a colliding bucket and still compare full Long equality.

Practice [874 obstacle cells](../solutions/robot-874.md) for exact ordered coordinates and [1128 dominoes](../solutions/domino-1128.md) for unordered canonicalization. The [ledger](../worked-examples/custom-state-ledger.md) prints actual packed bits. Can I write the inverse? If not, what information did I lose? Does that loss match the problem's equivalence rule?
