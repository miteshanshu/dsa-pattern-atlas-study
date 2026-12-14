# Character Counts: Array or Map

[Strings](../05-strings/README.md) | [Character Frequency](../05-strings/notes/07-character-frequency.md) | [Repository root](../README.md)

## Shared goal and first decision

Both structures store multiplicity. For banana they must agree that a occurs three times, b once and n twice. The first decision is not array versus map. It is the unit being counted: lowercase letters, UTF-16 units, decoded values or some explicitly segmented text unit. Equal container shapes do not make different units interchangeable.

## Storage and output contracts

A 26-slot array stores all lowercase-letter positions, including zeros. A map stores only values that appeared. An empty string therefore gives an array with 26 zeros but an empty map. Array length is alphabet size, not the number of observed distinct letters. Map size equals distinct observed values only because this histogram never leaves zero-count entries.

The array's index order is alphabet order. The map methods here return first-seen order through LinkedHashMap. For baab, the positive array slots read a:2,b:2, while the map iterates b:2,a:2. Both have correct totals. A report requiring sorted keys must request sorting or a sorted map, not assume arbitrary hash iteration will do it.

![Diagram: character count array vs map](../05-strings/diagrams/character-count-array-vs-map.png)

<details>
<summary>Editable Mermaid source</summary>

```mermaid
flowchart TD
 A["Define the equality unit"] --> B{"Small dense validated alphabet?"}
 B -->|yes| C["Direct index array; include zero slots"]
 B -->|no| D["Map of observed values"]
 D --> E["Specify sorted or first-seen order if needed"]
 C --> F["Both store multiplicity, not positions"]
 E --> F
```

</details>

[Editable source](../05-strings/diagrams/character-count-array-vs-map.mmd).

## Time and space

For n values and sigma possible array positions, initialization and scanning take Theta(sigma+n), with Theta(sigma) returned storage. Fixing sigma to 26 makes that constant-sized result practical. Allocating a massive table for a sparse domain can cost more than processing the text.

A map with u distinct values uses O(u) returned storage and expected O(n) counting time under suitable hashes. Nodes, table capacity, links and boxed keys/counts all belong to that storage. Sparse storage does not mean zero overhead. A small fixed array often wins in constants even when both methods are linear.

A rescan baseline takes O(n+nu) expected time while returning the same u entries. It is useful for independent testing and very small inputs, but repeatedly revisits positions. Sorting copies followed by run counting is another alternative when sorted order is also useful; its copy and sorting cost must be counted.

## Preconditions and choosing correctly

The lowercase array rejects uppercase, punctuation and supplementary symbols. It does not silently convert them. The unit map accepts all Java String contents but counts supplementary pairs as two units. The decoded map accepts the same String contents and combines valid pairs while preserving unpaired surrogate numeric values. None counts user-perceived characters automatically.

For lowercase inventory problems, choose the array and validate if the public method promises rejection. For arbitrary exact decoded-value frequencies, choose the decoded map. For grapheme frequencies, neither existing method satisfies the contract without explicit segmentation. The container cannot repair a mismatch in text semantics.

## Failure examples and practice

A boolean table cannot distinguish a from aa. A 256-slot table cannot safely index every Java char. A unit histogram of one supplementary symbol has two positive keys, not one. Composed é and e plus a combining accent have different exact decoded tables. Normalization would be a new preprocessing policy, not a small storage optimization.

[Ransom Note](../problem-sets/character-frequency.md) has a verified lowercase contract, so an array is enough. It asks for componentwise supply >= demand, not equality. [The trace](../worked-examples/character-count-states.md) shows the deficit. [Counting-array](../patterns/character-counting-array.md) and [map](../patterns/character-frequency-map.md) guides give separate invariants and failure conditions.
