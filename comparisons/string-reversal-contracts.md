# Reversal contracts: units, ownership and workspace

[String Reversal](../05-strings/notes/02-string-reversal.md) | [Root](../README.md)

## Shared goal and the important differences

All four implementations reverse an ordered sequence, but two questions must stay separate. What counts as an item? Who owns the storage being changed? Comparing a char-array stack to a code-point pointer method without naming these questions would compare different outputs and different mutation promises.

## Mutable unit array

reverseUnitsInPlace and reverseUnitsWithStack produce identical raw-unit arrays. Every original index i moves to n-1-i. Both mutate the original storage and every alias sees the result. The pointer method takes O(1) auxiliary space; the stack takes O(n). Only the pointer method meets [judge 344](../problem-sets/string-reversal.md). Existing surrogate pairs may be split. Repeating either raw-unit reversal twice restores every original unit even when the input was malformed.

## Immutable String with decoded values

reverseCodePoints and reverseCodePointsWithStack produce identical Strings by reversing the Java-decoded numeric sequence and encoding it. The pointer method first allocates an int array, so both use linear storage. Existing supplementary pairs remain together. Lone surrogates are not rejected. Reversal can place a high surrogate next to a low surrogate that used to be separate, creating a valid pair. Therefore the newly decoded output need not have the same item count on malformed input, and double reversal need not restore it.

## Graphemes and library behavior

Reversing code points in a followed by combining acute followed by b produces b, combining acute, a. That is not the result of reversing the displayed clusters a-with-accent and b. Joined emoji have the same need for a segmentation contract. Unicode's grapheme rules address these boundaries; no current method implements them. StringBuilder.reverse treats existing surrogate pairs specially and documents possible creation of new pairs. It is a library alternative under that specific contract, not proof that every meaning of reverse is interchangeable.

## Decision diagram and concrete choice

![Diagram: string-reversal-contracts](../diagrams/string-reversal-contracts.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Must the caller array change?"] --> B["Yes: choose a unit contract"]
 A --> C["No: construct a String result"]
 B --> D["Need constant workspace?<br/>Use endpoint swaps"]
 B --> E["Buffering allowed?<br/>Stack is an order model"]
 C --> F["Code points preserve existing pairs<br/>but not grapheme clusters"]
 F --> G["Malformed surrogates may re-pair<br/>double reversal can fail"]
```

</details>

[Editable source](../diagrams/string-reversal-contracts.mmd).

For printable ASCII in a mutable array with O(1) extra memory, choose unit pointers. For a read-only String with supplementary values and allowed linear workspace, choose an explicit code-point result. For a forward-only sequence that may be buffered, a stack is a clear model. For user-perceived text, first define segmentation, normalization and handling of malformed input. Do not choose a loop before that decision.

## Strengths, weaknesses and related examples

Pointers avoid buffering only when symmetric destinations are writable and indexed. Stacks avoid random access but retain all items. A result array preserves input at a storage cost. The [worked boundaries](../worked-examples/string-reversal-boundaries.md) distinguish those promises with exact hex units. The [pointer guide](../patterns/string-reversal-two-pointers.md) and [stack guide](../patterns/stack-reversal-order.md) give the separate proofs.

Sources: String, StringBuilder and [Unicode segmentation](https://www.unicode.org/reports/tr29/).
