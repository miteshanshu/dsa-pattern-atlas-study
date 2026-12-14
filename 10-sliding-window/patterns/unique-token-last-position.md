# Combine duplicate bounds without moving left backwards

[Chapter](../README.md) | [Repository](../../README.md)

## What the map remembers

For each consumed token, last stores its latest original position. Keys may be stale. The map is intentionally not a live-membership table. When incoming at right was last seen at previous, every start at or before previous would contain that pair. Therefore incoming imposes left >= previous + 1.

Old left already summarizes all earlier pair constraints. The tightest boundary satisfying both is max(old left, previous + 1). If the key is absent, there is no new bound. Updating last with put returns the old value, which remains available in a local variable after the map changes.

## Proof and concrete stale-key example

On abba, left becomes 2 after the second b. The final a has previous 0. Choosing 1 would undo the b constraint and include both b values. The maximum keeps 2, so the suffix ba is valid. Its length ties the earlier ab, and strict improvement retains that earliest witness.

The previous range was unique. Only the incoming token can add a new repeated pair. Removing through its latest live copy is sufficient to restore validity. Older copies lie no later than that latest one. Starts below old left remain impossible from earlier conflicts; starts through previous are impossible from the new pair. Thus the maximum is exactly the earliest valid start. Comparing the resulting suffix at every endpoint proves the global optimum, and the finite right scan terminates.

## Template, worked states and cost

The byLastSeen and private scan methods in [UniqueTokenWindow](../src/main/java/atlas/window/UniqueTokenWindow.java) share this recurrence. [The main note](../notes/08-longest-substring-without-repeating-characters.md) embeds the whole class. [The eight-token ledger](../worked-examples/unique-token-ledger.md) shows a stale old 9 and a later live 6 conflict. The [standalone template](../native/unique-token-template/DistinctRange.java) needs no repository dependency.

One map update per input token gives expected O(n) time under well-dispersed hashing. Storage is O(D) for every distinct value seen, not merely the current unique suffix. This may exceed the live-set memory. Scalar answer records have constant retained size, although repeated improvements allocate temporary records. A bounded trace stores only scalar snapshots and immutable best ranges, not copied maps.

## Recognition, variants and failure conditions

Use position jumps for contiguous exclusion when one latest equal occurrence determines the new bound. Do not clear the map on a duplicate, omit the maximum, or check only historical membership without a position. A map from tokens to counts answers a different question. At-most-K distinct and exact-K counting need frequencies because removing one occurrence may leave another live.

A bounded checked alphabet can use an initialized position array. A true stream needs absolute positions and a clear output contract; this batch method returns original array offsets. For exact live membership read the [set guide](unique-token-live-set.md), and for task changes read the [comparison](../comparisons/unique-token-versus-counted-windows.md). Practice is [separate](../problem-sets/unique-substring-practice.md), with no claimed online verdict.


## Visual explanation

![Diagram: Combine duplicate bounds without moving left backwards](../diagrams/unique-token-last-position.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A[abba: second b at 2] --> B[Left becomes 2]
 B --> C[Final a was at 0]
 C --> D[New bound is 1]
 D --> E[Maximum of 2 and 1 stays 2]
 E --> F[ba ties earlier ab]
 F --> G[Keep earliest ab]

```

</details>

[Editable diagram source](../diagrams/unique-token-last-position.mmd).
