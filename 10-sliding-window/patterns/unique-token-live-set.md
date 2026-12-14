# A live set must expire the whole conflicting prefix

[Chapter](../README.md) | [Repository](../../README.md)

## Meaning, recognition and preconditions

A HashSet answers whether the incoming token already belongs to the current unique range. It must represent exactly [left, right), not all history. This is useful when exact current membership matters and expired tokens can be read from the original array. Equal tokens use exact int equality. No normalization or reordering happens.

## Derive one repair

Suppose the live tokens are [9, 4, 6] and the new token is 4. Removing 9 leaves [4, 6], still conflicting. Removing the old 4 leaves [6], then adding the new 4 creates [6, 4]. Only one old copy can be live because the previous range was already unique. The loop therefore terminates no later than passing that copy.

Before each removal, the set equals the unconsumed live suffix. Removing tokens[left] and advancing left preserves that equality. After the loop, insertion restores uniqueness. Stopping earlier is invalid; stopping later is unnecessary and could shorten the best ending-here answer. Every discarded start contains the conflict, so no future extension can need it again.

## Complete template and example trace

The bySet method in [UniqueTokenWindow](../src/main/java/atlas/window/UniqueTokenWindow.java) is the complete implementation with imports and range type. The [main note](../notes/08-longest-substring-without-repeating-characters.md) embeds the entire class. It starts with best [0, 0), scans right once, removes while incoming is present, inserts and records only a strict improvement. [The actual demo ledger](../worked-examples/unique-token-ledger.md) includes this two-removal event.

## Amortized cost

Right advances n times. Left advances at most n times over the whole run, not n times for every right. Each insertion and removal has expected constant cost under dispersed hashing, giving expected O(n). A live set stores at most the largest unique window L. Temporary answer-record allocations can total O(n) while retained result state is constant.

## Variants, mistakes and alternatives

An if removes at most one token and fails when a duplicate lies deeper in the range. A set that never deletes gives historical membership, not a live constraint. A set cannot represent required multiplicity once repeated tokens are allowed. Use the [last-position map](unique-token-last-position.md) to skip explicit removals, or frequencies for counted windows. A streaming set also needs a queue or other way to know each outgoing token.

The [practice route](../problem-sets/unique-substring-practice.md) starts with direct no-repeat substrings, then changes the condition deliberately. Empty input returns the empty range, all-equal input returns the first singleton and ties retain the first maximum.


## Visual explanation

![Diagram: A live set must expire the whole conflicting prefix](../diagrams/unique-token-live-set.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[Live 9 4 6; incoming 4] --> B[Remove 9]
 B --> C[Old 4 still live]
 C --> D[Remove old 4]
 D --> E[Add incoming 4]
 E --> F[Live 6 4; unique again]

```

</details>

[Editable diagram source](../diagrams/unique-token-live-set.mmd).
