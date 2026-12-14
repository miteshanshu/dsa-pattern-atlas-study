# Ordered matching, greedy moves and deletion DP

[Main guide](../05-strings/notes/22-string-transformation.md) | [Repository root](../README.md)

Both examples transform strings, but their legal moves preserve different facts. Choose from the operation, not from the word transformation.

|Question|LR movement|Deletion-only equality|
|---|---|---|
|Allowed move|XL to LX, RX to XR|Delete one unit from either string|
|Goal|Can the target be reached?|Fewest deletions to make inputs equal|
|Preserved order|All non-X tokens and their identities|The order of units that remain|
|State needed|Next unmatched token positions|A pair of prefix lengths|
|Reason local choice works|Matching order and direction imply a legal greedy schedule|No equivalent one-choice rule is established; compare prefix costs|
|Production count/decision time|O(n)|O(mn+m+n), including empty boundaries|
|Count/decision auxiliary space|O(1) words|O(min(m,n)+1) words|
|Witness|K legal swap indices, possibly quadratic|A retained common subsequence from a full table|

A sorted multiset can reject unequal token counts but cannot prove LR movement. A subsequence check can tell whether one string can be obtained by deleting from another, but here both strings may lose units and the goal is minimum total cost. Prefix DP keeps the alternatives that a single subsequence scan discards.

![Diagram: transformation choose contract](../05-strings/diagrams/transformation-choose-contract.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Reach a fixed target?"] --> B["Check preserved order and direction"]
 B --> C["Boolean answer
Linear scan"]
 A --> D["Make both inputs equal by deletion?"]
 D --> E["Minimum cost
Prefix DP"]
 C --> F["Need a witness?
Account for output size"]
 E --> F
```

</details>

## Count output honestly

A yes/no decision can be linear even when printing a witness is quadratic. The bounded LR builder has O(n+K) time and storage including its swap list. Returning every intermediate n-unit string instead would take O(nK) output units. The library returns indices only.

A rolling deletion table gives a number, not a reconstruction path. The full-table plan returns an optimal retained subsequence and costs O(mn+m+n) storage. It does not return original deletion positions or claim to enumerate every optimal result. Ties are resolved deterministically by following the above neighbor first during backtracking.

## Failure conditions

If LR tokens can cross, the preserved-order proof is invalid. If each swap has a different cost, feasibility does not solve optimisation. If replacement is allowed, a mismatched pair may cost one instead of two deletions. If edits are on code points or grapheme clusters, indexing Java char units changes the problem. Define that contract before reusing either implementation.

Use [directional matching](../patterns/directional-token-transformation.md) for the first model and [prefix deletion DP](../patterns/deletion-only-transformation.md) for the second. The [worked witness](../worked-examples/string-transformation-legal-moves.md) and [practice](../problem-sets/string-transformation-practice.md) show the separate return contracts.
