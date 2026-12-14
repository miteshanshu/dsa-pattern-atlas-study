# Duplicate membership versus a reachable cycle entry

The word duplicate does not select one algorithm. The required output and value domain decide what information can be stored or inferred. I first separate a boolean existence question from returning a repeated scalar, then check mutation and storage restrictions.

## General existence, broad signed values

[Contains Duplicate](../problem-sets/contains-duplicate-membership.md) asks whether any value repeats. An exhaustive pair scan checks every possible equal-position witness. A [HashSet](../patterns/hash-set-membership.md) avoids those repeated searches by remembering processed distinct membership. Failed insertion proves an earlier equal value exists.

Pair comparison uses constant own storage but quadratic worst-case time. A set uses expected linear time under suitable hash dispersion and storage for consumed distinct membership. Both can leave the input unchanged. Neither needs values to be legal indices. Empty and full-int helper extensions are labelled separately from official bounds.

A repeated scalar or a list of repeats is a different output. A set iteration order does not define the first or smallest repeated value, and the API gives no iteration-order guarantee. The boolean method does not iterate its set at all.

## Small dense domains

A [frequency array](../patterns/frequency-array.md) gives each accepted value a counter. This is useful when domain width D is manageable, not merely when input length m is small. Counts reaching two witness duplicate existence. A general counting task may need larger multiplicities and a separate overflow policy.

The checked template validates every value in [0,D) before allocating or returning. It therefore rejects a trailing invalid value even after an earlier repeat. For length at least two, initialization and counting take O(m+D) time and O(D) auxiliary storage. A huge sparse or signed domain can make direct addressing unsuitable.

HashSet stores only seen membership rather than every possible domain slot, but its objects and table still cost memory. Direct counters offer a different storage layout and no hash-dispersion assumption. These tradeoffs remain visible rather than being flattened into the slogan that both are linear.

## Positive index-successor graphs

[Find the Duplicate Number](../problem-sets/find-the-duplicate-number.md) supplies length n+1, values 1..n, precisely one distinct repeated value, no mutation and constant auxiliary space. Those constraints make [conditional Floyd](../patterns/floyd-index-successor.md) useful. The array defines a safe deterministic successor from each index, and zero has no incoming edge.

The reachable cycle entry has two distinct predecessors: one in the positive-length tail and one in the cycle. Both positions store that entry value, proving it is repeated. Under the official unique-repeated-value promise, it is the answer. A first phase-one collision is only an internal cycle state and can differ from the entry.

The checked helper validates length and all value ranges in linear time before indirect reads. It uses zero as the common origin in both phases and leaves input unchanged. Its wider stated helper contract permits several distinct repeated values but returns only the reachable repeated entry. It does not pretend to validate uniqueness with a hidden set while claiming constant memory.

## A worked choice

For [4,2,4,1], broad duplicate existence is true because the two 4 positions differ. Pair comparison or a set works. A dense frequency method also works if the caller supplies and validates a domain containing zero through four. This array does not meet length n+1 with all values in 1..n: its length is four but it contains four. It must not be passed to the constrained Floyd helper.

For [1,3,4,2,2], the compact graph contract holds. The walk is 0,1,3,2,4,2 and so on. Phase one first meets at four. Phase two resets one pointer to zero and meets at two. The returned two occurs at input indices three and four. Returning the first collision would be wrong.

For [0,1], a naive zero-start walk immediately self-loops even though both input values are distinct. This exposes the missing positive-domain premise. A cycle alone is not a proof of a repeated array value without the entry witness.

## Resource compliance is separate from answer correctness

A set or count array can return the unique repeated value for official 287 but violates its constant-extra-space restriction. Sorting in place violates its no-mutation requirement. Sorting a copy adds memory. The read-only pair baseline meets constant own storage, but its quadratic time does not satisfy the linear-time follow-up.

Conversely, official 217 does not demand a specific constant-space or linear-time bound in its statement. Pair comparison is a slower correct baseline, not falsely labelled as violating an unstated requirement. The final choice should still explain why a set is better for the supplied maximum length.

Sum and XOR from missing-number work use a different exact-multiplicity model. Official 287 permits [3,3,3,3,3]. Treating that input as a permutation plus exactly one extra copy changes the contract. Do not use a similar-looking scalar residue as a substitute for the stated proof.

![Diagram: duplicate method selection](../patterns/diagrams/duplicate-method-selection.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Write output and domain first"] --> B["Broad signed boolean: pairs or seen membership"]
 B --> C["Dense small domain: direct counters are possible"]
 C --> D["Read-only n+1 with 1 through n: entry witness"]
 D --> E["Floyd gives constant own storage"]
 E --> F["Do not use collision as answer or allow zero silently"]
```

</details>

[Editable diagram source](../patterns/diagrams/duplicate-method-selection.mmd).

## Revision checks

Can I state the output before selecting storage? Can every value be a safe direct index? Is the domain small enough to allocate? What does validation establish, and what remains a caller promise? Does the method mutate input? Are own storage, copied storage and output storage counted separately?

For Floyd, prove the same sequence origin in both phases, a positive tail, a collision index divisible by cycle length and the two distinct incoming predecessors of the entry. For a set, prove processed membership and failed insertion. For counters, prove processed multiplicity and include domain initialization. A shared input word does not replace any of those arguments.

[Duplicate Numbers](../04-arrays/notes/10-duplicate-numbers.md) | [Missing Numbers](../04-arrays/notes/09-missing-numbers.md) | [Remove Duplicates](../04-arrays/notes/08-remove-duplicates.md) | [Recognition](../PATTERN-RECOGNITION.md) | [Root](../README.md)
